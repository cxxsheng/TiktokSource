package kotlinx.serialization.json.internal;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlin.DeepRecursiveFunction;
import kotlin.DeepRecursiveKt;
import kotlin.DeepRecursiveScope;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonConfiguration;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonLiteral;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* loaded from: classes17.dex */
public final class JsonTreeReader {
    public final boolean isLenient;
    public final AbstractJsonLexer lexer;
    public int stackDepth;
    public final boolean trailingCommaAllowed;

    @DebugMetadata(c = "kotlinx.serialization.json.internal.JsonTreeReader", f = "JsonTreeReader.kt", i = {0, 0, 0, 0}, l = {24}, m = "readObject", n = {"$this$readObject", "this_$iv", "result$iv", "key$iv"}, s = {"L$0", "L$1", "L$2", "L$3"})
    /* renamed from: kotlinx.serialization.json.internal.JsonTreeReader$readObject$2, reason: invalid class name */
    public static final class AnonymousClass2 extends ContinuationImpl {
        public Object L$0;
        public Object L$1;
        public Object L$2;
        public Object L$3;
        public int label;
        public /* synthetic */ Object result;

        public AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return JsonTreeReader.this.readObject(null, this);
        }
    }

    private final JsonElement readDeepRecursive() {
        return (JsonElement) DeepRecursiveKt.invoke(new DeepRecursiveFunction(new AnonymousClass1(null)), Unit.INSTANCE);
    }

    public final JsonElement read() {
        JsonElement object;
        byte bPeekNextToken = this.lexer.peekNextToken();
        if (bPeekNextToken == 1) {
            return readValue(true);
        }
        if (bPeekNextToken == 0) {
            return readValue(false);
        }
        if (bPeekNextToken == 6) {
            int i = this.stackDepth + 1;
            this.stackDepth = i;
            if (i == 200) {
                object = readDeepRecursive();
            } else {
                object = readObject();
            }
            this.stackDepth--;
            return object;
        }
        if (bPeekNextToken == 8) {
            return readArray();
        }
        AbstractJsonLexer abstractJsonLexer = this.lexer;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Cannot read Json element because of unexpected ");
        sb.append(AbstractJsonLexerKt.tokenDescription(bPeekNextToken));
        AbstractJsonLexer.fail$default(abstractJsonLexer, StringBuilderCache.release(sb), 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final JsonElement readArray() {
        boolean z;
        byte bConsumeNextToken = this.lexer.consumeNextToken();
        if (this.lexer.peekNextToken() != 4) {
            ArrayList arrayList = new ArrayList();
            while (this.lexer.canConsumeValue()) {
                arrayList.add(read());
                bConsumeNextToken = this.lexer.consumeNextToken();
                if (bConsumeNextToken != 4) {
                    AbstractJsonLexer abstractJsonLexer = this.lexer;
                    if (bConsumeNextToken == 9) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = abstractJsonLexer.currentPosition;
                    if (!z) {
                        AbstractJsonLexer.fail$default(abstractJsonLexer, "Expected end of the array or comma", i, null, 4, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            if (bConsumeNextToken == 8) {
                this.lexer.consumeNextToken((byte) 9);
            } else if (bConsumeNextToken == 4) {
                if (this.trailingCommaAllowed) {
                    this.lexer.consumeNextToken((byte) 9);
                } else {
                    JsonExceptionsKt.invalidTrailingComma(this.lexer, "array");
                    throw new KotlinNothingValueException();
                }
            }
            return new JsonArray(arrayList);
        }
        AbstractJsonLexer.fail$default(this.lexer, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    private final JsonElement readObject() {
        String strConsumeString;
        byte bConsumeNextToken = this.lexer.consumeNextToken((byte) 6);
        if (this.lexer.peekNextToken() != 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (this.lexer.canConsumeValue()) {
                    if (this.isLenient) {
                        strConsumeString = this.lexer.consumeStringLenient();
                    } else {
                        strConsumeString = this.lexer.consumeString();
                    }
                    this.lexer.consumeNextToken((byte) 5);
                    linkedHashMap.put(strConsumeString, read());
                    bConsumeNextToken = this.lexer.consumeNextToken();
                    if (bConsumeNextToken != 4) {
                        if (bConsumeNextToken != 7) {
                            AbstractJsonLexer.fail$default(this.lexer, "Expected end of the object or comma", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                    }
                } else if (bConsumeNextToken == 6) {
                    this.lexer.consumeNextToken((byte) 7);
                } else if (bConsumeNextToken == 4) {
                    if (this.trailingCommaAllowed) {
                        this.lexer.consumeNextToken((byte) 7);
                    } else {
                        JsonExceptionsKt.invalidTrailingComma$default(this.lexer, null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            return new JsonObject(linkedHashMap);
        }
        AbstractJsonLexer.fail$default(this.lexer, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public final JsonPrimitive readValue(boolean z) {
        String strConsumeStringLenient;
        if (!this.isLenient && z) {
            strConsumeStringLenient = this.lexer.consumeString();
        } else {
            strConsumeStringLenient = this.lexer.consumeStringLenient();
        }
        if (!z && Intrinsics.areEqual(strConsumeStringLenient, "null")) {
            return JsonNull.INSTANCE;
        }
        return new JsonLiteral(strConsumeStringLenient, z, null, 4, null);
    }

    @DebugMetadata(c = "kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1", f = "JsonTreeReader.kt", i = {}, l = {115}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: kotlinx.serialization.json.internal.JsonTreeReader$readDeepRecursive$1, reason: invalid class name */
    public static final class AnonymousClass1 extends RestrictedSuspendLambda implements Function3<DeepRecursiveScope<Unit, JsonElement>, Unit, Continuation<? super JsonElement>, Object> {
        public /* synthetic */ Object L$0;
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(DeepRecursiveScope<Unit, JsonElement> deepRecursiveScope, Unit unit, Continuation<? super JsonElement> continuation) {
            AnonymousClass1 anonymousClass1 = JsonTreeReader.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = deepRecursiveScope;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                DeepRecursiveScope<Unit, JsonElement> deepRecursiveScope = (DeepRecursiveScope) this.L$0;
                byte bPeekNextToken = JsonTreeReader.this.lexer.peekNextToken();
                if (bPeekNextToken == 1) {
                    return JsonTreeReader.this.readValue(true);
                }
                if (bPeekNextToken == 0) {
                    return JsonTreeReader.this.readValue(false);
                }
                if (bPeekNextToken == 6) {
                    JsonTreeReader jsonTreeReader = JsonTreeReader.this;
                    this.label = 1;
                    obj = jsonTreeReader.readObject(deepRecursiveScope, this);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (bPeekNextToken == 8) {
                        return JsonTreeReader.this.readArray();
                    }
                    AbstractJsonLexer.fail$default(JsonTreeReader.this.lexer, "Can't begin reading element, unexpected token", 0, null, 6, null);
                    throw new KotlinNothingValueException();
                }
            }
            return obj;
        }
    }

    private final JsonObject readObjectImpl(Function0<? extends JsonElement> function0) {
        String strConsumeString;
        byte bConsumeNextToken = this.lexer.consumeNextToken((byte) 6);
        if (this.lexer.peekNextToken() != 4) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            while (true) {
                if (this.lexer.canConsumeValue()) {
                    if (this.isLenient) {
                        strConsumeString = this.lexer.consumeStringLenient();
                    } else {
                        strConsumeString = this.lexer.consumeString();
                    }
                    this.lexer.consumeNextToken((byte) 5);
                    linkedHashMap.put(strConsumeString, function0.invoke());
                    bConsumeNextToken = this.lexer.consumeNextToken();
                    if (bConsumeNextToken != 4) {
                        if (bConsumeNextToken != 7) {
                            AbstractJsonLexer.fail$default(this.lexer, "Expected end of the object or comma", 0, null, 6, null);
                            throw new KotlinNothingValueException();
                        }
                    }
                } else if (bConsumeNextToken == 6) {
                    this.lexer.consumeNextToken((byte) 7);
                } else if (bConsumeNextToken == 4) {
                    if (this.trailingCommaAllowed) {
                        this.lexer.consumeNextToken((byte) 7);
                    } else {
                        JsonExceptionsKt.invalidTrailingComma$default(this.lexer, null, 1, null);
                        throw new KotlinNothingValueException();
                    }
                }
            }
            return new JsonObject(linkedHashMap);
        }
        AbstractJsonLexer.fail$default(this.lexer, "Unexpected leading comma", 0, null, 6, null);
        throw new KotlinNothingValueException();
    }

    public JsonTreeReader(JsonConfiguration configuration, AbstractJsonLexer lexer) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        this.lexer = lexer;
        this.isLenient = configuration.isLenient();
        this.trailingCommaAllowed = configuration.getAllowTrailingComma();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00aa  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0091 -> B:11:0x0033). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object readObject(kotlin.DeepRecursiveScope<kotlin.Unit, kotlinx.serialization.json.JsonElement> r13, kotlin.coroutines.Continuation<? super kotlinx.serialization.json.JsonElement> r14) {
        /*
            Method dump skipped, instructions count: 224
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.serialization.json.internal.JsonTreeReader.readObject(kotlin.DeepRecursiveScope, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
