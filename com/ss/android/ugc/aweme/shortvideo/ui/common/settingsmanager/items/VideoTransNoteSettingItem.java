package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C0QWZ;
import X.C0T5Z;
import X.C0TA2;
import X.C0TA9;
import X.C0TB8;
import X.C0TDI;
import X.C0TEX;
import X.C0TEZ;
import X.C718210Rzc;
import X.C746990TBu;
import X.C747570TEa;
import X.C747580TEb;
import X.C817760Vvn;
import android.app.Application;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.SettingGroup;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.setting.EnableVideo2PhotosAB;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.ugc.aweme.creative.VideoTransNoteModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.ALambdaS20S2200000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoTransNoteSettingItem extends BasePublishSwitchSettingItem<Object> implements C0TA2 {
    public final Lazy LJIIL;
    public final C0TA9 LJIILIIL;
    public final VideoTransNoteSettingItem LJIILJJIL;
    public final C0T5Z LJIILL;

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIILIIL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILL;
    }

    public final int LJJIJIIJI() {
        return ((Number) this.LJIIL.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final C0TEX LJJIIJ() {
        boolean z;
        boolean zAreEqual;
        FragmentActivity activity;
        int i;
        if (LJJIJIIJI() >= EnableVideo2PhotosAB.getConfig().getMinVideoDuration() * 1000 && LJJIJIIJI() <= EnableVideo2PhotosAB.getConfig().getMaxVideoDuration() * 1000) {
            z = true;
        } else {
            z = false;
        }
        C746990TBu c746990TBu = new C746990TBu(R.drawable.__res_0x7f082a35);
        C746990TBu c746990TBu2 = null;
        Object[] objArr = 0;
        C0TEZ c0tez = new C0TEZ(new C747570TEa(R.string.__res_0x7f117243), null, 6);
        VideoTransNoteModel videoTransNoteModel = this.LIZ.getPublishModel().getVideoTransNoteModel();
        if (videoTransNoteModel != null) {
            zAreEqual = Intrinsics.areEqual(videoTransNoteModel.getPublishVideoTransNote(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f117243));
        VideoTransNoteModel videoTransNoteModel2 = this.LIZ.getPublishModel().getVideoTransNoteModel();
        if (videoTransNoteModel2 != null && Intrinsics.areEqual(videoTransNoteModel2.getPublishVideoTransNote(), Boolean.TRUE)) {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i));
        return new C0TEX(c746990TBu, c0tez, c746990TBu2, objArr == true ? 1 : 0, zAreEqual, new C747580TEb(StringBuilderCache.release(sb)), z, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0T5Z] */
    public VideoTransNoteSettingItem(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 282));
        this.LJIILIIL = new C0TA9(PublishSettingName.VIDEO_TRANS_NOTE, new C0TB8() { // from class: X.0TBJ
            {
                SettingGroup settingGroup = SettingGroup.AREA_1;
            }
        });
        this.LJIILJJIL = this;
        this.LJIILL = new SettingUseDataMonitor() { // from class: X.0T5Z
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                VideoTransNoteModel videoTransNoteModel = this.LIZLLL.LIZ.getPublishModel().getVideoTransNoteModel();
                if (videoTransNoteModel != null) {
                    return Intrinsics.areEqual(videoTransNoteModel.getPublishVideoTransNote(), Boolean.TRUE);
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                boolean zAreEqual;
                VideoTransNoteModel videoTransNoteModel = this.LIZLLL.LIZ.getPublishModel().getVideoTransNoteModel();
                if (videoTransNoteModel != null) {
                    zAreEqual = Intrinsics.areEqual(videoTransNoteModel.getPublishVideoTransNote(), Boolean.TRUE);
                } else {
                    zAreEqual = false;
                }
                return TuplesKt.to(Boolean.valueOf(zAreEqual), null);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final void LJJIIZI(DisplayPosition position) {
        Intrinsics.checkNotNullParameter(position, "position");
        if (LJJIJIIJI() < EnableVideo2PhotosAB.getMinVideoDurationMills()) {
            Application applicationLIZ = C0QWZ.LIZ();
            String minVideoDurationTips = EnableVideo2PhotosAB.getConfig().getMinVideoDurationTips();
            if (minVideoDurationTips == null) {
                minVideoDurationTips = C817760Vvn.LJFF(R.string.__res_0x7f117242);
            }
            CreativeStyleToastFactory.LIZJ(applicationLIZ, minVideoDurationTips);
            return;
        }
        if (LJJIJIIJI() <= EnableVideo2PhotosAB.getMaxVideoDurationMills()) {
            return;
        }
        Application applicationLIZ2 = C0QWZ.LIZ();
        String maxVideoDurationTips = EnableVideo2PhotosAB.getConfig().getMaxVideoDurationTips();
        if (maxVideoDurationTips == null) {
            maxVideoDurationTips = C817760Vvn.LJFF(R.string.__res_0x7f117241);
        }
        CreativeStyleToastFactory.LIZJ(applicationLIZ2, maxVideoDurationTips);
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem
    public final boolean LJJIIZ(DisplayPosition position, boolean z) {
        boolean zAreEqual;
        String str;
        FragmentActivity activity;
        int i;
        Intrinsics.checkNotNullParameter(position, "position");
        if (this.LIZ.getPublishModel().getVideoTransNoteModel() == null) {
            this.LIZ.getPublishModel().setVideoTransNoteModel(new VideoTransNoteModel(null));
        }
        VideoTransNoteModel videoTransNoteModel = this.LIZ.getPublishModel().getVideoTransNoteModel();
        if (videoTransNoteModel != null) {
            zAreEqual = Intrinsics.areEqual(videoTransNoteModel.getPublishVideoTransNote(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        String str2 = "on";
        if (zAreEqual) {
            str = "on";
        } else {
            str = "off";
        }
        VideoTransNoteModel videoTransNoteModel2 = this.LIZ.getPublishModel().getVideoTransNoteModel();
        if (videoTransNoteModel2 != null) {
            videoTransNoteModel2.setPublishVideoTransNote(Boolean.valueOf(z));
        }
        BaseShortVideoContext baseShortVideoContextLIZ = C718210Rzc.LIZ(this.LIZ);
        VideoTransNoteModel videoTransNoteModel3 = this.LIZ.getPublishModel().getVideoTransNoteModel();
        if (videoTransNoteModel3 == null || !Intrinsics.areEqual(videoTransNoteModel3.getPublishVideoTransNote(), Boolean.TRUE)) {
            str2 = "off";
        }
        CreativeMonitorExperiment.LJII("trans_pic_btn_click", new ALambdaS20S2200000_18(this, baseShortVideoContextLIZ, str, str2, 1));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getActivity().getString(R.string.__res_0x7f117243));
        VideoTransNoteModel videoTransNoteModel4 = this.LIZ.getPublishModel().getVideoTransNoteModel();
        if (videoTransNoteModel4 != null && Intrinsics.areEqual(videoTransNoteModel4.getPublishVideoTransNote(), Boolean.TRUE)) {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f11871c;
        } else {
            activity = this.LIZIZ.getActivity();
            i = R.string.__res_0x7f118713;
        }
        sb.append(activity.getString(i));
        BasePublishSwitchSettingItem.LJJIII(this, null, false, new C747580TEb(StringBuilderCache.release(sb)), 95);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.base.BasePublishSwitchSettingItem, com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) {
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        View viewLJJI = super.LJJI(containerLifecycleOwner, position, i);
        CreativeMonitorExperiment.LJII("trans_pic_btn_show", new ALambdaS491S0200000_18(this, C718210Rzc.LIZ(this.LIZ), 91));
        return viewLJJI;
    }
}
