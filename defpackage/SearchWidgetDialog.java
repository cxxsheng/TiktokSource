package defpackage;

import X.C15J2;
import X.C15J6;
import X.C15J7;
import X.C15JA;
import X.C898930Z8e;
import android.os.SystemClock;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.search.mob.WidgetGuideBoardClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.WidgetGuideBoardCloseMobEvent;
import com.ss.android.ugc.aweme.search.mob.WidgetGuideBoardShowTimeMobEvent;
import com.ss.android.ugc.aweme.search.widget.SearchWidgetPermissionDialogFragment;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class SearchWidgetDialog extends SearchWidgetPermissionDialogFragment {
    public C15JA innerConfig;
    public long showTime;

    @Override // com.ss.android.ugc.aweme.search.widget.SearchWidgetPermissionDialogFragment
    public C15J7 getUiConfig() {
        return new C15J7() { // from class: X.15J8
            public final String LIZ = "开启搜索组件到桌面";
            public final String LIZIZ = "点击“桌面快捷方式-始终允许” 授权开启\n搜索小组件到手机桌面";
            public final String LIZJ = "暂不开启";
            public final String LIZLLL = "去开启";

            @Override // X.C15J7
            public final String LIZ() {
                return this.LIZJ;
            }

            @Override // X.C15J7
            public final String LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.C15J7
            public final String LIZJ() {
                return this.LIZIZ;
            }

            @Override // X.C15J7
            public final String LIZLLL() {
                return this.LIZ;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.search.widget.SearchWidgetPermissionDialogFragment
    public void initViews(C15J6 views) {
        Intrinsics.checkNotNullParameter(views, "views");
        super.initViews(views);
        SmartImageView smartImageView = views.LIZIZ;
        String strLIZIZ = C898930Z8e.LIZ.LIZIZ();
        this.showTime = SystemClock.elapsedRealtime();
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load((Object) strLIZIZ);
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.CENTER_CROP);
        lightenImageRequestBuilderLoad.LIZJ();
        lightenImageRequestBuilderLoad.LIZLLL = getActivity();
        lightenImageRequestBuilderLoad.into(smartImageView);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // com.ss.android.ugc.aweme.search.widget.SearchWidgetPermissionDialogFragment
    public void onClose(SearchWidgetPermissionDialogFragment.CloseWay way) {
        Intrinsics.checkNotNullParameter(way, "way");
        WidgetGuideBoardCloseMobEvent widgetGuideBoardCloseMobEvent = new WidgetGuideBoardCloseMobEvent();
        widgetGuideBoardCloseMobEvent.LJJI("dsp_case_id", "7241117633079167032");
        widgetGuideBoardCloseMobEvent.LJJI("popup_type", "video_guide");
        widgetGuideBoardCloseMobEvent.post();
        if (this.showTime > 0) {
            this.showTime = SystemClock.elapsedRealtime() - this.showTime;
            WidgetGuideBoardShowTimeMobEvent widgetGuideBoardShowTimeMobEvent = new WidgetGuideBoardShowTimeMobEvent();
            widgetGuideBoardShowTimeMobEvent.LJJI("dsp_case_id", "7241117633079183416");
            widgetGuideBoardShowTimeMobEvent.LJJI("board_show_time", String.valueOf(this.showTime));
            widgetGuideBoardShowTimeMobEvent.LJJI("popup_type", "video_guide");
            widgetGuideBoardShowTimeMobEvent.post();
            this.showTime = 0L;
        }
        if (C15J2.LIZ[way.ordinal()] == 1) {
            WidgetGuideBoardClickMobEvent widgetGuideBoardClickMobEvent = new WidgetGuideBoardClickMobEvent();
            widgetGuideBoardClickMobEvent.LJJI("dsp_case_id", "7241401777113794599");
            widgetGuideBoardClickMobEvent.LJJI("popup_type", "video_guide");
            widgetGuideBoardClickMobEvent.LJJI("click_type", "0");
            widgetGuideBoardClickMobEvent.post();
        }
    }
}
