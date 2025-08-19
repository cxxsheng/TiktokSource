package com.bytedance.express.parser;

import X.AnonymousClass0279;
import X.C1250700iXh;
import X.C1250730iXk;
import X.C1267450iyi;
import X.C1F1K;
import X.C1F1L;
import X.C1F1M;
import X.C1F1N;
import X.C1F1O;
import X.C1F1P;
import X.C1F1Q;
import X.C1F1R;
import X.C1F1S;
import X.C1F1T;
import X.C1F1U;
import X.C718602kX;
import X.C719702ki;
import X.C719802kj;
import X.C720702ks;
import X.C721002kv;
import X.InterfaceC719102kc;
import com.bytedance.express.command.FunctionCommand;
import com.bytedance.express.command.Primitive;
import com.bytedance.express.command.StubFunctionCommand;
import com.bytedance.express.func.FunctionManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.base.interfaces.Func;
import com.bytedance.ruler.base.interfaces.Operator;
import com.bytedance.ruler.base.models.ExprException;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class ExprParser {
    public final C1267450iyi LIZ = new C1267450iyi();
    public final C1F1U LIZIZ = new Object() { // from class: X.1F1U
    };
    public final C718602kX LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1F1U] */
    public ExprParser(C718602kX c718602kX) {
        this.LIZJ = c718602kX;
    }

    public final List<InterfaceC719102kc> LIZ(final String str) {
        InterfaceC719102kc functionCommand;
        InterfaceC719102kc functionCommand2;
        String str2;
        Primitive primitive;
        Object objValueOf;
        char cCharAt;
        C1267450iyi c1267450iyi = this.LIZ;
        c1267450iyi.getClass();
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i2;
            int i4 = i2;
            while (i3 < str.length()) {
                char cCharAt2 = str.charAt(i3);
                String string = "";
                if (cCharAt2 != '\"' && cCharAt2 != '\'') {
                    if (cCharAt2 == '.') {
                        if (i4 < i3) {
                            String strSubstring = str.substring(i4, i3);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            if (Intrinsics.areEqual(strSubstring, "") || '0' > (cCharAt = strSubstring.charAt(0)) || '9' < cCharAt) {
                            }
                            i3++;
                        }
                    } else if (cCharAt2 == ' ' || cCharAt2 == '\r' || cCharAt2 == '\n' || cCharAt2 == '\t' || cCharAt2 == '\f' || cCharAt2 == 160) {
                        if (i4 < i3) {
                            String strSubstring2 = str.substring(i4, i3);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            arrayList.add(new C1F1T(strSubstring2));
                        }
                        i4 = i3 + 1;
                        i3 = i4;
                    }
                    for (String str3 : c1267450iyi.LIZ) {
                        int length = str3.length() + i3;
                        if (length <= str.length()) {
                            String strSubstring3 = str.substring(i3, length);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            if (Intrinsics.areEqual(strSubstring3, str3)) {
                                if (i4 < i3) {
                                    String strSubstring4 = str.substring(i4, i3);
                                    Intrinsics.checkExpressionValueIsNotNull(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    arrayList.add(new C1F1T(strSubstring4));
                                }
                                String strSubstring5 = str.substring(i3, length);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring5, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                arrayList.add(new C1F1T(strSubstring5));
                                i3 = length;
                                i4 = length;
                            }
                        }
                    }
                    i3++;
                } else {
                    int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, cCharAt2, i3 + 1, false, 4, (Object) null);
                    while (true) {
                        if (iIndexOf$default > 0) {
                            if (str.charAt(iIndexOf$default - 1) != '\\') {
                                break;
                            }
                            iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, cCharAt2, iIndexOf$default + 1, false, 4, (Object) null);
                        } else if (iIndexOf$default < 0) {
                            throw new ExprException(107, "string is not close");
                        }
                    }
                    i2 = iIndexOf$default + 1;
                    String strSubstring6 = str.substring(i3, i2);
                    Intrinsics.checkExpressionValueIsNotNull(strSubstring6, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                    int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring6, "\\", 0, false, 6, (Object) null);
                    while (iIndexOf$default2 >= 0) {
                        StringBuilder sb = new StringBuilder();
                        sb.append(string);
                        String strSubstring7 = strSubstring6.substring(0, iIndexOf$default2);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring7, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        sb.append(strSubstring7);
                        String string2 = sb.toString();
                        if (iIndexOf$default2 != strSubstring6.length() - 1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(string2);
                            int i5 = iIndexOf$default2 + 1;
                            int i6 = iIndexOf$default2 + 2;
                            String strSubstring8 = strSubstring6.substring(i5, i6);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring8, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            sb2.append(strSubstring8);
                            string = sb2.toString();
                            strSubstring6 = strSubstring6.substring(i6);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring6, "(this as java.lang.String).substring(startIndex)");
                            iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring6, "\\", 0, false, 6, (Object) null);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("in the string\\error:");
                            sb3.append(strSubstring6);
                            throw new ExprException(107, StringBuilderCache.release(sb3));
                        }
                    }
                    arrayList.add(new C1F1T(string + strSubstring6));
                    if (i4 < i3) {
                        String strSubstring9 = str.substring(i4, i3);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring9, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        arrayList.add(new C1F1T(strSubstring9));
                    }
                }
            }
            if (i4 < i3) {
                String strSubstring10 = str.substring(i4, i3);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring10, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                arrayList.add(new C1F1T(strSubstring10));
            }
            Object[] array = arrayList.toArray(new C1F1T[0]);
            if (array != null) {
                final C1F1T[] c1f1tArr = (C1F1T[]) array;
                C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.parser.ExprParser$parse$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                        C721002kv c721002kv2 = c721002kv;
                        c721002kv2.LIZIZ = "Parse";
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("expr hash:");
                        sb4.append(str.hashCode());
                        sb4.append(" words:");
                        sb4.append(ArraysKt___ArraysKt.joinToString$default(c1f1tArr, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS410S0000000_50.get$arr$(35), 31, (Object) null));
                        c721002kv2.LIZ = StringBuilderCache.release(sb4);
                        return Unit.INSTANCE;
                    }
                });
                C1267450iyi c1267450iyi2 = this.LIZ;
                C718602kX c718602kX = this.LIZJ;
                AnonymousClass0279 anonymousClass0279 = c718602kX.LIZ;
                FunctionManager functionManager = c718602kX.LIZIZ;
                c1267450iyi2.getClass();
                ArrayList arrayList2 = new ArrayList();
                int i7 = 0;
                while (i7 < c1f1tArr.length) {
                    String strRelease = c1f1tArr[i7].LIZ;
                    if (strRelease != null) {
                        final String string3 = StringsKt__StringsKt.trim((CharSequence) strRelease).toString();
                        char cCharAt3 = strRelease.charAt(i);
                        String strSubstring11 = strRelease.substring(strRelease.length() - 1);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring11, "(this as java.lang.String).substring(startIndex)");
                        String lowerCase = strSubstring11.toLowerCase();
                        Intrinsics.checkExpressionValueIsNotNull(lowerCase, "(this as java.lang.String).toLowerCase()");
                        char cCharAt4 = lowerCase.charAt(i);
                        if ('0' <= cCharAt3 && '9' >= cCharAt3) {
                            if (arrayList2.size() > 0) {
                                C1F1Q c1f1q = (C1F1Q) arrayList2.get(arrayList2.size() - 1);
                                if ((c1f1q instanceof C1F1M) && Intrinsics.areEqual(c1f1q.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SERVER) && (arrayList2.size() == 1 || (arrayList2.get(arrayList2.size() - 2) instanceof C1F1M) || (arrayList2.get(arrayList2.size() - 2) instanceof C1F1R) || (arrayList2.get(arrayList2.size() - 2) instanceof C1F1P))) {
                                    arrayList2.remove(arrayList2.size() - 1);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append('-');
                                    sb4.append(strRelease);
                                    strRelease = StringBuilderCache.release(sb4);
                                }
                            }
                            if (cCharAt4 == 'd') {
                                String strSubstring12 = strRelease.substring(0, strRelease.length() - 1);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring12, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                objValueOf = Double.valueOf(Double.valueOf(strSubstring12).doubleValue() + 0.0d);
                                primitive = Primitive.DOUBLE;
                            } else if (cCharAt4 == 'f') {
                                Intrinsics.checkExpressionValueIsNotNull(strRelease.substring(0, strRelease.length() - 1), "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                objValueOf = Double.valueOf(Float.valueOf(r0).floatValue() + 0.0d);
                                primitive = Primitive.FLOAT;
                            } else if (StringsKt__StringsKt.indexOf$default((CharSequence) strRelease, ".", 0, false, 6, (Object) null) >= 0) {
                                String strSubstring13 = strRelease.substring(0, strRelease.length());
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring13, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                objValueOf = Double.valueOf(Double.valueOf(strSubstring13).doubleValue() + 0.0d);
                                primitive = Primitive.DOUBLE;
                            } else if (cCharAt4 == 'l') {
                                String strSubstring14 = strRelease.substring(0, strRelease.length() - 1);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring14, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                objValueOf = Long.valueOf(strSubstring14);
                                primitive = Primitive.LONG;
                            } else {
                                long j = Long.parseLong(strRelease);
                                if (j <= UserPublishActiveness.INVALID_VALUE && j >= Integer.MIN_VALUE) {
                                    primitive = Primitive.INT;
                                    objValueOf = Integer.valueOf((int) j);
                                } else {
                                    primitive = Primitive.LONG;
                                    objValueOf = Long.valueOf(j);
                                }
                            }
                            arrayList2.add(new C1F1K(objValueOf, string3, primitive));
                        } else if (cCharAt3 == '\"') {
                            if (cCharAt4 == '\"' && strRelease.length() >= 2) {
                                String strSubstring15 = strRelease.substring(1, strRelease.length() - 1);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring15, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                arrayList2.add(new C1F1K(strSubstring15, string3, Primitive.STRING));
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("not close string：");
                                sb5.append(strRelease);
                                throw new ExprException(107, StringBuilderCache.release(sb5));
                            }
                        } else if (cCharAt3 == '\'') {
                            if (cCharAt4 == '\'' && strRelease.length() >= 2) {
                                String strSubstring16 = strRelease.substring(1, strRelease.length() - 1);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring16, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                arrayList2.add(new C1F1K(strSubstring16, string3, Primitive.STRING));
                            } else {
                                StringBuilder sb6 = StringBuilderCache.get();
                                sb6.append("not close string：");
                                sb6.append(strRelease);
                                throw new ExprException(107, StringBuilderCache.release(sb6));
                            }
                        } else if (!Intrinsics.areEqual(strRelease, "true") && !Intrinsics.areEqual(strRelease, "false")) {
                            if (Intrinsics.areEqual(strRelease, "null")) {
                                arrayList2.add(new C1F1K(null, string3, Primitive.NULL));
                            } else {
                                Operator operatorLIZ = anonymousClass0279.LIZ(strRelease);
                                if (operatorLIZ != null) {
                                    arrayList2.add(new C1F1M(operatorLIZ, string3));
                                } else if (Intrinsics.areEqual(strRelease, "(")) {
                                    C1F1P c1f1p = new C1F1P(string3);
                                    if (arrayList2.size() > 0) {
                                        C1F1Q c1f1q2 = (C1F1Q) arrayList2.get(arrayList2.size() - 1);
                                        if (c1f1q2 instanceof C1F1O) {
                                            arrayList2.remove(arrayList2.size() - 1);
                                            arrayList2.add(new C1F1L(functionManager.LIZ(((C1F1O) c1f1q2).LIZJ), c1f1q2.LIZ, c1f1q2.LIZIZ));
                                            c1f1p.LIZJ = true;
                                        }
                                    }
                                    arrayList2.add(c1f1p);
                                } else if (Intrinsics.areEqual(strRelease, "[")) {
                                    if (arrayList2.size() > 0 && ((CollectionsKt___CollectionsKt.last((List) arrayList2) instanceof C1F1N) || (CollectionsKt___CollectionsKt.last((List) arrayList2) instanceof C1F1S))) {
                                        str2 = "indexOf";
                                    } else {
                                        str2 = "array";
                                    }
                                    Func funcLIZ = functionManager.LIZ(str2);
                                    if (funcLIZ != null) {
                                        arrayList2.add(new C1F1L(funcLIZ, string3, 0));
                                        C1F1P c1f1p2 = new C1F1P(string3);
                                        c1f1p2.LIZJ = true;
                                        arrayList2.add(c1f1p2);
                                    } else {
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append(str2);
                                        sb7.append(" not support now");
                                        throw new ExprException(103, StringBuilderCache.release(sb7));
                                    }
                                } else if (!Intrinsics.areEqual(strRelease, ")") && !Intrinsics.areEqual(strRelease, "]")) {
                                    if (Intrinsics.areEqual(strRelease, Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                        arrayList2.add(new C1F1Q(string3) { // from class: X.1F1R
                                        });
                                    } else if (new Regex("([A-Za-z_]+[A-Za-z_0-9]*)").matches(strRelease)) {
                                        arrayList2.add(new C1F1O(strRelease, string3));
                                    } else {
                                        if (Intrinsics.areEqual(strRelease, ".")) {
                                            i7++;
                                            if (new Regex("([A-Za-z_]+[A-Za-z_0-9]*)").matches(c1f1tArr[i7].LIZ)) {
                                                Func funcLIZ2 = functionManager.LIZ("dot");
                                                if (funcLIZ2 == null) {
                                                    Intrinsics.throwNpe();
                                                }
                                                arrayList2.add(new C1F1L(funcLIZ2, string3, 0));
                                                C1F1P c1f1p3 = new C1F1P(string3);
                                                c1f1p3.LIZJ = true;
                                                arrayList2.add(c1f1p3);
                                                String str4 = c1f1tArr[i7].LIZ;
                                                arrayList2.add(new C1F1K(str4, str4, Primitive.STRING));
                                                final String str5 = c1f1tArr[i7].LIZ;
                                                arrayList2.add(new C1F1Q(str5) { // from class: X.1F1S
                                                });
                                            }
                                        }
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("invalid identifier");
                                        sb8.append(strRelease);
                                        throw new ExprException(106, StringBuilderCache.release(sb8));
                                    }
                                } else {
                                    arrayList2.add(new C1F1Q(string3) { // from class: X.1F1S
                                    });
                                }
                                i7++;
                                i = 0;
                            }
                        } else {
                            arrayList2.add(new C1F1K(Boolean.valueOf(strRelease), string3, Primitive.BOOL));
                        }
                        i7++;
                        i = 0;
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                    }
                }
                C1F1U c1f1u = this.LIZIZ;
                FunctionManager functionManager2 = this.LIZJ.LIZIZ;
                c1f1u.getClass();
                final ArrayList arrayList3 = new ArrayList();
                Stack stack = new Stack();
                Stack stack2 = new Stack();
                int size = arrayList2.size();
                for (int i8 = 0; i8 < size; i8++) {
                    C1F1Q c1f1q3 = (C1F1Q) arrayList2.get(i8);
                    if (c1f1q3 instanceof C1F1K) {
                        C1F1K c1f1k = (C1F1K) c1f1q3;
                        arrayList3.add(new C719802kj(c1f1k.LIZJ, c1f1k.LIZLLL));
                    } else if (c1f1q3 instanceof C1F1N) {
                        arrayList3.add(((C1F1N) c1f1q3).LIZIZ());
                    } else if (c1f1q3 instanceof C1F1P) {
                        stack.add(c1f1q3);
                        if (((C1F1P) c1f1q3).LIZJ) {
                            int i9 = i8 + 1;
                            if (arrayList2.size() > i9 && (arrayList2.get(i9) instanceof C1F1S)) {
                                stack2.push(0);
                            } else {
                                stack2.push(1);
                            }
                        }
                    } else if (c1f1q3 instanceof C1F1R) {
                        while (true) {
                            if (stack.peek() instanceof C1F1P) {
                                Object objPeek = stack.peek();
                                if (objPeek != null) {
                                    if (((C1F1P) objPeek).LIZJ) {
                                        if (!stack2.empty()) {
                                            stack2.push(Integer.valueOf(((Number) stack2.pop()).intValue() + 1));
                                        } else {
                                            throw new ExprException(107, "fun opDataNumber error");
                                        }
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.express.parser.node.LeftSplitNode");
                                }
                            }
                            C1F1Q c1f1q4 = (C1F1Q) stack.pop();
                            if (c1f1q4 instanceof C1F1M) {
                                arrayList3.add(new C719702ki(((C1F1M) c1f1q4).LIZJ));
                            }
                        }
                    } else if (!(c1f1q3 instanceof C1F1S)) {
                        if (!(c1f1q3 instanceof C1F1M)) {
                            if (c1f1q3 instanceof C1F1L) {
                                while ((!stack.isEmpty()) && c1f1q3.LIZ() <= ((C1F1Q) stack.peek()).LIZ()) {
                                    C1F1Q c1f1q5 = (C1F1Q) stack.pop();
                                    if (c1f1q5 != null) {
                                        arrayList3.add(new C719702ki(((C1F1M) c1f1q5).LIZJ));
                                    } else {
                                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.express.parser.node.OperatorNode");
                                    }
                                }
                                stack.push(c1f1q3);
                            } else {
                                continue;
                            }
                        } else {
                            while ((!stack.isEmpty()) && c1f1q3.LIZ() <= ((C1F1Q) stack.peek()).LIZ()) {
                                C1F1Q c1f1q6 = (C1F1Q) stack.pop();
                                if (c1f1q6 != null) {
                                    arrayList3.add(new C719702ki(((C1F1M) c1f1q6).LIZJ));
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.express.parser.node.OperatorNode");
                                }
                            }
                            stack.push(c1f1q3);
                        }
                    } else {
                        while (!(stack.peek() instanceof C1F1P)) {
                            C1F1Q c1f1q7 = (C1F1Q) stack.pop();
                            if (c1f1q7 instanceof C1F1M) {
                                arrayList3.add(new C719702ki(((C1F1M) c1f1q7).LIZJ));
                            }
                        }
                        stack.pop();
                        if (!stack.isEmpty()) {
                            C1F1Q c1f1q8 = (C1F1Q) stack.peek();
                            if (!(c1f1q8 instanceof C1F1L)) {
                                continue;
                            } else if (!stack2.empty()) {
                                Func func = ((C1F1L) c1f1q8).LIZJ;
                                if (func == null) {
                                    String str6 = c1f1q8.LIZ;
                                    if (str6 == null) {
                                        Intrinsics.throwNpe();
                                    }
                                    Object objPop = stack2.pop();
                                    Intrinsics.checkExpressionValueIsNotNull(objPop, "stackFunOpDataNumber.pop()");
                                    functionCommand2 = new StubFunctionCommand(str6, ((Number) objPop).intValue(), functionManager2);
                                } else {
                                    Integer argsCount = (Integer) stack2.pop();
                                    if ((func instanceof C1250700iXh) || (func instanceof C1250730iXk)) {
                                        argsCount = 2;
                                    }
                                    Intrinsics.checkExpressionValueIsNotNull(argsCount, "argsCount");
                                    functionCommand2 = new FunctionCommand(func, argsCount.intValue());
                                }
                                arrayList3.add(functionCommand2);
                                stack.pop();
                            } else {
                                throw new ExprException(107, "fun opDataNumber error");
                            }
                        } else {
                            continue;
                        }
                    }
                }
                while (!stack.isEmpty()) {
                    C1F1Q c1f1q9 = (C1F1Q) stack.pop();
                    if (c1f1q9 instanceof C1F1M) {
                        arrayList3.add(new C719702ki(((C1F1M) c1f1q9).LIZJ));
                    } else if (!(c1f1q9 instanceof C1F1L)) {
                        continue;
                    } else if (!stack2.empty()) {
                        Func func2 = ((C1F1L) c1f1q9).LIZJ;
                        if (func2 == null) {
                            String str7 = c1f1q9.LIZ;
                            if (str7 == null) {
                                Intrinsics.throwNpe();
                            }
                            Object objPop2 = stack2.pop();
                            Intrinsics.checkExpressionValueIsNotNull(objPop2, "stackFunOpDataNumber.pop()");
                            functionCommand = new StubFunctionCommand(str7, ((Number) objPop2).intValue(), functionManager2);
                        } else {
                            Object objPop3 = stack2.pop();
                            Intrinsics.checkExpressionValueIsNotNull(objPop3, "stackFunOpDataNumber.pop()");
                            functionCommand = new FunctionCommand(func2, ((Number) objPop3).intValue());
                        }
                        arrayList3.add(functionCommand);
                    } else {
                        throw new ExprException(107, "fun opDataNumber error");
                    }
                }
                C720702ks.LIZ(4, new Function1<C721002kv, Unit>() { // from class: com.bytedance.express.parser.ExprParser$parse$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(C721002kv c721002kv) {
                        String strJoinToString$default;
                        C721002kv c721002kv2 = c721002kv;
                        c721002kv2.LIZIZ = "Parse";
                        StringBuilder sb9 = StringBuilderCache.get();
                        sb9.append("expr hash:");
                        sb9.append(str.hashCode());
                        sb9.append(" commands:");
                        List list = arrayList3;
                        if (list != null) {
                            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, (AnonymousClass1) new Function1<InterfaceC719102kc, String>() { // from class: com.bytedance.express.parser.ExprParser$parse$2.1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ String invoke(InterfaceC719102kc interfaceC719102kc) {
                                    String simpleName = interfaceC719102kc.getClass().getSimpleName();
                                    Intrinsics.checkExpressionValueIsNotNull(simpleName, "it::class.java.simpleName");
                                    return simpleName;
                                }
                            }, 31, null);
                        } else {
                            strJoinToString$default = null;
                        }
                        sb9.append(strJoinToString$default);
                        c721002kv2.LIZ = StringBuilderCache.release(sb9);
                        return Unit.INSTANCE;
                    }
                });
                return arrayList3;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
        }
    }
}
