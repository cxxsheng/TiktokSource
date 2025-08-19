package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.bottombar.scope;

import X.C1287404u5;
import X.C1401260mSX;
import X.C1402430mUQ;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.closefriends.scope.MomentPublishScopeView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationDynamicLabel;
import com.ss.android.ugc.aweme.feed.model.RelationLabelExtra;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.AFLambdaS487S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentBottomBarPublishScopePresenter extends MomentSyncPresenter {
    public MomentPublishScopeView n;

    public MomentBottomBarPublishScopePresenter() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (MomentPublishScopeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.b49);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        MomentPublishScopeView momentPublishScopeView;
        String strLJFF;
        Aweme aweme;
        String momentVisible;
        RelationDynamicLabel relationLabel;
        RelationLabelExtra extra;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
        Fragment fragment = this.g;
        if (fragment != null && (momentPublishScopeView = this.n) != null) {
            C1402430mUQ c1402430mUQ = this.a.LJFF;
            C1287404u5 c1287404u5 = new C1287404u5(c1402430mUQ, fragment, AFLambdaS487S0000000_29.get$arr$(2));
            Context context = momentPublishScopeView.getContext();
            if (context != null) {
                DmtTextView dmtTextView = momentPublishScopeView.b;
                if (dmtTextView != null) {
                    dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060097));
                }
                ImageView imageView = momentPublishScopeView.c;
                if (imageView != null) {
                    imageView.setImageTintList(ContextCompat.getColorStateList(context, R.color.__res_0x7f060097));
                }
            }
            if (c1402430mUQ != null) {
                strLJFF = c1402430mUQ.LJFF();
            } else {
                strLJFF = null;
            }
            C1401260mSX c1401260mSX = C1401260mSX.LIZ;
            if (c1402430mUQ != null) {
                aweme = c1402430mUQ.LIZ;
            } else {
                aweme = null;
            }
            c1401260mSX.getClass();
            if (!C1401260mSX.LIZJ(aweme)) {
                View view = momentPublishScopeView.a;
                if (view != null) {
                    view.setVisibility(8);
                }
            } else {
                if (c1402430mUQ != null) {
                    Aweme aweme2 = c1402430mUQ.LIZ;
                    if (aweme2 == null || (relationLabel = aweme2.getRelationLabel()) == null || (extra = relationLabel.getExtra()) == null || (momentVisible = extra.getMomentVisible()) == null) {
                        momentVisible = "";
                    }
                } else {
                    momentVisible = null;
                }
                View view2 = momentPublishScopeView.a;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                DmtTextView dmtTextView2 = momentPublishScopeView.b;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(strLJFF);
                }
                if (!Intrinsics.areEqual(momentVisible, "part_see") && !Intrinsics.areEqual(momentVisible, "close_friend")) {
                    View view3 = momentPublishScopeView.a;
                    if (view3 != null) {
                        view3.setBackground(null);
                    }
                    ImageView imageView2 = momentPublishScopeView.c;
                    if (imageView2 != null) {
                        imageView2.setVisibility(8);
                    }
                } else {
                    View view4 = momentPublishScopeView.a;
                    if (view4 != null) {
                        view4.setBackground(momentPublishScopeView.getContext().getDrawable(R.drawable.__res_0x7f081d68));
                    }
                    ImageView imageView3 = momentPublishScopeView.c;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                }
            }
            View view5 = momentPublishScopeView.a;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view5, new ACListenerS40S0100000_2(c1287404u5, 4703));
            }
        }
    }
}
