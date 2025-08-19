package defpackage;

import X.C1082380eAD;
import X.C1082390eAE;
import X.C1082400eAF;
import X.C1082440eAJ;
import X.C1840530xt2;
import X.C1846690y2y;
import X.C868903Ky;
import X.InterfaceC1034380cun;
import X.InterfaceC1082490eAO;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.arch.Widget;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import java.util.List;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class g3 extends Widget {
    public final C1840530xt2 b;
    public ViewGroup c;
    public InterfaceC1082490eAO d;

    @Override // com.ss.android.ugc.aweme.im.sdk.arch.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public g3(MutableLiveData mutableLiveData, C1840530xt2 payload) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.b = payload;
        Context context = payload.LIZ;
        if (context != null) {
            this.c = new FrameLayout(context);
            C1082440eAJ c1082440eAJ = new C1082440eAJ();
            c1082440eAJ.LIZ = this.c;
            LifecycleOwner lifecycleOwner = payload.LIZIZ;
            if (lifecycleOwner instanceof Fragment) {
                fragment = (Fragment) lifecycleOwner;
            } else {
                fragment = null;
            }
            c1082440eAJ.LIZIZ = fragment;
            c1082440eAJ.LIZLLL = payload.LIZJ;
            c1082440eAJ.LJIILL = false;
            C1082400eAF c1082400eAF = new C1082400eAF();
            c1082400eAF.LJFF = context.getString(R.string.__res_0x7f114742);
            c1082400eAF.LIZLLL = 13.0f;
            c1082400eAF.LJI = Integer.valueOf(R.color.__res_0x7f060198);
            c1082400eAF.LJ = new C1082380eAD(16, 8, 14, 8);
            C1082390eAE params = c1082400eAF.LIZ();
            Intrinsics.checkNotNullParameter(params, "params");
            c1082440eAJ.LJII = params;
            c1082440eAJ.LJJ = false;
            c1082440eAJ.LJI = true;
            c1082440eAJ.LJIILJJIL = new C1082380eAD(10, 8, 6, 0);
            c1082440eAJ.LJIJJ.put("show_type", "parallel_recent_share");
            c1082440eAJ.LJIJJLI.put("platform", "chat_list");
            c1082440eAJ.LJIJJLI.put("show_type", "parallel_recent_share");
            c1082440eAJ.LJIIIIZZ = new InterfaceC1034380cun() { // from class: X.0eAN
                @Override // X.InterfaceC1034380cun
                public final void LIZLLL(boolean z) {
                }

                @Override // X.InterfaceC1034380cun
                public final void LJFF(IMContact iMContact, String str) {
                }

                @Override // X.InterfaceC1034380cun
                public final void onCancelClick() {
                }

                @Override // X.InterfaceC1034380cun
                public final void onScrollStateChanged(int i) {
                }

                @Override // X.InterfaceC1034380cun
                public final void LIZ(List<IMContact> list) {
                    InterfaceC1082500eAP interfaceC1082500eAP = this.LIZ.b.LJFF;
                    if (interfaceC1082500eAP != null) {
                        interfaceC1082500eAP.LIZ(list);
                    }
                }

                @Override // X.InterfaceC1034380cun
                public final void LIZJ(IMShareContactType itemType, IMContact iMContact) {
                    Intrinsics.checkNotNullParameter(itemType, "itemType");
                }

                @Override // X.InterfaceC1034380cun
                public final void LJ(IMShareContactType itemType, IMContact iMContact) {
                    Intrinsics.checkNotNullParameter(itemType, "itemType");
                }

                @Override // X.InterfaceC1034380cun
                public final void LIZIZ(IMContact iMContact, boolean z) {
                    InterfaceC1082500eAP interfaceC1082500eAP = this.LIZ.b.LJFF;
                    if (interfaceC1082500eAP != null) {
                        interfaceC1082500eAP.onContactSelect(iMContact, z);
                    }
                }
            };
            this.d = C1846690y2y.LIZIZ.LJFF(c1082440eAJ.LIZ());
        }
        LifecycleOwner lifecycleOwner2 = payload.LIZIZ;
        if (lifecycleOwner2 != null && mutableLiveData != null) {
            mutableLiveData.observe(lifecycleOwner2, new C868903Ky(new ALambdaS908S0100000_24(this, 0)));
        }
    }
}
