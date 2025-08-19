package com.ss.android.ugc.aweme.detail.jingxuan;

import X.C781140Udp;
import X.C787602vf;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.detail.extensions.DetailFeedContext;
import com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory;
import com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class JXPadCleanContainerComponentFactory implements IDetailComponentFactory {
    public static JXPadCleanContainerComponentFactory LIZLLL() {
        return new JXPadCleanContainerComponentFactory();
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final List<String> LIZIZ() {
        return CollectionsKt__CollectionsJVMKt.listOf("all");
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final String getId() {
        return C787602vf.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final boolean LIZ(FeedParam feedParam) {
        Intrinsics.checkNotNullParameter(feedParam, "feedParam");
        C781140Udp c781140Udp = JXPadCleanModeExp.LIZ;
        return JXPadCleanModeExp.LIZ(feedParam.getEventType());
    }

    @Override // com.ss.android.ugc.aweme.detail.extensions.component.IDetailComponentFactory
    public final IDetailFeedComponent LIZJ(DetailFeedContext detailFeedContext) {
        Intrinsics.checkNotNullParameter(detailFeedContext, "detailFeedContext");
        return new AbsDetailFeedComponent<FeedParam>(detailFeedContext) { // from class: X.0mPA
            public final Lazy b;

            @Override // com.ss.android.ugc.aweme.detail.extensions.component.AbsDetailFeedComponent, com.ss.android.ugc.aweme.detail.extensions.component.IDetailFeedComponent
            public final void eK() {
                ViewGroup viewGroup;
                View view = (View) this.b.getValue();
                if (view != null) {
                    ViewParent parent = view.getParent();
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        C1679750thi c1679750thi = new C1679750thi(getDetailFeedContext().getActivity(), context);
                        c1679750thi.setId(R.id.fy3);
                        SceneContextHookUtil.setViewInvokePoint(c1679750thi, "com.ss.android.ugc.aweme.detail.jingxuan.JXPadCleanContainerComponent.checkCleanContainerInit()");
                        viewGroup.addView(c1679750thi, viewGroup.indexOfChild(view));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                        c1679750thi.addView(view);
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(detailFeedContext);
                Intrinsics.checkNotNullParameter(detailFeedContext, "detailContext");
                this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 236));
            }
        };
    }
}
