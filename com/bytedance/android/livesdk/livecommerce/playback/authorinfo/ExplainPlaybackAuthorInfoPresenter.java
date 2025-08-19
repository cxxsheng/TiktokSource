package com.bytedance.android.livesdk.livecommerce.playback.authorinfo;

import X.C0OF1;
import X.C2308241FGp;
import X.C620210OEe;
import X.C620230OEg;
import X.C620530OFk;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.playback.LogExtraData;
import com.bytedance.android.livesdk.livecommerce.playback.main.ExplainPlaybackViewModel;
import com.bytedance.android.livesdk.livecommerce.playback.utils.ExplainPlaybackUtils;
import com.bytedance.android.livesdk.livecommerce.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.shopping.api.playback.IAuthorInfoView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS487S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes7.dex */
public final class ExplainPlaybackAuthorInfoPresenter extends QFragmentPresenter {
    public final Lazy a;
    public IAuthorInfoView b;

    public final ExplainPlaybackViewModel LLJJL() {
        return (ExplainPlaybackViewModel) this.a.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        C620210OEe.LIZIZ("ExplainPlaybackAuthorInfoPresenter", "onUnBind");
        IAuthorInfoView iAuthorInfoView = this.b;
        if (iAuthorInfoView != null) {
            iAuthorInfoView.unBindView();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ExplainPlaybackAuthorInfoPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 135));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        LogExtraData logExtraData;
        C620210OEe.LIZIZ("ExplainPlaybackAuthorInfoPresenter", "onBind");
        C620530OFk c620530OFk = LLJJL().h;
        String enterScene = null;
        if (c620530OFk != null && (logExtraData = c620530OFk.LIZLLL) != null) {
            enterScene = logExtraData.getEnterScene();
        }
        if (ExplainPlaybackUtils.LIZLLL() && !ExplainPlaybackUtils.LJ(enterScene)) {
            C620210OEe.LIZIZ("ExplainPlaybackAuthorInfoPresenter", "IsExpireZero or equals search");
            return;
        }
        FrameLayout frameLayout = (FrameLayout) getQuery().find(R.id.ei2).view();
        if (!ExplainPlaybackUtils.LJ(enterScene)) {
            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.width = -1;
                marginLayoutParams.topMargin = (int) UtilityKotlinExtentionsKt.LIZIZ(8);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, marginLayoutParams);
            }
        }
        C2308241FGp.LIZ(LLJJL(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter.onBind.1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C0OF1) obj).LJIIIZ;
            }
        }, new ALambdaS487S0200000_14(this, frameLayout, 19));
        if (!ExplainPlaybackUtils.LJ(enterScene)) {
            C2308241FGp.LIZ(LLJJL(), C620230OEg.LIZ(getQContext()), new PropertyReference1Impl() { // from class: com.bytedance.android.livesdk.livecommerce.playback.authorinfo.ExplainPlaybackAuthorInfoPresenter.onBind.3
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj) {
                    return ((C0OF1) obj).LJIIJ;
                }
            }, new ALambdaS487S0200000_14(this, frameLayout, 20));
        }
    }
}
