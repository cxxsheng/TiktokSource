package com.ss.android.ugc.aweme.music.v2.presenter;

import X.C02SC;
import X.C0G0D;
import X.C1333240kgp;
import X.C1336570kmC;
import X.C1336620kmH;
import X.C1336800kmZ;
import X.C1336870kmg;
import X.C1336910kmk;
import X.C1337120kn5;
import X.C2280908pw;
import X.InterfaceC1334110kiE;
import X.InterfaceC1335280kk7;
import X.InterfaceC1337020kmv;
import Y.ACListenerS42S0100000_4;
import Y.ACListenerS65S0100000_28;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.ies.NullValueException;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.music.ab.MusicDetailImageEntryStrategyConfig;
import com.ss.android.ugc.aweme.music.ab.MusicDetailNewEntryFrequencyConfig;
import com.ss.android.ugc.aweme.music.model.DetailPageType;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicActivityResourceInfo;
import com.ss.android.ugc.aweme.music.model.MusicDetail;
import com.ss.android.ugc.aweme.music.pagedata.MusicDetailFragmentData;
import com.ss.android.ugc.aweme.music.tools.MusicDetailBottomController;
import com.ss.android.ugc.aweme.music.ui.CheckableImageView;
import com.ss.android.ugc.aweme.music.util.KevaUtils;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailPageStyleOptimized;
import com.ss.android.ugc.aweme.music.v2.header.FrequencyType;
import com.ss.android.ugc.aweme.music.v2.viewmodel.MusicDetailViewModel;
import com.ss.android.ugc.aweme.musicdsp.MDMusic;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.trends.ab.DetailPageActivityResourceOpt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MusicDetailTitlePresenter implements InterfaceC1337020kmv {
    public final Activity LIZ;
    public final LifecycleOwner LIZIZ;
    public final MusicDetailFragmentData LIZJ;
    public final ViewModelProvider LIZLLL;
    public final MusicDetailBottomController LJ;
    public final CheckableImageView LJFF;
    public ViewGroup LJI;
    public View LJII;
    public SmartImageView LJIIIIZZ;
    public View LJIIIZ;
    public TextView LJIIJ;
    public BubblePopupWindow LJIIJJI;
    public ImageView LJIIL;
    public ViewGroup LJIILIIL;
    public InterfaceC1335280kk7 LJIILJJIL;
    public MusicDetail LJIILL;
    public MDMusic LJIILLIIL;
    public boolean LJIIZILJ;
    public final C1336910kmk LJIJ;
    public final Lazy LJIJI;
    public final Lazy LJIJJ;

    public final boolean LJFF() {
        return C1336800kmZ.LJI(this.LIZJ);
    }

    public final String LJ() {
        String mid;
        if (this.LIZJ.isMultiDetail()) {
            String musicId = this.LIZJ.getMusicId();
            if (musicId == null) {
                return "";
            }
            return musicId;
        }
        MDMusic mDMusic = this.LJIILLIIL;
        if (mDMusic == null || (mid = mDMusic.getMid()) == null) {
            return "";
        }
        return mid;
    }

    public final void LJII() {
        MutableLiveData<MusicDetail> mutableLiveData;
        MutableLiveData<AvailableWindowSize> mutableLiveData2;
        C1336620kmH c1336620kmH = (C1336620kmH) this.LJIJI.getValue();
        if (c1336620kmH != null && (mutableLiveData2 = c1336620kmH.a) != null) {
            mutableLiveData2.observe(this.LIZIZ, new C2280908pw(new ALambdaS912S0100000_28(this, 281)));
        }
        MusicDetailViewModel musicDetailViewModel = (MusicDetailViewModel) this.LJIJJ.getValue();
        if (musicDetailViewModel != null && (mutableLiveData = musicDetailViewModel.f) != null) {
            mutableLiveData.observe(this.LIZIZ, new C2280908pw(new ALambdaS912S0100000_28(this, 282)));
        }
    }

    public final void LIZLLL(boolean z) {
        BubblePopupWindow bubblePopupWindow = this.LJIIJJI;
        if (bubblePopupWindow != null) {
            if (bubblePopupWindow.isShowing()) {
                if (z) {
                    bubblePopupWindow.LJ();
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                }
            }
            this.LJIIJJI = null;
        }
    }

    public final void LIZIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LJIJ.b.observe(fragment, new C2280908pw(new ALambdaS912S0100000_28(this, 280)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJFF, new ACListenerS42S0100000_4(this, 437));
    }

    public final void LJIIIIZZ(boolean z) {
        int i;
        if (z) {
            this.LJFF.setContentDescription("取消收藏");
            i = R.drawable.__res_0x7f08495d;
        } else {
            this.LJFF.setContentDescription("收藏");
            i = R.drawable.__res_0x7f081725;
        }
        this.LJFF.setImageDrawable(ContextCompat.getDrawable(this.LIZ, i));
    }

    @Override // X.InterfaceC1337020kmv
    public final void LJIIJJI(final C1336570kmC collectState) {
        String mid;
        Intrinsics.checkNotNullParameter(collectState, "collectState");
        String str = collectState.LIZ;
        MDMusic mDMusic = this.LJIILLIIL;
        if (mDMusic != null) {
            mid = mDMusic.getMid();
        } else {
            mid = null;
        }
        if (!Intrinsics.areEqual(str, mid)) {
            return;
        }
        if (!collectState.LIZIZ) {
            LIZLLL(false);
        }
        if (collectState.LIZLLL == 0 && !collectState.LIZJ) {
            this.LJFF.LJI();
            this.LJFF.setOnStateChangeListener(new InterfaceC1334110kiE() { // from class: X.0kmF
                @Override // X.InterfaceC1334110kiE
                public final void onAnimationEnd() {
                }

                @Override // X.InterfaceC1334110kiE
                public final void onStateChange(int i) {
                    this.LIZ.LJIIIIZZ(collectState.LIZIZ);
                }
            });
        } else {
            LJIIIIZZ(collectState.LIZIZ);
        }
    }

    @Override // X.InterfaceC1337020kmv
    public final void LJI(C1336570kmC collectState) {
        String id;
        Intrinsics.checkNotNullParameter(collectState, "collectState");
        MDMusic mDMusic = this.LJIILLIIL;
        if (mDMusic == null || (id = mDMusic.getMid()) == null || id.length() == 0 || !Intrinsics.areEqual(collectState.LIZ, id) || collectState.LIZLLL != 0) {
            return;
        }
        if (!collectState.LIZIZ) {
            LIZLLL(false);
            return;
        }
        BubblePopupWindow bubblePopupWindow = this.LJIIJJI;
        if (bubblePopupWindow != null && bubblePopupWindow.isShowing()) {
            return;
        }
        CheckableImageView checkableImageView = this.LJFF;
        Activity activity = this.LIZ;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(id, "id");
        this.LJIIJJI = C1333240kgp.LIZIZ(checkableImageView, activity, id, false, 400, 250, 0, false);
    }

    public final void LIZJ(final MusicDetail data) {
        Boolean boolValueOf;
        InterfaceC1335280kk7 c1337120kn5;
        SmartImageView smartImageView;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        String icon;
        List<MusicActivityResourceInfo> activityResourceInfos;
        String musicName;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LJIILL = data;
        this.LJIILLIIL = data.LJJLIIIJLJLI();
        boolean zLJJLIIIJLLLLLLLZ = data.LJJLIIIJLLLLLLLZ();
        this.LJIIZILJ = zLJJLIIIJLLLLLLLZ;
        if (zLJJLIIIJLLLLLLLZ) {
            MDMusic mDMusic = this.LJIILLIIL;
            SmartImageView smartImageView2 = null;
            if (mDMusic != null) {
                boolValueOf = Boolean.valueOf(mDMusic.isCollected());
            } else {
                boolValueOf = null;
            }
            LJIIIIZZ(C0G0D.LIZLLL(boolValueOf));
            this.LJIJ.Yk1(data, this);
            if (C1336870kmg.LIZ() && !LJFF()) {
                TextView textView = this.LJIIJ;
                if (textView != null) {
                    textView.setText(C1336870kmg.LIZ.LIZ());
                    return;
                }
                return;
            }
            if (MusicDetailPageStyleOptimized.LIZJ() && LJFF()) {
                ViewGroup viewGroup = this.LJIILIIL;
                if (viewGroup != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.m_d_res_0x7f0a58e9);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                this.LJIIIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            }
            TextView textView2 = this.LJIIJ;
            if (textView2 != null) {
                MDMusic mDMusic2 = this.LJIILLIIL;
                if (mDMusic2 != null) {
                    musicName = mDMusic2.getMusicName();
                } else {
                    musicName = null;
                }
                textView2.setText(musicName);
            }
            if (this.LJIILJJIL != null) {
                return;
            }
            if (MusicDetailPageStyleOptimized.LIZJ() && LJFF()) {
                return;
            }
            if (!DetailPageActivityResourceOpt.LIZ() || (!Intrinsics.areEqual(data.getDisableActivitySetting(), Boolean.TRUE) && ((activityResourceInfos = data.getActivityResourceInfos()) == null || activityResourceInfos.isEmpty()))) {
                if (Intrinsics.areEqual(data.getDisableActivitySetting(), Boolean.TRUE)) {
                    c1337120kn5 = new InterfaceC1335280kk7(data) { // from class: X.0kn6
                        public final MusicDetail LIZ;
                        public MusicActivityResourceInfo LIZIZ;

                        @Override // X.InterfaceC1335280kk7
                        public final MusicActivityResourceInfo LIZJ() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC1335280kk7
                        public final void onShow() {
                            MusicActivityResourceInfo musicActivityResourceInfo = this.LIZIZ;
                            if (musicActivityResourceInfo == null) {
                                return;
                            }
                            LJFF(musicActivityResourceInfo, FrequencyType.FIRST);
                            LJFF(musicActivityResourceInfo, FrequencyType.SECOND);
                        }

                        @Override // X.InterfaceC1335280kk7
                        public final void LIZ() {
                            MusicActivityResourceInfo musicActivityResourceInfo = this.LIZIZ;
                            if (musicActivityResourceInfo == null) {
                                return;
                            }
                            Gson gson = KevaUtils.LIZ;
                            FrequencyType frequencyType = FrequencyType.SECOND;
                            C1337250knI.LIZLLL(0, LJ(musicActivityResourceInfo, frequencyType, true), "music_sp");
                            C1337250knI.LIZLLL(-1L, LJ(musicActivityResourceInfo, frequencyType, false), "music_sp");
                        }

                        @Override // X.InterfaceC1335280kk7
                        public final boolean LIZIZ() {
                            List<MusicActivityResourceInfo> activityResourceInfos2 = this.LIZ.getActivityResourceInfos();
                            if (activityResourceInfos2 == null) {
                                return false;
                            }
                            ArrayList arrayList = new ArrayList();
                            for (Object obj : activityResourceInfos2) {
                                MusicActivityResourceInfo musicActivityResourceInfo = (MusicActivityResourceInfo) obj;
                                Intrinsics.checkNotNull(musicActivityResourceInfo);
                                if (StringExtKt.isNotNullOrEmpty(musicActivityResourceInfo.getLink())) {
                                    arrayList.add(obj);
                                }
                            }
                            Iterator it = arrayList.iterator();
                            while (it.hasNext()) {
                                MusicActivityResourceInfo musicActivityResourceInfo2 = (MusicActivityResourceInfo) it.next();
                                if (musicActivityResourceInfo2.getSkipFrequencyControl()) {
                                    this.LIZIZ = musicActivityResourceInfo2;
                                    return true;
                                }
                                Intrinsics.checkNotNull(musicActivityResourceInfo2);
                                if (LIZLLL(musicActivityResourceInfo2, FrequencyType.FIRST) && LIZLLL(musicActivityResourceInfo2, FrequencyType.SECOND)) {
                                    this.LIZIZ = musicActivityResourceInfo2;
                                    return true;
                                }
                            }
                            return false;
                        }

                        {
                            Intrinsics.checkNotNullParameter(data, "musicDetail");
                            this.LIZ = data;
                        }

                        public final boolean LIZLLL(MusicActivityResourceInfo musicActivityResourceInfo, FrequencyType frequencyType) {
                            Gson gson = KevaUtils.LIZ;
                            if (C1337250knI.LIZIZ(0, LJ(musicActivityResourceInfo, frequencyType, true), "music_sp") < MusicDetailNewEntryFrequencyConfig.LIZ(frequencyType)) {
                                return true;
                            }
                            if (frequencyType == FrequencyType.SECOND) {
                                return false;
                            }
                            if (System.currentTimeMillis() <= C1337250knI.LIZJ(-1L, LJ(musicActivityResourceInfo, frequencyType, false), "music_sp")) {
                                return false;
                            }
                            C1337250knI.LIZLLL(-1L, LJ(musicActivityResourceInfo, frequencyType, false), "music_sp");
                            C1337250knI.LIZLLL(0, LJ(musicActivityResourceInfo, frequencyType, true), "music_sp");
                            return true;
                        }

                        public final void LJFF(MusicActivityResourceInfo musicActivityResourceInfo, FrequencyType frequencyType) {
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            Gson gson = KevaUtils.LIZ;
                            long jLIZJ = C1337250knI.LIZJ(-1L, LJ(musicActivityResourceInfo, frequencyType, false), "music_sp");
                            if (jLIZJ >= 0 && jLIZJ >= jCurrentTimeMillis) {
                                C1337250knI.LIZLLL(Integer.valueOf(C1337250knI.LIZIZ(0, LJ(musicActivityResourceInfo, frequencyType, true), "music_sp") + 1), LJ(musicActivityResourceInfo, frequencyType, true), "music_sp");
                            } else {
                                C1337250knI.LIZLLL(Long.valueOf(TimeUnit.DAYS.toMillis(MusicDetailNewEntryFrequencyConfig.LIZIZ(frequencyType)) + jCurrentTimeMillis), LJ(musicActivityResourceInfo, frequencyType, false), "music_sp");
                                C1337250knI.LIZLLL(1, LJ(musicActivityResourceInfo, frequencyType, true), "music_sp");
                            }
                        }

                        public final String LJ(MusicActivityResourceInfo musicActivityResourceInfo, FrequencyType frequencyType, boolean z) {
                            String str;
                            String uid;
                            if (z) {
                                str = "count";
                            } else {
                                str = "time";
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("music_detail_entry_");
                            User curUser = AccountProxyService.userService().getCurUser();
                            if (curUser != null) {
                                uid = curUser.getUid();
                            } else {
                                uid = null;
                            }
                            sb.append(uid);
                            sb.append('_');
                            sb.append(musicActivityResourceInfo.getConfigurationType());
                            sb.append('_');
                            sb.append(musicActivityResourceInfo.getConfigurationId());
                            sb.append('_');
                            sb.append(frequencyType.ordinal());
                            sb.append('_');
                            sb.append(str);
                            sb.append('}');
                            return StringBuilderCache.release(sb);
                        }
                    };
                } else {
                    final MDMusic mDMusicLJJLIIIJLJLI = data.LJJLIIIJLJLI();
                    c1337120kn5 = new InterfaceC1335280kk7(mDMusicLJJLIIIJLJLI) { // from class: X.0knD
                        public final Music LIZ;
                        public MusicActivityResourceInfo LIZIZ;

                        @Override // X.InterfaceC1335280kk7
                        public final MusicActivityResourceInfo LIZJ() {
                            return this.LIZIZ;
                        }

                        @Override // X.InterfaceC1335280kk7
                        public final void LIZ() {
                            LIZLLL(0);
                            Gson gson = KevaUtils.LIZ;
                            C1337250knI.LIZLLL(0, "music_detail_head_image_accumulate_show_count", "music_sp");
                            LJ(0L);
                        }

                        @Override // X.InterfaceC1335280kk7
                        public final void onShow() {
                            Gson gson = KevaUtils.LIZ;
                            LIZLLL(C1337250knI.LIZIZ(0, "music_detail_head_image_show_count", "music_sp") + 1);
                            C1337250knI.LIZLLL(Integer.valueOf(C1337250knI.LIZIZ(0, "music_detail_head_image_accumulate_show_count", "music_sp") + 1), "music_detail_head_image_accumulate_show_count", "music_sp");
                            C1337250knI.LIZLLL(Long.valueOf(C0TFK.LIZ()), "music_detail_head_image_last_show_timestamp", "music_sp");
                        }

                        @Override // X.InterfaceC1335280kk7
                        public final boolean LIZIZ() {
                            Boolean originalMusicianEntry;
                            Integer musicianShowType;
                            Music music;
                            MusicDetailImageEntryStrategyConfig musicDetailImageEntryStrategyConfig;
                            String orginalMusicianUrl;
                            try {
                                originalMusicianEntry = C01Z8.LIZIZ.LIZ.getOriginalMusicianEntry();
                            } catch (NullValueException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.v2.he.SettingsMusicEntryManager", "enableShow", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                                originalMusicianEntry = Boolean.FALSE;
                            }
                            if (!originalMusicianEntry.booleanValue()) {
                                return false;
                            }
                            try {
                                musicianShowType = C01Z8.LIZIZ.LIZ.getMusicianShowType();
                            } catch (NullValueException e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.mu.v2.he.SettingsMusicEntryManager", "enableShow", "com/bytedance/ies/NullValueException", ProfileManager.VERSION);
                                musicianShowType = 0;
                            }
                            if ((musicianShowType != null && musicianShowType.intValue() == 1) || ((music = this.LIZ) != null && music.isOriginMusic())) {
                                try {
                                    musicDetailImageEntryStrategyConfig = (MusicDetailImageEntryStrategyConfig) SettingsManager.getInstance().getValueSafely("music_detail_image_entry_strategy", MusicDetailImageEntryStrategyConfig.class, C1337210knE.LIZ);
                                    if (musicDetailImageEntryStrategyConfig == null) {
                                        musicDetailImageEntryStrategyConfig = new MusicDetailImageEntryStrategyConfig();
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mu.ab.mus99", "g", "java/lang/Throwable", ProfileManager.VERSION);
                                    musicDetailImageEntryStrategyConfig = new MusicDetailImageEntryStrategyConfig();
                                }
                                if (musicDetailImageEntryStrategyConfig.getFirstStepCount() > -1) {
                                    if (musicDetailImageEntryStrategyConfig.getFirstStepCount() != 0) {
                                        Gson gson = KevaUtils.LIZ;
                                        if (C1337250knI.LIZJ(0L, "music_detail_head_image_show_interval", "music_sp") <= 0 || C0TFK.LIZ() - C1337250knI.LIZJ(0L, "music_detail_head_image_last_show_timestamp", "music_sp") >= C1337250knI.LIZJ(0L, "music_detail_head_image_show_interval", "music_sp")) {
                                            LJ(0L);
                                            if (C1337250knI.LIZIZ(0, "music_detail_head_image_accumulate_show_count", "music_sp") >= musicDetailImageEntryStrategyConfig.getSecondStepCount()) {
                                                LIZLLL(0);
                                                C1337250knI.LIZLLL(0, "music_detail_head_image_accumulate_show_count", "music_sp");
                                                LJ((long) (musicDetailImageEntryStrategyConfig.getSecondStepInterval() * 24 * 3600 * 1000));
                                                return false;
                                            }
                                            if (C1337250knI.LIZIZ(0, "music_detail_head_image_show_count", "music_sp") >= musicDetailImageEntryStrategyConfig.getFirstStepCount() && C1337250knI.LIZIZ(0, "music_detail_head_image_show_count", "music_sp") >= musicDetailImageEntryStrategyConfig.getFirstStepCount()) {
                                                LIZLLL(0);
                                                LJ((long) (musicDetailImageEntryStrategyConfig.getFirstStepInterval() * 24 * 3600 * 1000));
                                                return false;
                                            }
                                        }
                                    }
                                }
                                try {
                                    orginalMusicianUrl = C01Z8.LIZIZ.LIZ.getOrginalMusicianUrl("new_orginal_musician_url");
                                } catch (Exception e3) {
                                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.mu.v2.he.SettingsMusicEntryManager", "initEntryInfo", "java/lang/Exception", ProfileManager.VERSION);
                                    orginalMusicianUrl = null;
                                }
                                String str = "";
                                try {
                                    String stringValue = SettingsManager.getInstance().getStringValue("music_detail_image_entry", "");
                                    Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                                    str = stringValue;
                                } catch (Throwable th2) {
                                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.mu.ab.mus85", "g", "java/lang/Throwable", ProfileManager.VERSION);
                                }
                                this.LIZIZ = new MusicActivityResourceInfo(str, orginalMusicianUrl, ProfileManager.VERSION, "settings", false);
                                return true;
                            }
                            return false;
                        }

                        {
                            this.LIZ = mDMusicLJJLIIIJLJLI;
                        }

                        public static void LIZLLL(int i) {
                            Gson gson = KevaUtils.LIZ;
                            C1337250knI.LIZLLL(Integer.valueOf(i), "music_detail_head_image_show_count", "music_sp");
                        }

                        public static void LJ(long j) {
                            Gson gson = KevaUtils.LIZ;
                            C1337250knI.LIZLLL(Long.valueOf(j), "music_detail_head_image_show_interval", "music_sp");
                        }
                    };
                }
            } else {
                c1337120kn5 = new C1337120kn5(data, DetailPageType.MUSIC_DETAIL_PAGE);
            }
            this.LJIILJJIL = c1337120kn5;
            if (!c1337120kn5.LIZIZ()) {
                return;
            }
            ViewGroup viewGroup2 = this.LJIILIIL;
            if (viewGroup2 != null && (smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.m_2)) != null) {
                MusicActivityResourceInfo musicActivityResourceInfoLIZJ = c1337120kn5.LIZJ();
                if (musicActivityResourceInfoLIZJ != null && (icon = musicActivityResourceInfoLIZJ.getIcon()) != null && icon.length() != 0) {
                    lightenImageRequestBuilderLoad = Lighten.load(icon);
                } else {
                    lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f084960);
                }
                lightenImageRequestBuilderLoad.into(smartImageView);
                lightenImageRequestBuilderLoad.display();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartImageView, new ACListenerS65S0100000_28(this, 63));
                smartImageView2 = smartImageView;
            }
            this.LJIIIIZZ = smartImageView2;
            C02SC.LIZ(new ALambdaS859S0100000_28(this, 458));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.lang.String r5, com.ss.android.ugc.aweme.app.event.EventMapBuilder r6) {
        /*
            r4 = this;
            java.lang.String r1 = "news_ticker_type"
            java.lang.String r0 = "douyin_music_activity"
            r6.appendParam(r1, r0)
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = "single_song"
            r6.appendParam(r0, r1)
            java.lang.String r0 = "enter_method"
            r6.appendParam(r0, r1)
            java.lang.String r0 = "music_id"
            r6.appendParam(r0, r5)
            X.0kk7 r0 = r4.LJIILJJIL
            r3 = 0
            if (r0 == 0) goto L58
            com.ss.android.ugc.aweme.music.model.MusicActivityResourceInfo r2 = r0.LIZJ()
            if (r2 == 0) goto L59
            java.lang.String r1 = r2.getConfigurationType()
        L27:
            java.lang.String r0 = "configuration_type"
            r6.appendParam(r0, r1)
            if (r2 == 0) goto L56
            java.lang.String r1 = r2.getConfigurationId()
        L32:
            java.lang.String r0 = "configuration_id"
            r6.appendParam(r0, r1)
            java.lang.String r1 = "is_trends_page"
            java.lang.String r0 = "0"
            r6.appendParam(r1, r0)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 == 0) goto L50
            X.0JWy r0 = r0.accountService()
            if (r0 == 0) goto L50
            java.lang.String r3 = r0.getCurrentUserID()
        L50:
            java.lang.String r0 = "uid"
            r6.appendParam(r0, r3)
            return
        L56:
            r1 = r3
            goto L32
        L58:
            r2 = r3
        L59:
            r1 = r3
            goto L27
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailTitlePresenter.LIZ(java.lang.String, com.ss.android.ugc.aweme.app.event.EventMapBuilder):void");
    }

    public MusicDetailTitlePresenter(FragmentActivity activity, LifecycleOwner lifecycleOwner, MusicDetailFragmentData pageData, ViewModelProvider viewModelProvider, MusicDetailBottomController controller) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(pageData, "pageData");
        Intrinsics.checkNotNullParameter(viewModelProvider, "viewModelProvider");
        Intrinsics.checkNotNullParameter(controller, "controller");
        this.LIZ = activity;
        this.LIZIZ = lifecycleOwner;
        this.LIZJ = pageData;
        this.LIZLLL = viewModelProvider;
        this.LJ = controller;
        CheckableImageView checkableImageView = new CheckableImageView(activity, null);
        checkableImageView.setId(View.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(checkableImageView, "com.ss.android.ugc.aweme.music.v2.presenter.MusicDetailTitlePresenter.<init>()");
        checkableImageView.setContentDescription("收藏");
        this.LJFF = checkableImageView;
        this.LJIJ = (C1336910kmk) viewModelProvider.get(C1336910kmk.class);
        this.LJIJI = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 460));
        this.LJIJJ = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 461));
    }
}
