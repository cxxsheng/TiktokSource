package io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.js.string;

import X.C0EWV;
import X.C0EXC;
import X.C0EXP;
import X.C370400EXj;
import X.InterfaceC370350EXe;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes54.dex */
public final class JsStringContext implements InterfaceC370350EXe {
    public static final JsStringContext LIZIZ = new JsStringContext();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Type inference failed for: r0v64, types: [X.0EWb] */
    public final C0EWV LIZ(final C0EWV parent, String str, List<? extends C0EWV> list) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (str != null) {
            switch (str.hashCode()) {
                case -1555538761:
                    if (str.equals("startsWith")) {
                        C370400EXj.LIZIZ(str, list);
                        final C0EWV searchString = C0EXC.LIZIZ(list, 0, "searchString");
                        Intrinsics.checkNotNull(searchString);
                        final C0EWV c0ewvLIZIZ = C0EXC.LIZIZ(list, 1, "position");
                        Intrinsics.checkNotNullParameter(searchString, "searchString");
                        return new C0EWV() { // from class: X.0EY4
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                Object objLIZ;
                                Number number;
                                boolean zStartsWith$default;
                                C0EWV c0ewv = parent;
                                C0EWV c0ewv2 = searchString;
                                C0EWV c0ewv3 = c0ewvLIZIZ;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ2 = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) objLIZ2;
                                Object objLIZ3 = c0ewv2.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
                                String str3 = (String) objLIZ3;
                                if (c0ewv3 != null) {
                                    objLIZ = c0ewv3.LIZ(property, context, state);
                                } else {
                                    objLIZ = null;
                                }
                                if (objLIZ instanceof Number) {
                                    number = (Number) objLIZ;
                                } else {
                                    number = null;
                                }
                                if (number == null) {
                                    zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(str2, str3, false, 2, null);
                                } else {
                                    zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(StringsKt___StringsKt.drop(str2, number.intValue()), str3, false, 2, null);
                                }
                                return Boolean.valueOf(zStartsWith$default);
                            }
                        };
                    }
                    break;
                case -1464939364:
                    if (!str.equals("toLocaleLowerCase")) {
                        return null;
                    }
                    final JsStringContext$interpret$2 block = JsStringContext$interpret$2.INSTANCE;
                    Intrinsics.checkNotNullParameter(block, "block");
                    return new C0EWV() { // from class: X.0EXv
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            Function1 function1 = block;
                            C0EWV c0ewv = parent;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            return function1.invoke(c0ewv.LIZ(property, context, state));
                        }
                    };
                case -1361633751:
                    if (!str.equals("charAt")) {
                        return null;
                    }
                    C370400EXj.LIZ(1, str, list);
                    return new C0EXP(parent, C0EXC.LIZ(0, list));
                case -1233067443:
                    if (!str.equals("replaceAll")) {
                        return null;
                    }
                    C370400EXj.LIZIZ(str, list);
                    final C0EWV pattern = C0EXC.LIZIZ(list, 0, "pattern");
                    Intrinsics.checkNotNull(pattern);
                    final C0EWV replacement = C0EXC.LIZIZ(list, 1, "replacement");
                    Intrinsics.checkNotNull(replacement);
                    final boolean zEndsWith$default = StringsKt__StringsJVMKt.endsWith$default(str, "All", false, 2, null);
                    Intrinsics.checkNotNullParameter(pattern, "pattern");
                    Intrinsics.checkNotNullParameter(replacement, "replacement");
                    return new C0EWV() { // from class: X.0EY9
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            C0EWV c0ewv = parent;
                            C0EWV c0ewv2 = pattern;
                            C0EWV c0ewv3 = replacement;
                            boolean z = zEndsWith$default;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Object objLIZ = c0ewv.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objLIZ;
                            Object objLIZ2 = c0ewv2.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) objLIZ2;
                            Object objLIZ3 = c0ewv3.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) objLIZ3;
                            if (str3.length() == 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str4);
                                sb.append(str2);
                                return StringBuilderCache.release(sb);
                            }
                            if (z) {
                                return StringsKt__StringsJVMKt.replace$default(str2, str3, str4, false, 4, (Object) null);
                            }
                            return StringsKt__StringsJVMKt.replaceFirst$default(str2, str3, str4, false, 4, (Object) null);
                        }
                    };
                case -1137582698:
                    if (!str.equals("toLowerCase")) {
                        return null;
                    }
                    final JsStringContext$interpret$3 block2 = JsStringContext$interpret$3.INSTANCE;
                    Intrinsics.checkNotNullParameter(block2, "block");
                    return new C0EWV() { // from class: X.0EXv
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            Function1 function1 = block2;
                            C0EWV c0ewv = parent;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            return function1.invoke(c0ewv.LIZ(property, context, state));
                        }
                    };
                case -1059745447:
                    if (!str.equals("trimEnd")) {
                        return null;
                    }
                    final boolean z = !Intrinsics.areEqual(str, "trimEnd");
                    final boolean z2 = !Intrinsics.areEqual(str, "trimStart");
                    return new C0EWV() { // from class: X.0EYC
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            C0EWV c0ewv = parent;
                            boolean z3 = z;
                            boolean z4 = z2;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Object objLIZ = c0ewv.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objLIZ;
                            if (z3) {
                                if (z4) {
                                    return StringsKt__StringsKt.trim((CharSequence) str2).toString();
                                }
                                return StringsKt__StringsKt.trimStart((CharSequence) str2).toString();
                            }
                            if (!z4) {
                                return str2;
                            }
                            return StringsKt__StringsKt.trimEnd((CharSequence) str2).toString();
                        }
                    };
                case -995871928:
                    if (str.equals("padEnd")) {
                        C370400EXj.LIZIZ(str, list);
                        final C0EWV targetLength = C0EXC.LIZIZ(list, 0, "targetLength");
                        Intrinsics.checkNotNull(targetLength);
                        final C0EWV c0ewvLIZIZ2 = C0EXC.LIZIZ(list, 1, "padString");
                        Intrinsics.checkNotNullParameter(targetLength, "targetLength");
                        return new C0EWV() { // from class: X.0EY6
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                Object objLIZ;
                                C0EWV c0ewv = parent;
                                C0EWV c0ewv2 = c0ewvLIZIZ2;
                                C0EWV c0ewv3 = targetLength;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ2 = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) objLIZ2;
                                if (c0ewv2 != null) {
                                    objLIZ = c0ewv2.LIZ(property, context, state);
                                } else {
                                    objLIZ = null;
                                }
                                String str3 = (String) objLIZ;
                                if (str3 == null) {
                                    str3 = " ";
                                }
                                Object objLIZ3 = c0ewv3.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.Number");
                                int iIntValue = ((Number) objLIZ3).intValue();
                                StringBuilder sb = new StringBuilder(iIntValue);
                                sb.append(str2);
                                while (sb.length() < iIntValue) {
                                    sb.append(StringsKt___StringsKt.take(str3, iIntValue - sb.length()));
                                }
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return string;
                            }
                        };
                    }
                    break;
                case -934531685:
                    if (str.equals("repeat")) {
                        C370400EXj.LIZIZ(str, list);
                        final C0EWV count = C0EXC.LIZ(0, list);
                        Intrinsics.checkNotNullParameter(count, "count");
                        return new C0EWV() { // from class: X.0EYA
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                C0EWV c0ewv = parent;
                                C0EWV c0ewv2 = count;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                                Object objLIZ2 = c0ewv2.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Number");
                                return StringsKt__StringsJVMKt.repeat((String) objLIZ, ((Number) objLIZ2).intValue());
                            }
                        };
                    }
                    break;
                case -891529231:
                    if (!str.equals("substr")) {
                        return null;
                    }
                    C370400EXj.LIZIZ(str, list);
                    final C0EWV start = C0EXC.LIZIZ(list, 0, "start", "indexStart");
                    Intrinsics.checkNotNull(start);
                    final C0EWV c0ewvLIZIZ3 = C0EXC.LIZIZ(list, 1, "end", "indexEnd");
                    Intrinsics.checkNotNullParameter(start, "start");
                    return new C0EWV() { // from class: X.0EY7
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            int length;
                            Number number;
                            C0EWV c0ewv = parent;
                            C0EWV c0ewv2 = start;
                            C0EWV c0ewv3 = c0ewvLIZIZ3;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Object objLIZ = c0ewv.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objLIZ;
                            Object objLIZ2 = c0ewv2.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Number");
                            int iIntValue = ((Number) objLIZ2).intValue();
                            Object objLIZ3 = null;
                            if (c0ewv3 != null) {
                                objLIZ3 = c0ewv3.LIZ(property, context, state);
                            }
                            if ((objLIZ3 instanceof Number) && (number = (Number) objLIZ3) != null) {
                                length = RangesKt___RangesKt.coerceAtMost(number.intValue(), str2.length());
                            } else {
                                length = str2.length();
                            }
                            String strSubstring = str2.substring(iIntValue, length);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            return strSubstring;
                        }
                    };
                case -725955171:
                    if (!str.equals("toLocaleUppercase")) {
                        return null;
                    }
                    final Function1 block22 = JsStringContext$interpret$3.INSTANCE;
                    Intrinsics.checkNotNullParameter(block22, "block");
                    return new C0EWV() { // from class: X.0EXv
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            Function1 function1 = block22;
                            C0EWV c0ewv = parent;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            return function1.invoke(c0ewv.LIZ(property, context, state));
                        }
                    };
                case -495016608:
                    if (!str.equals("trimStart")) {
                        return null;
                    }
                    final boolean z3 = !Intrinsics.areEqual(str, "trimEnd");
                    final boolean z22 = !Intrinsics.areEqual(str, "trimStart");
                    return new C0EWV() { // from class: X.0EYC
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            C0EWV c0ewv = parent;
                            boolean z32 = z3;
                            boolean z4 = z22;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Object objLIZ = c0ewv.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objLIZ;
                            if (z32) {
                                if (z4) {
                                    return StringsKt__StringsKt.trim((CharSequence) str2).toString();
                                }
                                return StringsKt__StringsKt.trimStart((CharSequence) str2).toString();
                            }
                            if (!z4) {
                                return str2;
                            }
                            return StringsKt__StringsKt.trimEnd((CharSequence) str2).toString();
                        }
                    };
                case -398598505:
                    if (!str.equals("toUppercase")) {
                        return null;
                    }
                    final Function1 block3 = JsStringContext$interpret$2.INSTANCE;
                    Intrinsics.checkNotNullParameter(block3, "block");
                    return new C0EWV() { // from class: X.0EXv
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            Function1 function1 = block3;
                            C0EWV c0ewv = parent;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            return function1.invoke(c0ewv.LIZ(property, context, state));
                        }
                    };
                case 3123:
                    if (!str.equals("at")) {
                        return null;
                    }
                    C370400EXj.LIZ(1, str, list);
                    return new C0EXP(parent, C0EXC.LIZ(0, list));
                case 3568674:
                    if (!str.equals("trim")) {
                        return null;
                    }
                    final boolean z32 = !Intrinsics.areEqual(str, "trimEnd");
                    final boolean z222 = !Intrinsics.areEqual(str, "trimStart");
                    return new C0EWV() { // from class: X.0EYC
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            C0EWV c0ewv = parent;
                            boolean z322 = z32;
                            boolean z4 = z222;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Object objLIZ = c0ewv.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objLIZ;
                            if (z322) {
                                if (z4) {
                                    return StringsKt__StringsKt.trim((CharSequence) str2).toString();
                                }
                                return StringsKt__StringsKt.trimStart((CharSequence) str2).toString();
                            }
                            if (!z4) {
                                return str2;
                            }
                            return StringsKt__StringsKt.trimEnd((CharSequence) str2).toString();
                        }
                    };
                case 90259659:
                    if (str.equals("includes")) {
                        C370400EXj.LIZIZ(str, list);
                        final C0EWV searchString2 = C0EXC.LIZIZ(list, 0, "searchString");
                        Intrinsics.checkNotNull(searchString2);
                        final C0EWV c0ewvLIZIZ4 = C0EXC.LIZIZ(list, 1, "position");
                        Intrinsics.checkNotNullParameter(searchString2, "searchString");
                        return new C0EWV() { // from class: X.0EY3
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                Object objLIZ;
                                Number number;
                                boolean zContains$default;
                                C0EWV c0ewv = parent;
                                C0EWV c0ewv2 = searchString2;
                                C0EWV c0ewv3 = c0ewvLIZIZ4;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ2 = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) objLIZ2;
                                Object objLIZ3 = c0ewv2.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
                                String str3 = (String) objLIZ3;
                                if (c0ewv3 != null) {
                                    objLIZ = c0ewv3.LIZ(property, context, state);
                                } else {
                                    objLIZ = null;
                                }
                                if (objLIZ instanceof Number) {
                                    number = (Number) objLIZ;
                                } else {
                                    number = null;
                                }
                                if (number == null) {
                                    zContains$default = StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) str3, false, 2, (Object) null);
                                } else {
                                    zContains$default = StringsKt__StringsKt.contains$default((CharSequence) StringsKt___StringsKt.drop(str2, number.intValue()), (CharSequence) str3, false, 2, (Object) null);
                                }
                                return Boolean.valueOf(zContains$default);
                            }
                        };
                    }
                    break;
                case 103668165:
                    if (str.equals("match")) {
                        C370400EXj.LIZIZ(str, list);
                        final C0EWV regexp = C0EXC.LIZ(0, list);
                        Intrinsics.checkNotNullParameter(regexp, "regexp");
                        return new C0EWV() { // from class: X.0EYB
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                C0EWV c0ewv = parent;
                                C0EWV c0ewv2 = regexp;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                                Object objLIZ2 = c0ewv2.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                                return Boolean.valueOf(new Regex((String) objLIZ2).matches((String) objLIZ));
                            }
                        };
                    }
                    break;
                case 397153782:
                    if (str.equals("charCodeAt")) {
                        C370400EXj.LIZ(1, str, list);
                        final C0EWV c0ewvLIZ = C0EXC.LIZ(0, list);
                        final ?? r0 = new Function4() { // from class: X.0EWb
                            @Override // kotlin.jvm.functions.Function4
                            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                                C0EWV c0ewv = c0ewvLIZ;
                                String withCast = (String) obj;
                                C0ET8<? extends Object> property = (C0ET8) obj2;
                                C0EX9 context = (C0EX9) obj3;
                                C0EV2 state = (C0EV2) obj4;
                                Intrinsics.checkNotNullParameter(withCast, "$this$withCast");
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Number");
                                return Integer.valueOf(withCast.charAt(((Number) objLIZ).intValue()));
                            }
                        };
                        return new C0EWV() { // from class: X.0EWc
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                Function4 function4 = r0;
                                C0EWV c0ewv = parent;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                return function4.invoke(c0ewv.LIZ(property, context, state), property, context, state);
                            }
                        };
                    }
                    break;
                case 530542161:
                    if (!str.equals("substring")) {
                        return null;
                    }
                    C370400EXj.LIZIZ(str, list);
                    final C0EWV start2 = C0EXC.LIZIZ(list, 0, "start", "indexStart");
                    Intrinsics.checkNotNull(start2);
                    final C0EWV c0ewvLIZIZ32 = C0EXC.LIZIZ(list, 1, "end", "indexEnd");
                    Intrinsics.checkNotNullParameter(start2, "start");
                    return new C0EWV() { // from class: X.0EY7
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            int length;
                            Number number;
                            C0EWV c0ewv = parent;
                            C0EWV c0ewv2 = start2;
                            C0EWV c0ewv3 = c0ewvLIZIZ32;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Object objLIZ = c0ewv.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objLIZ;
                            Object objLIZ2 = c0ewv2.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.Number");
                            int iIntValue = ((Number) objLIZ2).intValue();
                            Object objLIZ3 = null;
                            if (c0ewv3 != null) {
                                objLIZ3 = c0ewv3.LIZ(property, context, state);
                            }
                            if ((objLIZ3 instanceof Number) && (number = (Number) objLIZ3) != null) {
                                length = RangesKt___RangesKt.coerceAtMost(number.intValue(), str2.length());
                            } else {
                                length = str2.length();
                            }
                            String strSubstring = str2.substring(iIntValue, length);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            return strSubstring;
                        }
                    };
                case 757893007:
                    if (str.equals("padStart")) {
                        C370400EXj.LIZIZ(str, list);
                        final C0EWV targetLength2 = C0EXC.LIZIZ(list, 0, "targetLength");
                        Intrinsics.checkNotNull(targetLength2);
                        final C0EWV c0ewvLIZIZ5 = C0EXC.LIZIZ(list, 1, "padString");
                        Intrinsics.checkNotNullParameter(targetLength2, "targetLength");
                        return new C0EWV() { // from class: X.0EY5
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                Object objLIZ;
                                C0EWV c0ewv = parent;
                                C0EWV c0ewv2 = c0ewvLIZIZ5;
                                C0EWV c0ewv3 = targetLength2;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ2 = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) objLIZ2;
                                if (c0ewv2 != null) {
                                    objLIZ = c0ewv2.LIZ(property, context, state);
                                } else {
                                    objLIZ = null;
                                }
                                String str3 = (String) objLIZ;
                                if (str3 == null) {
                                    str3 = " ";
                                }
                                Object objLIZ3 = c0ewv3.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.Number");
                                int iIntValue = ((Number) objLIZ3).intValue();
                                int length = iIntValue - str2.length();
                                StringBuilder sb = new StringBuilder(iIntValue);
                                while (sb.length() < length) {
                                    sb.append(StringsKt___StringsKt.take(str3, length - sb.length()));
                                }
                                sb.append(str2);
                                String string = sb.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                return string;
                            }
                        };
                    }
                    break;
                case 1094496948:
                    if (!str.equals("replace")) {
                        return null;
                    }
                    C370400EXj.LIZIZ(str, list);
                    final C0EWV pattern2 = C0EXC.LIZIZ(list, 0, "pattern");
                    Intrinsics.checkNotNull(pattern2);
                    final C0EWV replacement2 = C0EXC.LIZIZ(list, 1, "replacement");
                    Intrinsics.checkNotNull(replacement2);
                    final boolean zEndsWith$default2 = StringsKt__StringsJVMKt.endsWith$default(str, "All", false, 2, null);
                    Intrinsics.checkNotNullParameter(pattern2, "pattern");
                    Intrinsics.checkNotNullParameter(replacement2, "replacement");
                    return new C0EWV() { // from class: X.0EY9
                        @Override // X.C0EWV
                        public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                            C0EWV c0ewv = parent;
                            C0EWV c0ewv2 = pattern2;
                            C0EWV c0ewv3 = replacement2;
                            boolean z4 = zEndsWith$default2;
                            Intrinsics.checkNotNullParameter(property, "property");
                            Intrinsics.checkNotNullParameter(context, "context");
                            Intrinsics.checkNotNullParameter(state, "state");
                            Object objLIZ = c0ewv.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.String");
                            String str2 = (String) objLIZ;
                            Object objLIZ2 = c0ewv2.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                            String str3 = (String) objLIZ2;
                            Object objLIZ3 = c0ewv3.LIZ(property, context, state);
                            Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
                            String str4 = (String) objLIZ3;
                            if (str3.length() == 0) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(str4);
                                sb.append(str2);
                                return StringBuilderCache.release(sb);
                            }
                            if (z4) {
                                return StringsKt__StringsJVMKt.replace$default(str2, str3, str4, false, 4, (Object) null);
                            }
                            return StringsKt__StringsJVMKt.replaceFirst$default(str2, str3, str4, false, 4, (Object) null);
                        }
                    };
                case 1743158238:
                    if (str.equals("endsWith")) {
                        C370400EXj.LIZIZ(str, list);
                        final C0EWV searchString3 = C0EXC.LIZIZ(list, 0, "searchString");
                        Intrinsics.checkNotNull(searchString3);
                        final C0EWV c0ewvLIZIZ6 = C0EXC.LIZIZ(list, 1, "endPosition");
                        Intrinsics.checkNotNullParameter(searchString3, "searchString");
                        return new C0EWV() { // from class: X.0EY8
                            @Override // X.C0EWV
                            public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
                                Object objLIZ;
                                Number number;
                                boolean zEndsWith$default3;
                                C0EWV c0ewv = parent;
                                C0EWV c0ewv2 = searchString3;
                                C0EWV c0ewv3 = c0ewvLIZIZ6;
                                Intrinsics.checkNotNullParameter(property, "property");
                                Intrinsics.checkNotNullParameter(context, "context");
                                Intrinsics.checkNotNullParameter(state, "state");
                                Object objLIZ2 = c0ewv.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ2, "null cannot be cast to non-null type kotlin.String");
                                String str2 = (String) objLIZ2;
                                Object objLIZ3 = c0ewv2.LIZ(property, context, state);
                                Intrinsics.checkNotNull(objLIZ3, "null cannot be cast to non-null type kotlin.String");
                                String str3 = (String) objLIZ3;
                                if (c0ewv3 != null) {
                                    objLIZ = c0ewv3.LIZ(property, context, state);
                                } else {
                                    objLIZ = null;
                                }
                                if (objLIZ instanceof Number) {
                                    number = (Number) objLIZ;
                                } else {
                                    number = null;
                                }
                                if (number == null) {
                                    zEndsWith$default3 = StringsKt__StringsJVMKt.endsWith$default(str2, str3, false, 2, null);
                                } else {
                                    zEndsWith$default3 = StringsKt__StringsJVMKt.endsWith$default(StringsKt___StringsKt.take(str2, number.intValue()), str3, false, 2, null);
                                }
                                return Boolean.valueOf(zEndsWith$default3);
                            }
                        };
                    }
                    break;
            }
        }
        return null;
    }
}
