package com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit;

import X.AbstractC430600Gnn;
import X.C1041703vY;
import X.C2317371Fga;
import X.C430550Gni;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS1S0400000_2;
import Y.ACListenerS2S0401000_9;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CoCreatorEditItemViewHolder extends AbstractC430600Gnn {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f12372m = 0;
    public final View b;
    public final List<CoCreatorRoleStruct> c;
    public final CoCreateMobParam d;
    public final boolean e;
    public final boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final Lazy l;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC430600Gnn
    public final void i2(CoCreatorModel coCreatorModel) {
        UrlModel urlModel;
        if (coCreatorModel == null) {
            return;
        }
        String string = null;
        try {
            urlModel = (UrlModel) C2317371Fga.LIZIZ.fromJson(coCreatorModel.getUserAvatarJson(), UrlModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.coc.cre20.coc7", "obi", "java/lang/Exception", ProfileManager.VERSION);
            urlModel = null;
        }
        FrescoHelper.LJIIJJI(urlModel, (RemoteImageView) this.g.getValue());
        ((TextView) this.h.getValue()).setText(coCreatorModel.getNickName());
        if (coCreatorModel.getRoleId() != 0 && !Intrinsics.areEqual(coCreatorModel.getUserId(), C2317371Fga.LJIJI.getCurrentUserID())) {
            int i = 0;
            if (this.e) {
                View[] viewArr = {this.j.getValue(), this.k.getValue()};
                do {
                    C1041703vY c1041703vY = viewArr[i];
                    ViewExtensionsKt.LJIIIIZZ(c1041703vY);
                    c1041703vY.setAlpha(0.34f);
                    i++;
                } while (i < 2);
                DuxButton duxButton = (DuxButton) this.j.getValue();
                Intrinsics.checkNotNullExpressionValue(duxButton, "<get-switchRoleButton>(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton, new ACListenerS16S0200000_2(duxButton, this, 1044));
                View view = (View) this.k.getValue();
                Intrinsics.checkNotNullExpressionValue(view, "<get-deleteButton>(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 1045));
                ((TextView) this.i.getValue()).setText(coCreatorModel.getRoleName());
                return;
            }
            View[] viewArr2 = {this.j.getValue(), this.k.getValue()};
            int i2 = 0;
            do {
                C1041703vY c1041703vY2 = viewArr2[i2];
                ViewExtensionsKt.LJIIIIZZ(c1041703vY2);
                c1041703vY2.setAlpha(1.0f);
                i2++;
            } while (i2 < 2);
            FragmentActivity fragmentActivityH2 = h2();
            if (fragmentActivityH2 == null) {
                return;
            }
            C430550Gni c430550Gni = (C430550Gni) ViewModelProviders.of(fragmentActivityH2).get(C430550Gni.class);
            int size = this.c.size();
            int i3 = 0;
            while (true) {
                if (i3 < size) {
                    if (this.c.get(i3).LIZIZ() == coCreatorModel.getRoleId()) {
                        break;
                    } else {
                        i3++;
                    }
                } else {
                    i3 = 0;
                    break;
                }
            }
            TextView textView = (TextView) this.i.getValue();
            String strLIZLLL = this.c.get(i3).LIZLLL();
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            textView.setText(strLIZLLL);
            DuxButton duxButton2 = (DuxButton) this.j.getValue();
            Intrinsics.checkNotNullExpressionValue(duxButton2, "<get-switchRoleButton>(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton2, new ACListenerS2S0401000_9(duxButton2, this, coCreatorModel, i3, c430550Gni, 0));
            View view2 = (View) this.k.getValue();
            Intrinsics.checkNotNullExpressionValue(view2, "<get-deleteButton>(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS1S0400000_2(view2, c430550Gni, coCreatorModel, this, 31));
            return;
        }
        View view3 = (View) this.j.getValue();
        Intrinsics.checkNotNullExpressionValue(view3, "<get-switchRoleButton>(...)");
        ViewExtensionsKt.LJII(view3);
        View view4 = (View) this.k.getValue();
        Intrinsics.checkNotNullExpressionValue(view4, "<get-deleteButton>(...)");
        ViewExtensionsKt.LJII(view4);
        TextView textView2 = (TextView) this.i.getValue();
        FragmentActivity fragmentActivityH22 = h2();
        if (fragmentActivityH22 != null) {
            string = fragmentActivityH22.getString(R.string.__res_0x7f1171d1);
        }
        textView2.setText(string);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoCreatorEditItemViewHolder(View view, List<CoCreatorRoleStruct> roles, CoCreateMobParam coCreateMobParam, boolean z, boolean z2) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(roles, "roles");
        this.b = view;
        this.c = roles;
        this.d = coCreateMobParam;
        this.e = z;
        this.f = z2;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 207));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 209));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 211));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 212));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 208));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 210));
    }
}
