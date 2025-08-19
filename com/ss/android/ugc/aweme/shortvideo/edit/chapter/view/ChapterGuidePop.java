package com.ss.android.ugc.aweme.shortvideo.edit.chapter.view;

import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.infopanel.DuxInfoPanelView;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.panel.header.BasicPanelDefaultHeader;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes23.dex */
public final class ChapterGuidePop {
    /* JADX WARN: Type inference failed for: r2v4, types: [T, androidx.fragment.app.DialogFragment, com.bytedance.dux.panel.DuxBasicPanel, java.lang.Object] */
    public static void LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (((Boolean) ToolsVideoChapterExp.LIZ.getValue()).booleanValue()) {
            Keva repo = Keva.getRepo("chapter_guide_pop");
            Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
            if (!repo.getBoolean("showed", false)) {
                BasicPanelDefaultHeader basicPanelDefaultHeader = new BasicPanelDefaultHeader(activity, null, null, false, false, 30, null);
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(activity, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
                ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(objectRef, 3909);
                duxInfoPanelSingleBtnActionView.setBtnText("去添加");
                duxInfoPanelSingleBtnActionView.setBtnOnClickListener(aCListenerS40S0100000_2);
                DuxInfoPanelView duxInfoPanelView = new DuxInfoPanelView(activity, 0);
                duxInfoPanelView.setBottomActionView(duxInfoPanelSingleBtnActionView, true);
                ImageView topBannerView = duxInfoPanelView.getTopBannerView();
                topBannerView.getLayoutParams().width = -1;
                ViewGroup.LayoutParams layoutParams = topBannerView.getLayoutParams();
                Context context = topBannerView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                layoutParams.height = DuxUnitExtensionKt.LIZJ(context) / 2;
                ChapterService.Companion.get().loadChapterGuidePic(AFLambdaS298S0000000_2.get$arr$(176), new ALambdaS886S0100000_2(topBannerView, 350));
                duxInfoPanelView.setTitle("添加章节，作品结构更清晰");
                duxInfoPanelView.setDesc("看点一目了然，让观众看视频更方便");
                DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
                builder.content(duxInfoPanelView);
                builder.allowHeaderFloating(true);
                builder.header(basicPanelDefaultHeader);
                builder.LJIIIZ = true;
                ?? Build = builder.build();
                objectRef.element = Build;
                basicPanelDefaultHeader.setOnCloseClickListener(new ACListenerS40S0100000_2((Object) Build, 3908));
                Build.show(activity.getSupportFragmentManager(), "");
                Keva repo2 = Keva.getRepo("chapter_guide_pop");
                Intrinsics.checkNotNullExpressionValue(repo2, "getRepo(...)");
                repo2.storeBoolean("showed", true);
            }
        }
    }
}
