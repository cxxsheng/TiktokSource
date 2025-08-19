package com.ss.android.ugc.aweme.feed.danmaku.view;

import X.C0B6H;
import X.C0X92;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwnerKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.danmaku.utils.DanmakuInputUtils;
import com.ss.android.ugc.aweme.feed.danmaku.widget.DanmakuAuthorCheckView;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public final class DanmakuLandscapeFragment extends DanmakuInputFragmentNew {
    public static final C0X92 Companion = new Object() { // from class: X.0X92
    };

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feed/danmaku/view/DanmakuLandscapeFragment";
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "DanmakuLandscapeFragment";
    }

    private final void initMargin(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.setMarginStart(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(getContext(), 20.0f)));
            marginLayoutParams.setMarginEnd(MathKt__MathJVMKt.roundToInt(UIUtils.dip2Px(getContext(), 12.0f)));
        }
        if (view != null) {
            view.requestLayout();
        }
    }

    private final void initAuthorInput(View view) throws Resources.NotFoundException {
        String string;
        DanmakuAuthorCheckView danmakuAuthorCheckView = (DanmakuAuthorCheckView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.danmaku_author_check_landscape);
        if (danmakuAuthorCheckView != null) {
            if (canShowAuthorSend()) {
                danmakuAuthorCheckView.setVisibility(0);
                try {
                    string = danmakuAuthorCheckView.getContext().getResources().getString(R.string.__res_0x7f112fb5);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.dan.v.dan31", "inaut2inp", "java/lang/Exception", ProfileManager.VERSION);
                    string = "";
                }
                Intrinsics.checkNotNull(string);
                danmakuAuthorCheckView.setText(string);
                danmakuAuthorCheckView.setOnCheckedChangeListener(new C0B6H() { // from class: X.0X9D
                    @Override // X.C0B6H
                    public final void LIZ(boolean z) {
                        this.LIZ.showAuthorTag(z);
                        ((Keva) DanmakuInputUtils.LIZ.getValue()).storeBoolean("enabled", z);
                    }
                });
                LifecycleOwnerKt.getLifecycleScope(this).launchWhenResumed(new DanmakuLandscapeFragment$initAuthorInput$1$2(danmakuAuthorCheckView, null));
                return;
            }
            danmakuAuthorCheckView.setVisibility(8);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew
    public void updateSendButton(boolean z) {
        TextView textView;
        Query queryFind;
        View viewViewNullable;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Query queryFind2;
        View viewViewNullable2;
        Query queryFind3;
        super.updateSendButton(z);
        Query query = getQuery();
        ViewGroup.LayoutParams layoutParams = null;
        if (query != null && (queryFind3 = query.find(R.id.fno)) != null) {
            queryFind3.visible();
            textView = (TextView) queryFind3.viewNullable();
            if (textView != null) {
                textView.setEnabled(true);
            }
        } else {
            textView = null;
        }
        Query query2 = getQuery();
        if (query2 != null && (queryFind2 = query2.find(R.id.fm7)) != null && (viewViewNullable2 = queryFind2.viewNullable()) != null) {
            layoutParams = viewViewNullable2.getLayoutParams();
        }
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.rightMargin = getEditMarginHasSend();
        }
        Query query3 = getQuery();
        if (query3 != null && (queryFind = query3.find(R.id.fm7)) != null && (viewViewNullable = queryFind.viewNullable()) != null) {
            viewViewNullable.requestLayout();
        }
        if (z) {
            if (textView != null) {
                textView.setAlpha(1.0f);
            }
        } else {
            if (textView == null) {
                return;
            }
            textView.setAlpha(0.34f);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.danmaku.view.DanmakuInputFragmentNew, com.ss.android.ugc.aweme.common.ui.BaseDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewViewNullable;
        View viewViewNullable2;
        Query queryFind;
        Query queryFind2;
        Query queryFind3;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initAuthorInput(view);
        if (!Intrinsics.areEqual(view, getHasBondedView())) {
            Query query = getQuery();
            View viewViewNullable3 = null;
            if (query != null && (queryFind3 = query.find(R.id.fm8)) != null) {
                viewViewNullable = queryFind3.viewNullable();
            } else {
                viewViewNullable = null;
            }
            initMargin(viewViewNullable);
            Query query2 = getQuery();
            if (query2 != null && (queryFind2 = query2.find(R.id.fm5)) != null) {
                viewViewNullable2 = queryFind2.viewNullable();
            } else {
                viewViewNullable2 = null;
            }
            initMargin(viewViewNullable2);
            Query query3 = getQuery();
            if (query3 != null && (queryFind = query3.find(R.id.fm_)) != null) {
                viewViewNullable3 = queryFind.viewNullable();
            }
            initMargin(viewViewNullable3);
        }
    }
}
