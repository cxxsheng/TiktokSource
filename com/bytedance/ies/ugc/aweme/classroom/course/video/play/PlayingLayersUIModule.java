package com.bytedance.ies.ugc.aweme.classroom.course.video.play;

import X.C843660WwT;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.course.audio.AudioLessonPlayingUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.buffering.VideoBufferingModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.copyright.CopyRightRaceModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.copyright.CopyRightWaterMarkModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.GestureModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.gesture.guide.FullScreenPlayerUserGuideModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.playctrl.PlayCtrlUIModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.FullScreenResolutionPanelModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.right.note.HalfScreenNoteGuideModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.speed.FullScreenSpeedPanelModule;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipsViewModule;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PlayingLayersUIModule extends QUIModule {
    public static final /* synthetic */ int b = 0;
    public final int a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String groupId() {
        return "0";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "PlayingLayersUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PlayCtrlUIModule());
        if (this.a == 4) {
            arrayList.add(new AudioLessonPlayingUIModule());
        }
        if (this.a != 4) {
            arrayList.add(new CopyRightRaceModule());
            arrayList.add(new CopyRightWaterMarkModule());
            arrayList.add(new VideoBufferingModule());
            arrayList.add(new FullScreenPlayerUserGuideModule());
        }
        arrayList.add(new GestureModule());
        arrayList.add(new TipsViewModule());
        if (this.a != 4) {
            arrayList.add(new FullScreenSpeedPanelModule());
            arrayList.add(new FullScreenResolutionPanelModule());
            arrayList.add(new HalfScreenNoteGuideModule());
        }
        return arrayList;
    }

    public PlayingLayersUIModule(int i) {
        super(-1, new ViewGroup.LayoutParams(-1, -1));
        this.a = i;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (qModel instanceof C843660WwT) {
            C843660WwT c843660WwT = (C843660WwT) qModel;
            if (!c843660WwT.LJ() && !c843660WwT.LJFF()) {
                if (c843660WwT.LIZLLL() && Intrinsics.areEqual(c843660WwT.d, Boolean.TRUE)) {
                    return 4;
                }
            } else {
                return 8;
            }
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QUIAction handleConflict(ArrayList<QUIModule> conflictModule, QModel qModel) {
        Intrinsics.checkNotNullParameter(conflictModule, "conflictModule");
        return QUIAction.REPLACE;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(context, "context");
        if (viewGroup == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.ht_)) == null) {
            return new View(context);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
