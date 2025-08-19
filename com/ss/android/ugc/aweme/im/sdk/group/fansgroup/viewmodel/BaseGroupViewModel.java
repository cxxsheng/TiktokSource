package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.viewmodel;

import X.C0FEA;
import X.C1835810xlQ;
import X.C1836580xmf;
import X.InterfaceC1836620xmj;
import X.InterfaceC1836820xn3;
import android.text.TextUtils;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import com.ss.android.ugc.aweme.im.service.model.CheckMsgInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BaseGroupViewModel extends ViewModel implements InterfaceC1836820xn3 {
    public InterfaceC1836620xmj a;
    public long f;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f10721m;
    public String n;
    public String o;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(594));
    public int c = -1;
    public String d = "";
    public String e = "";
    public String g = "";
    public String h = "";
    public String i = "";

    public void Yk1(String userSecId) {
        Intrinsics.checkNotNullParameter(userSecId, "userSecId");
    }

    @Override // X.InterfaceC1836820xn3
    public void af0() {
    }

    public abstract void al1(String str, OtherPublicGroup otherPublicGroup, int i);

    public final void Zk1(C1835810xlQ c1835810xlQ, CheckMsgInfo checkMsgInfo, OtherPublicGroup fansGroup, int i, boolean z) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(fansGroup, "fansGroup");
        if (c1835810xlQ == null) {
            return;
        }
        int iIntValue2 = -1;
        String str = "";
        CheckMsgInfo checkMsgInfo2 = checkMsgInfo;
        if (checkMsgInfo2 != null) {
            Integer statusCode = checkMsgInfo2.getStatusCode();
            if (statusCode != null) {
                iIntValue2 = statusCode.intValue();
            }
            c1835810xlQ.LJFF = iIntValue2;
            String str2 = this.i;
            Integer statusCode2 = checkMsgInfo2.getStatusCode();
            if (statusCode2 != null) {
                iIntValue = statusCode2.intValue();
            } else {
                iIntValue = 0;
            }
            al1(str2, fansGroup, iIntValue);
            if (fansGroup instanceof C1836580xmf) {
                InterfaceC1836620xmj interfaceC1836620xmj = this.a;
                if (interfaceC1836620xmj != null) {
                    Long lLJIIIIZZ = fansGroup.LJIIIIZZ();
                    String strValueOf = String.valueOf(fansGroup.LJIIIZ());
                    String strLJIIJ = fansGroup.LJIIJ();
                    if (strLJIIJ != null) {
                        str = strLJIIJ;
                    }
                    interfaceC1836620xmj.LJJI(checkMsgInfo2, lLJIIIIZZ, i, z, strValueOf, str, fansGroup, "others_group_list");
                }
            } else {
                InterfaceC1836620xmj interfaceC1836620xmj2 = this.a;
                if (interfaceC1836620xmj2 != null) {
                    Long lLJIIIIZZ2 = fansGroup.LJIIIIZZ();
                    String str3 = this.d;
                    if (str3 != null) {
                        str = str3;
                    }
                    checkMsgInfo2 = checkMsgInfo2;
                    interfaceC1836620xmj2.LJJI(checkMsgInfo2, lLJIIIIZZ2, i, z, str, this.e, fansGroup, "others_group_list");
                }
            }
            Integer statusCode3 = checkMsgInfo2.getStatusCode();
            if (statusCode3 != null && statusCode3.intValue() == 7700) {
                Yk1(this.e);
            }
        } else {
            int i2 = c1835810xlQ.LIZIZ;
            if (i2 == 3) {
                c1835810xlQ.LJFF = i2;
                al1(this.i, fansGroup, 3);
                IMLog.LIZJ("already in");
                InterfaceC1836620xmj interfaceC1836620xmj3 = this.a;
                if (interfaceC1836620xmj3 != null) {
                    fansGroup.getClass();
                    interfaceC1836620xmj3.LJJJJJL(C0FEA.LIZ(R.string.__res_0x7f113dec), "others_group_list", i);
                }
            } else if (i2 == 7803) {
                if (!(fansGroup instanceof C1836580xmf) && !TextUtils.isEmpty(this.e)) {
                    Yk1(this.e);
                }
                IMLog.LIZJ("group is dissolved");
                c1835810xlQ.LJFF = c1835810xlQ.LIZIZ;
                InterfaceC1836620xmj interfaceC1836620xmj4 = this.a;
                if (interfaceC1836620xmj4 != null) {
                    String str4 = c1835810xlQ.LIZJ;
                    if (str4 != null) {
                        str = str4;
                    }
                    interfaceC1836620xmj4.LJJJJIZL(str);
                }
            } else if (i2 != 0) {
                c1835810xlQ.LJFF = i2;
                al1(this.i, fansGroup, i2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("res error status: ");
                sb.append(c1835810xlQ.LIZIZ);
                sb.append(" msg ");
                sb.append(c1835810xlQ.LIZJ);
                sb.append(' ');
                IMLog.LIZJ(StringBuilderCache.release(sb));
                InterfaceC1836620xmj interfaceC1836620xmj5 = this.a;
                if (interfaceC1836620xmj5 != null) {
                    String str5 = c1835810xlQ.LIZJ;
                    if (str5 != null) {
                        str = str5;
                    }
                    interfaceC1836620xmj5.LJJJJIZL(str);
                }
            } else {
                c1835810xlQ.LJFF = -1;
                al1(this.i, fansGroup, -1);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("res error ");
                sb2.append(c1835810xlQ);
                sb2.append(' ');
                IMLog.LIZJ(StringBuilderCache.release(sb2));
                InterfaceC1836620xmj interfaceC1836620xmj6 = this.a;
                if (interfaceC1836620xmj6 != null) {
                    interfaceC1836620xmj6.LJJJJIZL(C0FEA.LIZ(R.string.__res_0x7f113dfe));
                }
            }
        }
        ((LiveData) this.b.getValue()).setValue(Boolean.TRUE);
    }
}
