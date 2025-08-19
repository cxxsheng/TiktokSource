package com.ss.android.ugc.aweme.im.sdk.notification.trigger;

import X.AbstractC1138030fby;
import X.C11EK;
import X.InterfaceC19822612aL;
import X.InterfaceC856540Xc9;
import android.text.TextUtils;
import com.bytedance.ies.popviewmanager.PopViewBusiness;
import com.bytedance.ies.popviewmanager.PopViewDescription;
import com.bytedance.ies.popviewmanager.triggerbarrier.Block;
import com.ss.android.ugc.aweme.im.sdk.notification.reform.NotificationManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

@PopViewBusiness(business = "xr_inner_push")
@PopViewDescription(description = "音视频站内横幅-高优")
/* loaded from: classes44.dex */
public final class XrHighPopViewRegistry implements InterfaceC19822612aL {
    public final Block LIZ = Block.INSTANCE;

    @Override // X.InterfaceC19822612aL
    public final String getId() {
        return "xr_inner_push_high";
    }

    @Override // X.InterfaceC19822612aL
    public final C11EK getBarrierCondition() {
        return this.LIZ;
    }

    @Override // X.InterfaceC19822612aL
    public final InterfaceC856540Xc9 getTask() {
        return new AbstractC1138030fby() { // from class: X.1Cpf
            public static final AtomicLong b = new AtomicLong(0);
            public final String a;

            {
                this.a = "";
                this.a = String.valueOf(b.incrementAndGet());
            }

            @Override // X.AbstractC1138030fby, X.AbstractC19821912aE
            public final void dismiss() {
                InterfaceC2246651Cpo interfaceC2246651Cpo;
                String id = this.a;
                Intrinsics.checkNotNullParameter(id, "id");
                WeakReference<InterfaceC2246651Cpo> weakReference = NotificationManager.LIZ;
                if (weakReference != null && (interfaceC2246651Cpo = weakReference.get()) != null && TextUtils.equals(id, interfaceC2246651Cpo.LIZJ())) {
                    interfaceC2246651Cpo.LIZ(null, true);
                }
            }

            @Override // X.InterfaceC19820312Zy
            public final void showPopView(C112J context, final C856600XcF wrapper) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(wrapper, "wrapper");
                IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "XrHighPopViewTask showPopView", null);
                C2246621Cpl.LIZ(true, this.a, new InterfaceC2246661Cpp() { // from class: X.15On
                    @Override // X.InterfaceC2246661Cpp
                    public final void LIZ() {
                        wrapper.LIZJ();
                    }

                    @Override // X.InterfaceC2246661Cpp
                    public final void onWindowDismiss() {
                        wrapper.LIZIZ();
                    }

                    @Override // X.InterfaceC2246661Cpp
                    public final void onWindowShow() {
                        wrapper.LJ();
                    }
                });
            }
        };
    }
}
