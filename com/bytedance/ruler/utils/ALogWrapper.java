package com.bytedance.ruler.utils;

import X.C0HJB;
import X.C721002kv;
import X.C721202kx;
import X.InterfaceC721902l4;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ALogWrapper {
    public int LIZ = 5;

    public final void LIZ(final int i, final Function1<? super C721002kv, Unit> function1) {
        if (i >= this.LIZ) {
            if (Intrinsics.areEqual(AsyncExecutorKt.LIZIZ.get(), Boolean.TRUE)) {
                AsyncExecutorKt.LIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.utils.ALogWrapper$log$$inlined$runInLogThread$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        InterfaceC721902l4 interfaceC721902l4LIZJ;
                        C721002kv c721002kv = new C721002kv();
                        function1.invoke(c721002kv);
                        int i2 = i;
                        String str = "";
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        if (i2 == 5 && (interfaceC721902l4LIZJ = C721202kx.LIZJ()) != null) {
                                            String str2 = c721002kv.LIZIZ;
                                            String str3 = c721002kv.LIZ;
                                            if (str3 != null) {
                                                str = str3;
                                            }
                                            interfaceC721902l4LIZJ.e(str2, str, c721002kv.LIZJ);
                                        }
                                    } else {
                                        InterfaceC721902l4 interfaceC721902l4LIZJ2 = C721202kx.LIZJ();
                                        if (interfaceC721902l4LIZJ2 != null) {
                                            String str4 = c721002kv.LIZIZ;
                                            String str5 = c721002kv.LIZ;
                                            if (str5 != null) {
                                                str = str5;
                                            }
                                            interfaceC721902l4LIZJ2.w(str4, str, c721002kv.LIZJ);
                                        }
                                    }
                                } else {
                                    InterfaceC721902l4 interfaceC721902l4LIZJ3 = C721202kx.LIZJ();
                                    if (interfaceC721902l4LIZJ3 != null) {
                                        String str6 = c721002kv.LIZIZ;
                                        String str7 = c721002kv.LIZ;
                                        if (str7 != null) {
                                            str = str7;
                                        }
                                        interfaceC721902l4LIZJ3.i(str6, str);
                                    }
                                }
                            } else {
                                InterfaceC721902l4 interfaceC721902l4LIZJ4 = C721202kx.LIZJ();
                                if (interfaceC721902l4LIZJ4 != null) {
                                    String str8 = c721002kv.LIZIZ;
                                    String str9 = c721002kv.LIZ;
                                    if (str9 != null) {
                                        str = str9;
                                    }
                                    interfaceC721902l4LIZJ4.d(str8, str);
                                }
                            }
                        } else {
                            InterfaceC721902l4 interfaceC721902l4LIZJ5 = C721202kx.LIZJ();
                            if (interfaceC721902l4LIZJ5 != null) {
                                String str10 = c721002kv.LIZIZ;
                                String str11 = c721002kv.LIZ;
                                if (str11 != null) {
                                    str = str11;
                                }
                                interfaceC721902l4LIZJ5.v(str10, str);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            } else {
                TransmitHandler transmitHandler = C0HJB.LIZ;
                C0HJB.LIZIZ(new Function0<Unit>() { // from class: com.bytedance.ruler.utils.ALogWrapper$log$$inlined$runInLogThread$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        InterfaceC721902l4 interfaceC721902l4LIZJ;
                        C721002kv c721002kv = new C721002kv();
                        function1.invoke(c721002kv);
                        int i2 = i;
                        String str = "";
                        if (i2 != 1) {
                            if (i2 != 2) {
                                if (i2 != 3) {
                                    if (i2 != 4) {
                                        if (i2 == 5 && (interfaceC721902l4LIZJ = C721202kx.LIZJ()) != null) {
                                            String str2 = c721002kv.LIZIZ;
                                            String str3 = c721002kv.LIZ;
                                            if (str3 != null) {
                                                str = str3;
                                            }
                                            interfaceC721902l4LIZJ.e(str2, str, c721002kv.LIZJ);
                                        }
                                    } else {
                                        InterfaceC721902l4 interfaceC721902l4LIZJ2 = C721202kx.LIZJ();
                                        if (interfaceC721902l4LIZJ2 != null) {
                                            String str4 = c721002kv.LIZIZ;
                                            String str5 = c721002kv.LIZ;
                                            if (str5 != null) {
                                                str = str5;
                                            }
                                            interfaceC721902l4LIZJ2.w(str4, str, c721002kv.LIZJ);
                                        }
                                    }
                                } else {
                                    InterfaceC721902l4 interfaceC721902l4LIZJ3 = C721202kx.LIZJ();
                                    if (interfaceC721902l4LIZJ3 != null) {
                                        String str6 = c721002kv.LIZIZ;
                                        String str7 = c721002kv.LIZ;
                                        if (str7 != null) {
                                            str = str7;
                                        }
                                        interfaceC721902l4LIZJ3.i(str6, str);
                                    }
                                }
                            } else {
                                InterfaceC721902l4 interfaceC721902l4LIZJ4 = C721202kx.LIZJ();
                                if (interfaceC721902l4LIZJ4 != null) {
                                    String str8 = c721002kv.LIZIZ;
                                    String str9 = c721002kv.LIZ;
                                    if (str9 != null) {
                                        str = str9;
                                    }
                                    interfaceC721902l4LIZJ4.d(str8, str);
                                }
                            }
                        } else {
                            InterfaceC721902l4 interfaceC721902l4LIZJ5 = C721202kx.LIZJ();
                            if (interfaceC721902l4LIZJ5 != null) {
                                String str10 = c721002kv.LIZIZ;
                                String str11 = c721002kv.LIZ;
                                if (str11 != null) {
                                    str = str11;
                                }
                                interfaceC721902l4LIZJ5.v(str10, str);
                            }
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }
}
