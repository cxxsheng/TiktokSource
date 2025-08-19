package com.bytedance.expressecom.parser;

import X.AbstractC2302281ExL;
import X.C0W7Y;
import X.C1250550iXS;
import X.C1250710iXi;
import X.C1267440iyh;
import X.C1F17;
import X.C1F18;
import X.C1F19;
import X.C1F1A;
import X.C1F1B;
import X.C1F1C;
import X.C1F1D;
import X.C1F1E;
import X.C1F1F;
import X.C1F1G;
import X.C2302151Ex8;
import X.C2302261ExJ;
import X.C2302401ExX;
import X.InterfaceC2302191ExC;
import com.bytedance.expressecom.IEnv;
import com.bytedance.expressecom.command.FunctionCommand;
import com.bytedance.expressecom.command.Primitive;
import com.bytedance.expressecom.command.StubFunctionCommand;
import com.bytedance.expressecom.func.FunctionManager;
import com.bytedance.expressecom.util.ExprStack;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ruler.baseecom.interfaces.Func;
import com.bytedance.ruler.baseecom.models.ExprException;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public final class ExprParser {
    public final C1267440iyh LIZ = new C1267440iyh();
    public final C1F1G LIZIZ = new Object() { // from class: X.1F1G
    };
    public final C2302261ExJ LIZJ;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1F1G] */
    public ExprParser(C2302261ExJ c2302261ExJ) {
        this.LIZJ = c2302261ExJ;
    }

    public final List<InterfaceC2302191ExC> LIZ(String str) throws ExprException, NumberFormatException {
        Object functionCommand;
        Object functionCommand2;
        String str2;
        Primitive primitive;
        Object objValueOf;
        char cCharAt;
        C1267440iyh c1267440iyh = this.LIZ;
        c1267440iyh.getClass();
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
                            arrayList.add(new C2302151Ex8(strSubstring2));
                        }
                        i4 = i3 + 1;
                        i3 = i4;
                    }
                    for (String str3 : c1267440iyh.LIZ) {
                        int length = str3.length() + i3;
                        if (length <= str.length()) {
                            String strSubstring3 = str.substring(i3, length);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring3, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            if (Intrinsics.areEqual(strSubstring3, str3)) {
                                if (i4 < i3) {
                                    String strSubstring4 = str.substring(i4, i3);
                                    Intrinsics.checkExpressionValueIsNotNull(strSubstring4, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                    arrayList.add(new C2302151Ex8(strSubstring4));
                                }
                                String strSubstring5 = str.substring(i3, length);
                                Intrinsics.checkExpressionValueIsNotNull(strSubstring5, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                                arrayList.add(new C2302151Ex8(strSubstring5));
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
                    Object obj = null;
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
                            obj = obj;
                            iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) strSubstring6, "\\", 0, false, 6, obj);
                        } else {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("in the string\\error:");
                            sb3.append(strSubstring6);
                            throw new ExprException(107, StringBuilderCache.release(sb3));
                        }
                    }
                    arrayList.add(new C2302151Ex8(string + strSubstring6));
                    if (i4 < i3) {
                        String strSubstring9 = str.substring(i4, i3);
                        Intrinsics.checkExpressionValueIsNotNull(strSubstring9, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                        arrayList.add(new C2302151Ex8(strSubstring9));
                    }
                }
            }
            if (i4 < i3) {
                String strSubstring10 = str.substring(i4, i3);
                Intrinsics.checkExpressionValueIsNotNull(strSubstring10, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                arrayList.add(new C2302151Ex8(strSubstring10));
            }
            new ALambdaS174S1100000_50(str, arrayList, 8);
            C1267440iyh c1267440iyh2 = this.LIZ;
            C2302261ExJ c2302261ExJ = this.LIZJ;
            C2302401ExX c2302401ExX = c2302261ExJ.LIZ;
            FunctionManager functionManager = c2302261ExJ.LIZIZ;
            c1267440iyh2.getClass();
            ArrayList arrayList2 = new ArrayList();
            int i7 = 0;
            while (i7 < arrayList.size()) {
                Object obj2 = arrayList.get(i7);
                String strRelease = ((C2302151Ex8) arrayList.get(i7)).LIZ;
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
                            C1F1C c1f1c = (C1F1C) arrayList2.get(arrayList2.size() - 1);
                            if ((c1f1c instanceof C1F18) && Intrinsics.areEqual(c1f1c.LIZ, Constants.ACCEPT_TIME_SEPARATOR_SERVER) && (arrayList2.size() == 1 || (arrayList2.get(arrayList2.size() - 2) instanceof C1F18) || (arrayList2.get(arrayList2.size() - 2) instanceof C1F1E) || (arrayList2.get(arrayList2.size() - 2) instanceof C1F1D))) {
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
                        obj2.getClass();
                        arrayList2.add(new C1F17(objValueOf, string3, primitive));
                    } else if (cCharAt3 == '\"') {
                        if (cCharAt4 == '\"' && strRelease.length() >= 2) {
                            String strSubstring15 = strRelease.substring(1, strRelease.length() - 1);
                            Intrinsics.checkExpressionValueIsNotNull(strSubstring15, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                            obj2.getClass();
                            arrayList2.add(new C1F17(strSubstring15, string3, Primitive.STRING));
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
                            obj2.getClass();
                            arrayList2.add(new C1F17(strSubstring16, string3, Primitive.STRING));
                        } else {
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("not close string：");
                            sb6.append(strRelease);
                            throw new ExprException(107, StringBuilderCache.release(sb6));
                        }
                    } else if (!Intrinsics.areEqual(strRelease, "true") && !Intrinsics.areEqual(strRelease, "false")) {
                        if (Intrinsics.areEqual(strRelease, "null")) {
                            obj2.getClass();
                            arrayList2.add(new C1F17(null, string3, Primitive.NULL));
                        } else {
                            AbstractC2302281ExL abstractC2302281ExL = c2302401ExX.LIZ.get(strRelease);
                            if (abstractC2302281ExL != null) {
                                obj2.getClass();
                                arrayList2.add(new C1F18(abstractC2302281ExL, string3));
                            } else if (Intrinsics.areEqual(strRelease, "(")) {
                                obj2.getClass();
                                C1F1D c1f1d = new C1F1D(string3);
                                if (arrayList2.size() > 0) {
                                    C1F1C c1f1c2 = (C1F1C) arrayList2.get(arrayList2.size() - 1);
                                    if (c1f1c2 instanceof C1F1A) {
                                        arrayList2.remove(arrayList2.size() - 1);
                                        arrayList2.add(new C1F19(functionManager.LIZ.get(((C1F1A) c1f1c2).LIZJ), c1f1c2.LIZ, c1f1c2.LIZIZ));
                                        c1f1d.LIZJ = true;
                                    }
                                }
                                arrayList2.add(c1f1d);
                            } else if (Intrinsics.areEqual(strRelease, "[")) {
                                if (arrayList2.size() > 0 && ((CollectionsKt___CollectionsKt.last((List) arrayList2) instanceof C1F1B) || (CollectionsKt___CollectionsKt.last((List) arrayList2) instanceof C1F1F))) {
                                    str2 = "indexOf";
                                } else {
                                    str2 = "array";
                                }
                                Func func = functionManager.LIZ.get(str2);
                                if (func != null) {
                                    obj2.getClass();
                                    arrayList2.add(new C1F19(func, string3, 0));
                                    C1F1D c1f1d2 = new C1F1D(string3);
                                    c1f1d2.LIZJ = true;
                                    arrayList2.add(c1f1d2);
                                } else {
                                    StringBuilder sb7 = StringBuilderCache.get();
                                    sb7.append(str2);
                                    sb7.append(" not support now");
                                    throw new ExprException(103, StringBuilderCache.release(sb7));
                                }
                            } else if (!Intrinsics.areEqual(strRelease, ")") && !Intrinsics.areEqual(strRelease, "]")) {
                                if (Intrinsics.areEqual(strRelease, Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                                    obj2.getClass();
                                    arrayList2.add(new C1F1C(string3) { // from class: X.1F1E
                                    });
                                } else if (C0W7Y.LIZ(strRelease)) {
                                    obj2.getClass();
                                    arrayList2.add(new C1F1A(strRelease, string3));
                                } else {
                                    if (Intrinsics.areEqual(strRelease, ".")) {
                                        i7++;
                                        if (C0W7Y.LIZ(((C2302151Ex8) arrayList.get(i7)).LIZ)) {
                                            Func func2 = functionManager.LIZ.get("dot");
                                            if (func2 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            obj2.getClass();
                                            arrayList2.add(new C1F19(func2, string3, 0));
                                            C1F1D c1f1d3 = new C1F1D(string3);
                                            c1f1d3.LIZJ = true;
                                            arrayList2.add(c1f1d3);
                                            String str4 = ((C2302151Ex8) arrayList.get(i7)).LIZ;
                                            String str5 = ((C2302151Ex8) arrayList.get(i7)).LIZ;
                                            arrayList.get(i7).getClass();
                                            arrayList2.add(new C1F17(str4, str5, Primitive.STRING));
                                            final String str6 = ((C2302151Ex8) arrayList.get(i7)).LIZ;
                                            arrayList.get(i7).getClass();
                                            arrayList2.add(new C1F1C(str6) { // from class: X.1F1F
                                            });
                                        }
                                    }
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("invalid identifier");
                                    sb8.append(strRelease);
                                    throw new ExprException(106, StringBuilderCache.release(sb8));
                                }
                            } else {
                                obj2.getClass();
                                arrayList2.add(new C1F1C(string3) { // from class: X.1F1F
                                });
                            }
                        }
                    } else {
                        Boolean boolValueOf = Boolean.valueOf(strRelease);
                        obj2.getClass();
                        arrayList2.add(new C1F17(boolValueOf, string3, Primitive.BOOL));
                    }
                    i7++;
                    i = 0;
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.CharSequence");
                }
            }
            C1F1G c1f1g = this.LIZIZ;
            FunctionManager functionManager2 = this.LIZJ.LIZIZ;
            c1f1g.getClass();
            ArrayList arrayList3 = new ArrayList();
            Stack stack = new Stack();
            Stack stack2 = new Stack();
            int size = arrayList2.size();
            for (int i8 = 0; i8 < size; i8++) {
                C1F1C c1f1c3 = (C1F1C) arrayList2.get(i8);
                if (c1f1c3 instanceof C1F17) {
                    final T t2 = ((C1F17) c1f1c3).LIZJ;
                    arrayList3.add(new InterfaceC2302191ExC(t2) { // from class: X.1ExE
                        public final T LIZ;

                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            this.LIZ = t2;
                        }

                        @Override // X.InterfaceC2302191ExC
                        public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) {
                            exprStack.push(this.LIZ);
                        }
                    });
                } else if (c1f1c3 instanceof C1F1B) {
                    arrayList3.add(((C1F1B) c1f1c3).LIZJ());
                } else if (c1f1c3 instanceof C1F1D) {
                    stack.add(c1f1c3);
                    if (((C1F1D) c1f1c3).LIZJ) {
                        int i9 = i8 + 1;
                        if (arrayList2.size() > i9 && (arrayList2.get(i9) instanceof C1F1F)) {
                            stack2.push(0);
                        } else {
                            stack2.push(1);
                        }
                    }
                } else if (c1f1c3 instanceof C1F1E) {
                    while (true) {
                        if (stack.peek() instanceof C1F1D) {
                            Object objPeek = stack.peek();
                            if (objPeek != null) {
                                if (((C1F1D) objPeek).LIZJ) {
                                    if (!stack2.empty()) {
                                        stack2.push(Integer.valueOf(((Number) stack2.pop()).intValue() + 1));
                                    } else {
                                        throw new ExprException(107, "fun opDataNumber error");
                                    }
                                }
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.expressecom.parser.node.LeftSplitNode");
                            }
                        }
                        C1F1C c1f1c4 = (C1F1C) stack.pop();
                        if (c1f1c4 instanceof C1F18) {
                            final AbstractC2302281ExL abstractC2302281ExL2 = ((C1F18) c1f1c4).LIZJ;
                            arrayList3.add(new InterfaceC2302191ExC(abstractC2302281ExL2) { // from class: X.1ExD
                                public final AbstractC2302281ExL LIZ;
                                public final int LIZIZ;

                                {
                                    int i10 = abstractC2302281ExL2.LIZJ;
                                    this.LIZ = abstractC2302281ExL2;
                                    this.LIZIZ = i10;
                                }

                                @Override // X.InterfaceC2302191ExC
                                public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
                                    ArrayList arrayList4 = new ArrayList();
                                    int i10 = this.LIZIZ;
                                    for (int i11 = 0; i11 < i10; i11++) {
                                        if (!exprStack.empty()) {
                                            arrayList4.add(0, exprStack.pop());
                                        } else {
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("execute error ");
                                            sb9.append(this.LIZ.LIZ);
                                            throw new ExprException(105, StringBuilderCache.release(sb9));
                                        }
                                    }
                                    exprStack.push(this.LIZ.LIZ(arrayList4));
                                }
                            });
                        }
                    }
                } else if (!(c1f1c3 instanceof C1F1F)) {
                    if (!(c1f1c3 instanceof C1F18)) {
                        if (c1f1c3 instanceof C1F19) {
                            while (!stack.isEmpty()) {
                                int iLIZIZ = c1f1c3.LIZIZ();
                                Object objPeek2 = stack.peek();
                                Intrinsics.checkExpressionValueIsNotNull(objPeek2, "stack.peek()");
                                C1F1C c1f1c5 = (C1F1C) objPeek2;
                                if (iLIZIZ > (c1f1c5.LIZ() ? c1f1c5.LIZIZ() - 1 : c1f1c5.LIZIZ())) {
                                    break;
                                }
                                C1F1C c1f1c6 = (C1F1C) stack.pop();
                                if (c1f1c6 != null) {
                                    final AbstractC2302281ExL abstractC2302281ExL3 = ((C1F18) c1f1c6).LIZJ;
                                    arrayList3.add(new InterfaceC2302191ExC(abstractC2302281ExL3) { // from class: X.1ExD
                                        public final AbstractC2302281ExL LIZ;
                                        public final int LIZIZ;

                                        {
                                            int i10 = abstractC2302281ExL3.LIZJ;
                                            this.LIZ = abstractC2302281ExL3;
                                            this.LIZIZ = i10;
                                        }

                                        @Override // X.InterfaceC2302191ExC
                                        public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
                                            ArrayList arrayList4 = new ArrayList();
                                            int i10 = this.LIZIZ;
                                            for (int i11 = 0; i11 < i10; i11++) {
                                                if (!exprStack.empty()) {
                                                    arrayList4.add(0, exprStack.pop());
                                                } else {
                                                    StringBuilder sb9 = StringBuilderCache.get();
                                                    sb9.append("execute error ");
                                                    sb9.append(this.LIZ.LIZ);
                                                    throw new ExprException(105, StringBuilderCache.release(sb9));
                                                }
                                            }
                                            exprStack.push(this.LIZ.LIZ(arrayList4));
                                        }
                                    });
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type com.bytedance.expressecom.parser.node.OperatorNode");
                                }
                            }
                            stack.push(c1f1c3);
                        } else {
                            continue;
                        }
                    } else {
                        while (!stack.isEmpty()) {
                            int iLIZIZ2 = c1f1c3.LIZIZ();
                            Object objPeek3 = stack.peek();
                            Intrinsics.checkExpressionValueIsNotNull(objPeek3, "stack.peek()");
                            C1F1C c1f1c7 = (C1F1C) objPeek3;
                            if (iLIZIZ2 > (c1f1c7.LIZ() ? c1f1c7.LIZIZ() - 1 : c1f1c7.LIZIZ())) {
                                break;
                            }
                            C1F1C c1f1c8 = (C1F1C) stack.pop();
                            if (c1f1c8 != null) {
                                final AbstractC2302281ExL abstractC2302281ExL4 = ((C1F18) c1f1c8).LIZJ;
                                arrayList3.add(new InterfaceC2302191ExC(abstractC2302281ExL4) { // from class: X.1ExD
                                    public final AbstractC2302281ExL LIZ;
                                    public final int LIZIZ;

                                    {
                                        int i10 = abstractC2302281ExL4.LIZJ;
                                        this.LIZ = abstractC2302281ExL4;
                                        this.LIZIZ = i10;
                                    }

                                    @Override // X.InterfaceC2302191ExC
                                    public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
                                        ArrayList arrayList4 = new ArrayList();
                                        int i10 = this.LIZIZ;
                                        for (int i11 = 0; i11 < i10; i11++) {
                                            if (!exprStack.empty()) {
                                                arrayList4.add(0, exprStack.pop());
                                            } else {
                                                StringBuilder sb9 = StringBuilderCache.get();
                                                sb9.append("execute error ");
                                                sb9.append(this.LIZ.LIZ);
                                                throw new ExprException(105, StringBuilderCache.release(sb9));
                                            }
                                        }
                                        exprStack.push(this.LIZ.LIZ(arrayList4));
                                    }
                                });
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type com.bytedance.expressecom.parser.node.OperatorNode");
                            }
                        }
                        stack.push(c1f1c3);
                    }
                } else {
                    while (!(stack.peek() instanceof C1F1D)) {
                        C1F1C c1f1c9 = (C1F1C) stack.pop();
                        if (c1f1c9 instanceof C1F18) {
                            final AbstractC2302281ExL abstractC2302281ExL5 = ((C1F18) c1f1c9).LIZJ;
                            arrayList3.add(new InterfaceC2302191ExC(abstractC2302281ExL5) { // from class: X.1ExD
                                public final AbstractC2302281ExL LIZ;
                                public final int LIZIZ;

                                {
                                    int i10 = abstractC2302281ExL5.LIZJ;
                                    this.LIZ = abstractC2302281ExL5;
                                    this.LIZIZ = i10;
                                }

                                @Override // X.InterfaceC2302191ExC
                                public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
                                    ArrayList arrayList4 = new ArrayList();
                                    int i10 = this.LIZIZ;
                                    for (int i11 = 0; i11 < i10; i11++) {
                                        if (!exprStack.empty()) {
                                            arrayList4.add(0, exprStack.pop());
                                        } else {
                                            StringBuilder sb9 = StringBuilderCache.get();
                                            sb9.append("execute error ");
                                            sb9.append(this.LIZ.LIZ);
                                            throw new ExprException(105, StringBuilderCache.release(sb9));
                                        }
                                    }
                                    exprStack.push(this.LIZ.LIZ(arrayList4));
                                }
                            });
                        }
                    }
                    stack.pop();
                    if (!stack.isEmpty()) {
                        C1F1C c1f1c10 = (C1F1C) stack.peek();
                        if (!(c1f1c10 instanceof C1F19)) {
                            continue;
                        } else if (!stack2.empty()) {
                            Func func3 = ((C1F19) c1f1c10).LIZJ;
                            if (func3 == null) {
                                String str7 = c1f1c10.LIZ;
                                if (str7 == null) {
                                    Intrinsics.throwNpe();
                                }
                                Object objPop = stack2.pop();
                                Intrinsics.checkExpressionValueIsNotNull(objPop, "stackFunOpDataNumber.pop()");
                                functionCommand2 = new StubFunctionCommand(str7, ((Number) objPop).intValue(), functionManager2);
                            } else {
                                Integer argsCount = (Integer) stack2.pop();
                                if ((func3 instanceof C1250710iXi) || (func3 instanceof C1250550iXS)) {
                                    argsCount = 2;
                                }
                                Intrinsics.checkExpressionValueIsNotNull(argsCount, "argsCount");
                                functionCommand2 = new FunctionCommand(func3, argsCount.intValue());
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
                C1F1C c1f1c11 = (C1F1C) stack.pop();
                if (c1f1c11 instanceof C1F18) {
                    final AbstractC2302281ExL abstractC2302281ExL6 = ((C1F18) c1f1c11).LIZJ;
                    arrayList3.add(new InterfaceC2302191ExC(abstractC2302281ExL6) { // from class: X.1ExD
                        public final AbstractC2302281ExL LIZ;
                        public final int LIZIZ;

                        {
                            int i10 = abstractC2302281ExL6.LIZJ;
                            this.LIZ = abstractC2302281ExL6;
                            this.LIZIZ = i10;
                        }

                        @Override // X.InterfaceC2302191ExC
                        public final void LIZ(ExprStack<Object> exprStack, IEnv iEnv, C2302241ExH c2302241ExH) throws ExprException {
                            ArrayList arrayList4 = new ArrayList();
                            int i10 = this.LIZIZ;
                            for (int i11 = 0; i11 < i10; i11++) {
                                if (!exprStack.empty()) {
                                    arrayList4.add(0, exprStack.pop());
                                } else {
                                    StringBuilder sb9 = StringBuilderCache.get();
                                    sb9.append("execute error ");
                                    sb9.append(this.LIZ.LIZ);
                                    throw new ExprException(105, StringBuilderCache.release(sb9));
                                }
                            }
                            exprStack.push(this.LIZ.LIZ(arrayList4));
                        }
                    });
                } else if (!(c1f1c11 instanceof C1F19)) {
                    continue;
                } else if (!stack2.empty()) {
                    Func func4 = ((C1F19) c1f1c11).LIZJ;
                    if (func4 == null) {
                        String str8 = c1f1c11.LIZ;
                        if (str8 == null) {
                            Intrinsics.throwNpe();
                        }
                        Object objPop2 = stack2.pop();
                        Intrinsics.checkExpressionValueIsNotNull(objPop2, "stackFunOpDataNumber.pop()");
                        functionCommand = new StubFunctionCommand(str8, ((Number) objPop2).intValue(), functionManager2);
                    } else {
                        Object objPop3 = stack2.pop();
                        Intrinsics.checkExpressionValueIsNotNull(objPop3, "stackFunOpDataNumber.pop()");
                        functionCommand = new FunctionCommand(func4, ((Number) objPop3).intValue());
                    }
                    arrayList3.add(functionCommand);
                } else {
                    throw new ExprException(107, "fun opDataNumber error");
                }
            }
            new ALambdaS174S1100000_50(str, arrayList3, 9);
            return arrayList3;
        }
    }
}
