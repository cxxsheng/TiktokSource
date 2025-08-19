package com.ss.android.ugc.aweme.tools.draftui.drafttrans.core;

import X.C1382590lyQ;
import X.C1382710lyc;
import X.C1383070lzC;
import X.C765970TuS;
import X.InterfaceC1382700lyb;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.util.FileExtKt;
import java.io.BufferedInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.core.TransDataExtKt$writeFile$2", f = "TransDataExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class TransDataExtKt$writeFile$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ int $dataType;
    public final /* synthetic */ C1382710lyc $fileUri;
    public final /* synthetic */ String $path;
    public final /* synthetic */ OutputStream $this_writeFile;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransDataExtKt$writeFile$2(String str, C1382710lyc c1382710lyc, int i, OutputStream outputStream, Continuation<? super TransDataExtKt$writeFile$2> continuation) {
        super(2, continuation);
        this.$path = str;
        this.$fileUri = c1382710lyc;
        this.$dataType = i;
        this.$this_writeFile = outputStream;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransDataExtKt$writeFile$2(this.$path, this.$fileUri, this.$dataType, this.$this_writeFile, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws IOException {
        BufferedInputStream bufferedInputStream;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            BufferedInputStream bufferedInputStream2 = null;
            try {
                File file = new File(this.$path);
                List<String> list = FileExtKt.LIZ;
                int i = 1;
                if (file.isFile() && file.exists()) {
                    String json = C765970TuS.LIZIZ().toJson(this.$fileUri);
                    Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                    String json2 = C765970TuS.LIZIZ().toJson(new C1382590lyQ(json, file.length(), this.$dataType, 1));
                    Intrinsics.checkNotNull(json2);
                    byte[] bytes = json2.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    C1383070lzC.LIZJ(this.$this_writeFile, bytes.length);
                    this.$this_writeFile.write(bytes);
                    InputStream fileInputStream = new FileInputStream(file);
                    if (fileInputStream instanceof BufferedInputStream) {
                        bufferedInputStream = (BufferedInputStream) fileInputStream;
                    } else {
                        bufferedInputStream = new BufferedInputStream(fileInputStream, 8192);
                    }
                    byte[] bArr = new byte[8192];
                    long length = file.length();
                    long j = 0;
                    if (length == 0) {
                        length = -1;
                    }
                    while (true) {
                        int i2 = bufferedInputStream.read(bArr);
                        if (i2 != -1) {
                            InterfaceC1382700lyb interfaceC1382700lybLIZJ = C765970TuS.LIZJ();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("writeFile , curSize : ");
                            sb.append(j);
                            sb.append(" / ");
                            sb.append(length);
                            sb.append(" (");
                            Object[] objArr = new Object[i];
                            objArr[0] = Boxing.boxFloat((j * 100.0f) / length);
                            i = 1;
                            String str = String.format("%.2f", Arrays.copyOf(objArr, 1));
                            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                            sb.append(str);
                            sb.append(')');
                            interfaceC1382700lybLIZJ.d(StringBuilderCache.release(sb));
                            this.$this_writeFile.write(bArr, 0, i2);
                            j += i2;
                            this.$this_writeFile.flush();
                        } else {
                            InterfaceC1382700lyb interfaceC1382700lybLIZJ2 = C765970TuS.LIZJ();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("writeFile , Header : ");
                            sb2.append(json2);
                            interfaceC1382700lybLIZJ2.d(StringBuilderCache.release(sb2));
                            bufferedInputStream.close();
                            return Unit.INSTANCE;
                        }
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } catch (Throwable th) {
                if (0 != 0) {
                    bufferedInputStream2.close();
                }
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
