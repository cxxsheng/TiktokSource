package com.ss.android.ugc.aweme.memories.flashback;

import X.C0JZ8;
import X.C0XNL;
import X.C1388100m7J;
import X.C1388180m7R;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.sheet.DuxActionSheet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.memories.FlashbackEntranceCategory;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.IMemoriesLaunchService;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.FlashbackSchemaInfo;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfig;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.model.LaunchConfigKt;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import defpackage.v2;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS345S0300000_29;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FlashbackEntranceViewHolder extends RecyclerView.ViewHolder {
    public final Lazy a;
    public final Lazy b;
    public LaunchConfig c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlashbackEntranceViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 534));
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(itemView, 535));
        this.b = lazy;
        new LinkedHashSet();
        new AtomicBoolean(false);
        Object value = lazy.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        AppCompatTextView appCompatTextView = (AppCompatTextView) value;
        if (appCompatTextView != null) {
            ProfileLargeFontModeUtil.LIZ.getClass();
            appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        }
    }

    public final void h2(final C1388180m7R c1388180m7R, final Function0<Unit> hideFlashbackEntrance) {
        FlashbackSchemaInfo flashbackSchemaInfo;
        CharSequence text;
        Intrinsics.checkNotNullParameter(hideFlashbackEntrance, "hideFlashbackEntrance");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlashbackEntranceViewHolder bind ");
        sb.append(this);
        ALog.i("MemoLog", StringBuilderCache.release(sb));
        if (c1388180m7R == null || this.itemView.getContext() == null || (flashbackSchemaInfo = FlashbackSchemaInfo.Companion.toFlashbackSchemaInfo(c1388180m7R.LIZLLL)) == null) {
            return;
        }
        this.c = LaunchConfigKt.launcherConfig(new ALambdaS502S0200000_29(flashbackSchemaInfo, c1388180m7R, 48));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("privateCoverShufflingExpr-false, ");
        sb2.append(this);
        ALog.i("MemoLog", StringBuilderCache.release(sb2));
        Object value = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((SmartImageView) value).setActualImageScaleType(ScaleType.CENTER_CROP);
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c1388180m7R.LIZIZ);
        Object value2 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        lightenImageRequestBuilderLoad.into((SmartImageView) value2);
        lightenImageRequestBuilderLoad.display();
        Object value3 = this.a.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        ((ImageView) value3).setVisibility(0);
        if (c1388180m7R.LJI) {
            text = C0JZ8.LIZIZ().getPastMemoryTitle();
        } else {
            text = this.itemView.getResources().getText(R.string.__res_0x7f11579d);
        }
        Intrinsics.checkNotNull(text);
        Object value4 = this.b.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        ((TextView) value4).setText(text);
        this.itemView.setContentDescription(String.valueOf(this));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.memories.flashback.FlashbackEntranceViewHolder$bind$2
            @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
            public final void doClick(View view) {
                FragmentActivity fragmentActivity;
                boolean z;
                Context context = this.a.itemView.getContext();
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    boolean zCheckLocalMemoryPermission = C0JZ8.LIZ().checkLocalMemoryPermission(fragmentActivity);
                    C1388180m7R c1388180m7R2 = c1388180m7R;
                    if (c1388180m7R2.LIZJ != FlashbackEntranceCategory.DEFAULT) {
                        z = true;
                    } else {
                        z = false;
                    }
                    int i = c1388180m7R2.LJ;
                    C0JZ8.LIZIZ().recordEntranceClick(i);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("flashback_entrance_click", C1388100m7J.LIZ(z, i, zCheckLocalMemoryPermission, c1388180m7R2).builder(), "com.ss.android.ugc.aweme.memories.flashback.FlashbackEntranceViewHolder", "com.ss.android.ugc.aweme.memories.flashback.FlashbackEntranceViewHolder$bind$2", "doClick", "(Landroid/view/View;)V", "0");
                    IMemoriesLaunchService iMemoriesLaunchServiceLaunchService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().launchService();
                    LaunchConfig launchConfig = this.a.c;
                    if (launchConfig == null) {
                        launchConfig = new LaunchConfig();
                    }
                    iMemoriesLaunchServiceLaunchService.startMemoriesFeedsPage(fragmentActivity, launchConfig, AFLambdaS365S0000000_12.get$arr$(495));
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.itemView, new View.OnLongClickListener() { // from class: com.ss.android.ugc.aweme.memories.flashback.FlashbackEntranceViewHolder$bind$3
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    return LIZ(this, view);
                }
                OperateMonitor.onLongClick(view, FlashbackEntranceViewHolder$bind$3.class.getName());
                return LIZ(this, view);
            }

            public static boolean LIZ(FlashbackEntranceViewHolder$bind$3 flashbackEntranceViewHolder$bind$3, View view) throws Resources.NotFoundException {
                FragmentActivity fragmentActivity;
                FragmentManager supportFragmentManager;
                String simpleName;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(System.currentTimeMillis());
                        sb3.append(",3,");
                        sb3.append(flashbackEntranceViewHolder$bind$3.toString());
                        sb3.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb3.append(simpleName);
                        sb3.append(',');
                        sb3.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb3.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mem1.fla16.FlashbackEntranceViewHolder$bind$3", "com_ss_android_ugc_aweme_memories_flashback_FlashbackEntranceViewHolder$bind$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                }
                Context context = this.itemView.getContext();
                if (context instanceof FragmentActivity) {
                    fragmentActivity = (FragmentActivity) context;
                } else {
                    fragmentActivity = null;
                }
                boolean z = false;
                if (fragmentActivity != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                    DuxActionSheet.Companion companion = DuxActionSheet.Companion;
                    Function0<Unit> function0 = hideFlashbackEntrance;
                    FlashbackEntranceViewHolder flashbackEntranceViewHolder = this;
                    C1388180m7R c1388180m7R2 = c1388180m7R;
                    DuxActionSheet.DuxActionSheetBuilder duxActionSheetBuilder = new DuxActionSheet.DuxActionSheetBuilder();
                    String string = view.getResources().getString(R.string.__res_0x7f115797);
                    duxActionSheetBuilder.LIZ = null;
                    duxActionSheetBuilder.LIZIZ = string;
                    String string2 = view.getResources().getString(R.string.__res_0x7f115798);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    duxActionSheetBuilder.addHighlightAction(string2, new ALambdaS345S0300000_29((Function0) function0, (Function0<Unit>) flashbackEntranceViewHolder, (FlashbackEntranceViewHolder) c1388180m7R2, (C1388180m7R) 1));
                    duxActionSheetBuilder.build().show(supportFragmentManager, (String) null);
                    boolean zCheckLocalMemoryPermission = C0JZ8.LIZ().checkLocalMemoryPermission(this.itemView.getContext());
                    C1388180m7R c1388180m7R3 = c1388180m7R;
                    if (c1388180m7R3.LIZJ != FlashbackEntranceCategory.DEFAULT) {
                        z = true;
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("long_press_flashback_entrance", C1388100m7J.LIZ(z, c1388180m7R3.LJ, zCheckLocalMemoryPermission, c1388180m7R3).builder(), "com.ss.android.ugc.aweme.profile.memories.MemoriesMob", "com.ss.android.ugc.aweme.profile.memories.MemoriesMob", "mobFlashbackEntranceLongClick", "(ZIZLcom/ss/android/ugc/aweme/memories/FlashbackEntranceData;)V", "0");
                    z = true;
                }
                Boolean boolValueOf = Boolean.valueOf(z);
                if (boolValueOf != null) {
                    return boolValueOf.booleanValue();
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }
        });
    }
}
