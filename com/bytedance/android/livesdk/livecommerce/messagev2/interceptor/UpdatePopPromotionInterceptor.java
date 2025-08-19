package com.bytedance.android.livesdk.livecommerce.messagev2.interceptor;

import X.C0OTH;
import X.C0OV4;
import X.C0OVM;
import X.C0OYK;
import X.C2335311GMs;
import X.C980220bVR;
import com.bytedance.android.ec.common.api.jump.EcomEntranceForm;
import com.bytedance.android.ec.common.api.jump.model.BaseParams;
import com.bytedance.android.ec.core.opt.asynctask.AsyncTaskKt;
import com.bytedance.android.livesdk.livecommerce.model.LivePopMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes7.dex */
public final class UpdatePopPromotionInterceptor extends C0OYK {
    public final Map<String, String> LJ;
    public final Map<String, String> LJFF;
    public final Map<String, Boolean> LJI;
    public final Lazy LJII;
    public final C980220bVR LJIIIIZZ;

    @Override // X.C0OYK
    public final boolean LJ() {
        return true;
    }

    @Override // X.C0OYK
    public final void LJFF(String str, boolean z) {
    }

    public UpdatePopPromotionInterceptor() {
        super(true);
        this.LJ = new LinkedHashMap();
        this.LJFF = new LinkedHashMap();
        this.LJI = new LinkedHashMap();
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(162));
        this.LJIIIIZZ = new C980220bVR();
    }

    @Override // X.C0OYK
    public final boolean LIZLLL(final C0OTH message) {
        String str;
        String str2;
        boolean zBooleanValue;
        long jLIZ;
        C0OVM c0ovm;
        C0OVM c0ovm2;
        C0OVM c0ovm3;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(message instanceof LivePopMessage)) {
            return false;
        }
        C0OV4 c0ov4 = (C0OV4) LIZJ(C0OV4.class, message);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("explain_msg_opt_");
        C2335311GMs c2335311GMs = message.a;
        if (c2335311GMs != null) {
            str = c2335311GMs.LJ;
        } else {
            str = null;
        }
        sb.append(str);
        String scene = StringBuilderCache.release(sb);
        C2335311GMs c2335311GMs2 = message.a;
        if (c2335311GMs2 == null || (str2 = c2335311GMs2.LJ) == null) {
            str2 = "";
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        LivePopMessage livePopMessage = (LivePopMessage) message;
        int i = livePopMessage.b;
        if (i == 0) {
            if (livePopMessage.c == 0 && livePopMessage.d > 0) {
                C0OVM c0ovm4 = (C0OVM) this.LJII.getValue();
                if ((c0ovm4 != null && c0ovm4.LIZIZ() == 2) || ((c0ovm3 = (C0OVM) this.LJII.getValue()) != null && c0ovm3.LIZIZ() == 1)) {
                    this.LJIIIIZZ.LJ(scene);
                    this.LJI.put(str2, Boolean.valueOf(Intrinsics.areEqual(((LinkedHashMap) this.LJ).get(str2), String.valueOf(livePopMessage.d))));
                    if (!Intrinsics.areEqual(((LinkedHashMap) this.LJFF).get(str2), String.valueOf(livePopMessage.d))) {
                        if (c0ov4 != null) {
                            c0ov4.LJ(String.valueOf(livePopMessage.d), null, null);
                        }
                        this.LJFF.put(str2, String.valueOf(livePopMessage.d));
                        this.LJ.put(str2, String.valueOf(livePopMessage.d));
                    } else {
                        booleanRef.element = true;
                    }
                } else {
                    if (c0ov4 != null) {
                        c0ov4.LJ(String.valueOf(livePopMessage.d), null, null);
                    }
                    this.LJFF.put(str2, String.valueOf(livePopMessage.d));
                    this.LJ.put(str2, String.valueOf(livePopMessage.d));
                }
                AsyncTaskKt.asyncEventWithoutLibra("pop_msg_recevie", new Runnable() { // from class: X.0OVF
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String str3;
                        C622230OLy c622230OLy = new C622230OLy("livesdk_pop_msg_receive", BaseParams.INSTANCE);
                        c622230OLy.LIZJ("ecom_entrance_form", EcomEntranceForm.LiveListCard.INSTANCE.getValue());
                        c622230OLy.LIZJ("promotion_id", String.valueOf(((LivePopMessage) message).d));
                        if (booleanRef.element) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        c622230OLy.LIZJ("ignore", str3);
                        c622230OLy.LJII(null);
                    }
                });
            }
        } else if (i == 1 && livePopMessage.c == 0) {
            Boolean bool = (Boolean) ((LinkedHashMap) this.LJI).get(str2);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            C0OVM c0ovm5 = (C0OVM) this.LJII.getValue();
            if (c0ovm5 != null) {
                jLIZ = c0ovm5.LIZ();
            } else {
                jLIZ = 0;
            }
            long j = jLIZ * 1000;
            if (j > 0 && (((c0ovm = (C0OVM) this.LJII.getValue()) != null && c0ovm.LIZIZ() == 2) || ((c0ovm2 = (C0OVM) this.LJII.getValue()) != null && c0ovm2.LIZIZ() == 1 && zBooleanValue))) {
                C980220bVR c980220bVR = this.LJIIIIZZ;
                ALambdaS143S1200000_14 aLambdaS143S1200000_14 = new ALambdaS143S1200000_14(c0ov4, this, str2, 7);
                c980220bVR.getClass();
                Intrinsics.checkNotNullParameter(scene, "scene");
                c980220bVR.LIZLLL(scene, C980220bVR.LIZIZ(j, j), true, aLambdaS143S1200000_14);
                return false;
            }
            if (c0ov4 != null) {
                c0ov4.LJ(null, null, null);
            }
            this.LJFF.put(str2, null);
            return false;
        }
        return false;
    }
}
