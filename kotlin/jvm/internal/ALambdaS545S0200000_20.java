package kotlin.jvm.internal;

import X.AbstractC843550WwI;
import X.AbstractC853360XSx;
import X.C0WNJ;
import X.C0X6P;
import X.C0X7D;
import X.C0XAI;
import X.C0XF5;
import X.C0XH3;
import X.C0XHA;
import X.C0XHP;
import X.C0XQE;
import X.C0XQL;
import X.C0XT0;
import X.C0XUS;
import X.C0XUW;
import X.C0XUX;
import X.C0Z8X;
import X.C112J;
import X.C12TL;
import X.C1569680qqB;
import X.C19282610Pd;
import X.C19321610bj;
import X.C19442610vF;
import X.C19545211Sd;
import X.C19RT;
import X.C19SJ;
import X.C1BQX;
import X.C21348218Zp;
import X.C21590719Uw;
import X.C2198208cb;
import X.C2226908hE;
import X.C2293861Ejl;
import X.C318990CVq;
import X.C809630Vig;
import X.C824620WGj;
import X.C827090WPw;
import X.C828200WUd;
import X.C829490WZc;
import X.C830640WbT;
import X.C830680WbX;
import X.C831620Wd3;
import X.C842500Wub;
import X.C844500Wxp;
import X.C848670XAw;
import X.C849400XDr;
import X.C849450XDw;
import X.C852040XNv;
import X.C852660XQf;
import X.C853780XUn;
import X.C856210Xbc;
import X.C856460Xc1;
import X.C856470Xc2;
import X.InterfaceC1382030lxW;
import X.InterfaceC1553110qPS;
import X.InterfaceC19442910vI;
import X.InterfaceC19443510vO;
import X.InterfaceC535510Ksc;
import X.InterfaceC833560WgB;
import X.InterfaceC833600WgF;
import X.InterfaceC840120Wql;
import X.InterfaceC841300Wsf;
import X.InterfaceC850250XGy;
import X.InterfaceC856520Xc7;
import X.InterfaceC856530Xc8;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS90S0100000_2;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Fragment;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.location.GpsStatus;
import android.location.LocationManager;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.GestureDetector;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ViewSwitcher;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.business.comment.edit.CommentEditViewModel;
import com.bytedance.android.gamecp.business.gamedetail.asyncinflate.GameAsyncInflate;
import com.bytedance.android.hook.window.AppWindows;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.ultra.danmaku.util.DanmakuLogInstanceHolder;
import com.bytedance.common.ultra.danmaku.util.IDanmakuALog;
import com.bytedance.common.ultra.danmaku.view.IDanmakuView;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.header.BasicPanelHeader;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.textswitcher.DuxTextSwitcher;
import com.bytedance.dux.toast.DuxToastCenterLocation;
import com.bytedance.dux.toast.DuxToastContent;
import com.bytedance.dux.toast.DuxToastLocation;
import com.bytedance.dux.toast.DuxToastTopLocation;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.token.AbsTokenHolder;
import com.bytedance.dux.token.FontModeToken;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.bean.Course;
import com.bytedance.ies.ugc.aweme.classroom.course.video.VideoCourseFragment;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionChangeViewModel;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipType;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item.PlayEndTipItem;
import com.bytedance.ies.ugc.aweme.classroom.course.video.tips.item.PlayStartTipItem;
import com.bytedance.ies.ugc.aweme.classroom.datasource.AnchorInfo;
import com.bytedance.ies.ugc.aweme.classroom.datasource.InitialRequestEvent;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListPresenterParams;
import com.bytedance.ies.ugc.aweme.classroom.lesson.presenters.list.LessonListViewInitPresenter;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton;
import com.ss.android.ad.splash.core.ui.compliance.slide.SplashAdLeftSlideView;
import com.ss.android.ad.splash.core.ui.compliance.slide.WaveDrawable;
import com.ss.android.ad.splash.creative.CreativeWaveDrawable;
import com.ss.android.ad.splash.creative.SplashCreativeContainerView;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ad.container.profile.delegate.PlatformTrustDelegate;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.ui.BulletContainerViewOfCanClick;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.MaskedFullscreenDialogFragment;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.ui.BaseTabStageView;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.dialog.PrivacyPolicyDialogNew;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.manager.PrivacyDialogManager;
import com.ss.android.ugc.aweme.compliance.business.privacydialog.util.PrivacyDialogManageUtil;
import com.ss.android.ugc.aweme.emoji.store.view.EmojiTitleBar;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.favorites.auto_group.AutoGroupEditFolderNameDialog;
import com.ss.android.ugc.aweme.feed.danmaku.adapter.ConfigAdapter;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.bean.ConfigContentBean;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuActionBubble;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuBlockingWordsListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListPortraitPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ui.setting.DanmakuQuickSettingPanel;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.ClickDanmakuCompat;
import com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuMaskCompat;
import com.ss.android.ugc.aweme.feed.mensa.config.MensaDebounceInterval;
import com.ss.android.ugc.aweme.feed.mensa.model.MensaContext;
import com.ss.android.ugc.aweme.following.group.FollowGroupDetailActivity;
import com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupDetailAdapter;
import com.ss.android.ugc.aweme.hamlet.impl.debugBall.DebugPanelManager;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.ref.FixWidthFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.view.growth.NumberSlipTextView;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.main.privacydialog.privacydialognew.PrivacyDialogBusinessCodeService;
import com.ss.android.ugc.aweme.metrics.FollowUserEvent;
import com.ss.android.ugc.aweme.mix.refactor.dialog.header.AbsDialogHeader;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.v2.ab.MusicDetailPageStyleOptimized;
import com.ss.android.ugc.aweme.music.v2.header.LunaMusicDetailHeadMainMusicView;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.privacy_dialog.IPrivacyDialogBusinessCodeService;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.PandaProfilePagerInfo;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.core.ProfileLoadFailedType;
import com.ss.android.ugc.aweme.relation.view.FollowUserButton;
import com.ss.android.ugc.aweme.search.ai.commonbiz.markdown.customview.code.mermaid.MermaidCodeMarkdownView;
import com.ss.android.ugc.aweme.search.voice.view.VosMaskViewV2;
import com.ss.android.ugc.aweme.setting.theme.guide.LightThemeGuideDialogFragment;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.caption.SideBarCaptionManager;
import com.ss.android.ugc.aweme.sidebar.component.HomeSideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.component.lynxcontainer.BaseSideBarLynxComponent;
import com.ss.android.ugc.aweme.sidebar.component.more.CombineCellComponent;
import com.ss.android.ugc.aweme.sidebar.data.SideBarEntryLocalDataManager;
import com.ss.android.ugc.aweme.social.profilevisitor.VisitorEntranceView;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.business.ime.KeyboardDialog;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public class ALambdaS545S0200000_20 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(C0XH3 c0xh3, C0XH3<Object, Object> c0xh32, List<? extends QModel> list) {
        super(0);
        this.$t = list;
        this.l1 = c0xh3;
        this.l0 = c0xh32;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(AbstractC853360XSx abstractC853360XSx, C852660XQf c852660XQf, int i) {
        super(0);
        this.$t = i;
        this.l1 = abstractC853360XSx;
        this.l0 = c852660XQf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(C0XUW c0xuw, C0XUX c0xux, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0xuw;
        this.l1 = c0xux;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(InterfaceC856520Xc7 interfaceC856520Xc7, C856210Xbc c856210Xbc, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC856520Xc7;
        this.l1 = c856210Xbc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(C1569680qqB c1569680qqB, PlatformTrustDelegate platformTrustDelegate, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1569680qqB;
        this.l1 = platformTrustDelegate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(C19282610Pd c19282610Pd, C853780XUn c853780XUn, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19282610Pd;
        this.l1 = c853780XUn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(C112J c112j, C856460Xc1 c856460Xc1, int i) {
        super(0);
        this.$t = i;
        this.l0 = c112j;
        this.l1 = c856460Xc1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(C19545211Sd c19545211Sd, C19545211Sd c19545211Sd2, Function2<? super Boolean, ? super Pair<Integer, String>, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l1 = c19545211Sd;
        this.l0 = c19545211Sd2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Activity activity, InterfaceC833600WgF interfaceC833600WgF, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.l0 = interfaceC833600WgF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Activity activity, C21590719Uw c21590719Uw, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = c21590719Uw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Activity activity, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = activity;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Fragment fragment, Intent intent, int i) {
        super(0);
        this.$t = i;
        this.l1 = fragment;
        this.l0 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = bluetoothAdapter;
        this.l0 = leScanCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = bluetoothLeScanner;
        this.l0 = scanCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(ClipboardManager clipboardManager, ClipData clipData, int i) {
        super(0);
        this.$t = i;
        this.l1 = clipboardManager;
        this.l0 = clipData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener, int i) {
        super(0);
        this.$t = i;
        this.l1 = clipboardManager;
        this.l0 = onPrimaryClipChangedListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, C0X6P c0x6p, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = c0x6p;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, SpannableStringBuilder spannableStringBuilder, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = spannableStringBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, DuxTextSwitcher duxTextSwitcher, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = duxTextSwitcher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, SplashAdLeftSlideView splashAdLeftSlideView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = splashAdLeftSlideView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, SplashCreativeContainerView splashCreativeContainerView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = splashCreativeContainerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, FixWidthFrameLayout fixWidthFrameLayout, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = fixWidthFrameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, VosMaskViewV2 vosMaskViewV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = vosMaskViewV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(LocationManager locationManager, GpsStatus.Listener listener, int i) {
        super(0);
        this.$t = i;
        this.l1 = locationManager;
        this.l0 = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Bundle bundle, Context context, int i) {
        super(0);
        this.$t = i;
        this.l0 = bundle;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(FrameLayout frameLayout, MermaidCodeMarkdownView mermaidCodeMarkdownView, int i) {
        super(0);
        this.$t = i;
        this.l0 = frameLayout;
        this.l1 = mermaidCodeMarkdownView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(ConstraintLayout constraintLayout, PandaProfilePagerInfo pandaProfilePagerInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = constraintLayout;
        this.l1 = pandaProfilePagerInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(CommentEditViewModel commentEditViewModel, CommentEditViewModel commentEditViewModel2, List<? extends C828200WUd> list) {
        super(0);
        this.$t = list;
        this.l1 = commentEditViewModel;
        this.l0 = commentEditViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(GameAsyncInflate.AsyncInflaterImpl.InflateTransactionImpl inflateTransactionImpl, GameAsyncInflate.AsyncInflaterImpl asyncInflaterImpl, int i) {
        super(0);
        this.$t = i;
        this.l0 = inflateTransactionImpl;
        this.l1 = asyncInflaterImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(AppWindows appWindows, Object obj, int i) {
        super(0);
        this.$t = i;
        this.l1 = appWindows;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(KeyboardDialog keyboardDialog, InterfaceC841300Wsf interfaceC841300Wsf, int i) {
        super(0);
        this.$t = i;
        this.l1 = keyboardDialog;
        this.l0 = interfaceC841300Wsf;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(AbsTokenHolder absTokenHolder, AbsTokenHolder<T> absTokenHolder2, Class<T> cls) {
        super(0);
        this.$t = cls;
        this.l1 = absTokenHolder;
        this.l0 = absTokenHolder2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Course course, AnchorInfo anchorInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = course;
        this.l0 = anchorInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(VideoCourseFragment videoCourseFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoCourseFragment;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(ResolutionChangeViewModel resolutionChangeViewModel, IEPVideoResolution iEPVideoResolution, int i) {
        super(0);
        this.$t = i;
        this.l1 = resolutionChangeViewModel;
        this.l0 = iEPVideoResolution;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(PlayEndTipItem playEndTipItem, QContext qContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = playEndTipItem;
        this.l0 = qContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(PlayStartTipItem playStartTipItem, QContext qContext, int i) {
        super(0);
        this.$t = i;
        this.l1 = playStartTipItem;
        this.l0 = qContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(LessonListViewInitPresenter lessonListViewInitPresenter, LessonListPresenterParams lessonListPresenterParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = lessonListViewInitPresenter;
        this.l0 = lessonListPresenterParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(SmartImageView smartImageView, C849400XDr c849400XDr, int i) {
        super(0);
        this.$t = i;
        this.l1 = smartImageView;
        this.l0 = c849400XDr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(MaskedFullscreenDialogFragment maskedFullscreenDialogFragment, MaskedFullscreenDialogFragment maskedFullscreenDialogFragment2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = maskedFullscreenDialogFragment;
        this.l0 = maskedFullscreenDialogFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(BaseTabStageView baseTabStageView, BaseTabStageView baseTabStageView2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = baseTabStageView;
        this.l0 = baseTabStageView2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(PrivacyPolicyDialogNew privacyPolicyDialogNew, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l0 = privacyPolicyDialogNew;
        this.l1 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(AutoGroupEditFolderNameDialog autoGroupEditFolderNameDialog, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = autoGroupEditFolderNameDialog;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(ConfigAdapter configAdapter, ConfigContentBean configContentBean, int i) {
        super(0);
        this.$t = i;
        this.l1 = configAdapter;
        this.l0 = configContentBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(DanmakuActionBubble danmakuActionBubble, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = danmakuActionBubble;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = danmakuBlockingWordsListPortraitPanel;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(DanmakuListItemViewHolderLight danmakuListItemViewHolderLight, DanmakuStruct danmakuStruct, int i) {
        super(0);
        this.$t = i;
        this.l1 = danmakuListItemViewHolderLight;
        this.l0 = danmakuStruct;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(DanmakuListPortraitPanel danmakuListPortraitPanel, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = danmakuListPortraitPanel;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(DanmakuSettingPanel danmakuSettingPanel, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = danmakuSettingPanel;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(DanmakuQuickSettingPanel danmakuQuickSettingPanel, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = danmakuQuickSettingPanel;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(ClickDanmakuCompat clickDanmakuCompat, C0XAI c0xai, int i) {
        super(0);
        this.$t = i;
        this.l1 = clickDanmakuCompat;
        this.l0 = c0xai;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder, FollowingGroupDetailAdapter followingGroupDetailAdapter, int i) {
        super(0);
        this.$t = i;
        this.l0 = followingGroupDetailHolder;
        this.l1 = followingGroupDetailAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(DebugPanelManager debugPanelManager, FragmentActivity fragmentActivity, int i) {
        super(0);
        this.$t = i;
        this.l1 = debugPanelManager;
        this.l0 = fragmentActivity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(AbsDialogHeader absDialogHeader, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = absDialogHeader;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView, Music music, int i) {
        super(0);
        this.$t = i;
        this.l1 = lunaMusicDetailHeadMainMusicView;
        this.l0 = music;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(LightThemeGuideDialogFragment lightThemeGuideDialogFragment, Bundle bundle, int i) {
        super(0);
        this.$t = i;
        this.l1 = lightThemeGuideDialogFragment;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(HomeSideBarEntryComponent homeSideBarEntryComponent, C0XQE c0xqe, int i) {
        super(0);
        this.$t = i;
        this.l1 = homeSideBarEntryComponent;
        this.l0 = c0xqe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(BaseSideBarLynxComponent baseSideBarLynxComponent, BaseSideBarLynxComponent baseSideBarLynxComponent2, Ref.ObjectRef<String> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l1 = baseSideBarLynxComponent;
        this.l0 = baseSideBarLynxComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(CombineCellComponent combineCellComponent, C827090WPw c827090WPw, int i) {
        super(0);
        this.$t = i;
        this.l1 = combineCellComponent;
        this.l0 = c827090WPw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(CombineCellComponent combineCellComponent, C0XHP c0xhp, int i) {
        super(0);
        this.$t = i;
        this.l1 = combineCellComponent;
        this.l0 = c0xhp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(CombineCellComponent combineCellComponent, CombineCellComponent combineCellComponent2, List<String> list) {
        super(0);
        this.$t = list;
        this.l1 = combineCellComponent;
        this.l0 = combineCellComponent2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(VisitorEntranceView visitorEntranceView, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = visitorEntranceView;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(com.tt.miniapp.business.ime.KeyboardDialog keyboardDialog, KeyboardDialog.ActionCallback actionCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = keyboardDialog;
        this.l0 = actionCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(CharSequence charSequence, NumberSlipTextView numberSlipTextView, int i) {
        super(0);
        this.$t = i;
        this.l0 = charSequence;
        this.l1 = numberSlipTextView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS545S0200000_20(Function0 function0, Function0<Unit> function02, C0XHA c0xha) {
        super(0);
        this.$t = c0xha;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Function1 function1, CheckResult checkResult, int i) {
        super(0);
        this.$t = i;
        this.l0 = function1;
        this.l1 = checkResult;
    }

    /* renamed from: com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$addPrimaryClipChangedListener$1_-1653837969_android_content_ClipboardManager_addPrimaryClipChangedListener$0, reason: not valid java name */
    public static void m3138x2b4d38bd(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener) {
        if (HeliosOptimize.shouldSkip(101801, clipboardManager)) {
            clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
            return;
        }
        Object[] objArr = {onPrimaryClipChangedListener};
        if (HeliosOptimize.shouldSkip(101801, clipboardManager, objArr)) {
            clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;)V");
        extraInfo.setHashTokenValue(-1653837969);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101801, "android/content/ClipboardManager", "addPrimaryClipChangedListener", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.addPrimaryClipChangedListener(onPrimaryClipChangedListener);
    }

    public static void com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$removePrimaryClipChangedListener$1_243394326_android_content_ClipboardManager_removePrimaryClipChangedListener$1(ClipboardManager clipboardManager, ClipboardManager.OnPrimaryClipChangedListener onPrimaryClipChangedListener) {
        if (HeliosOptimize.shouldSkip(101802, clipboardManager)) {
            clipboardManager.removePrimaryClipChangedListener(onPrimaryClipChangedListener);
            return;
        }
        Object[] objArr = {onPrimaryClipChangedListener};
        if (HeliosOptimize.shouldSkip(101802, clipboardManager, objArr)) {
            clipboardManager.removePrimaryClipChangedListener(onPrimaryClipChangedListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/ClipboardManager$OnPrimaryClipChangedListener;)V");
        extraInfo.setHashTokenValue(243394326);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(101802, "android/content/ClipboardManager", "removePrimaryClipChangedListener", clipboardManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        clipboardManager.removePrimaryClipChangedListener(onPrimaryClipChangedListener);
    }

    /* renamed from: com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startLeScanUnsafe$1_-641115663_android_bluetooth_BluetoothAdapter_startLeScan$2, reason: not valid java name */
    public static boolean m3139xbd10d875(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (HeliosOptimize.shouldSkip(100024, bluetoothAdapter)) {
            return bluetoothAdapter.startLeScan(leScanCallback);
        }
        Object[] objArr = {leScanCallback};
        if (HeliosOptimize.shouldSkip(100024, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.startLeScan(leScanCallback);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)Z");
        extraInfo.setHashTokenValue(-641115663);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100024, "android/bluetooth/BluetoothAdapter", "startLeScan", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.startLeScan(leScanCallback);
    }

    public static void com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startScanUnsafe$1_1521180564_android_bluetooth_le_BluetoothLeScanner_startScan$3(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback) {
        if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner)) {
            bluetoothLeScanner.startScan(scanCallback);
            return;
        }
        Object[] objArr = {scanCallback};
        if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner, objArr)) {
            bluetoothLeScanner.startScan(scanCallback);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/bluetooth/le/ScanCallback;)V");
        extraInfo.setHashTokenValue(1521180564);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100025, "android/bluetooth/le/BluetoothLeScanner", "startScan", bluetoothLeScanner, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        bluetoothLeScanner.startScan(scanCallback);
    }

    public static boolean com_bytedance_bpea_entry_api_location_LocationEntry$Companion$addGpsStatusListener$1_264382945_android_location_LocationManager_addGpsStatusListener$4(LocationManager locationManager, GpsStatus.Listener listener) {
        if (HeliosOptimize.shouldSkip(100005, locationManager)) {
            return locationManager.addGpsStatusListener(listener);
        }
        Object[] objArr = {listener};
        if (HeliosOptimize.shouldSkip(100005, locationManager, objArr)) {
            return locationManager.addGpsStatusListener(listener);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GpsStatus$Listener;)Z");
        extraInfo.setHashTokenValue(264382945);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100005, "android/location/LocationManager", "addGpsStatusListener", locationManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : locationManager.addGpsStatusListener(listener);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            case 99:
                return invoke$99(this);
            case 100:
                return invoke$100(this);
            case 101:
                return invoke$101(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((Function1) aLambdaS545S0200000_20.l0).invoke((CheckResult) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$100(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((VisitorEntranceView) aLambdaS545S0200000_20.l1).H1((User) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        com_bytedance_bpea_entry_api_clipboard_ClipboardEntry$Companion$removePrimaryClipChangedListener$1_243394326_android_content_ClipboardManager_removePrimaryClipChangedListener$1((ClipboardManager) aLambdaS545S0200000_20.l1, (ClipboardManager.OnPrimaryClipChangedListener) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_backflow_clipboard_ClipboardManagerLancet_setPrimaryClip((ClipboardManager) aLambdaS545S0200000_20.l1, (ClipData) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startScanUnsafe$1_1521180564_android_bluetooth_le_BluetoothLeScanner_startScan$3((BluetoothLeScanner) aLambdaS545S0200000_20.l1, (ScanCallback) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((Function1) aLambdaS545S0200000_20.l0).invoke((CheckResult) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        final Context context = (Context) aLambdaS545S0200000_20.l0;
        final DuxTextSwitcher duxTextSwitcher = (DuxTextSwitcher) aLambdaS545S0200000_20.l1;
        return new ViewSwitcher.ViewFactory() { // from class: X.0XhA
            @Override // android.widget.ViewSwitcher.ViewFactory
            public final View makeView() {
                C859660XhB c859660XhB;
                int i;
                int[] iArr;
                Integer num;
                DuxTextView duxTextView = new DuxTextView(context, null, 0);
                C859610Xh6 c859610Xh6 = duxTextSwitcher.a;
                if (c859610Xh6 != null) {
                    c859660XhB = c859610Xh6.LIZ;
                    if (c859660XhB != null && (num = c859660XhB.LIZ) != null) {
                        duxTextView.setTextColor(num.intValue());
                    }
                } else {
                    c859660XhB = null;
                }
                if (c859660XhB != null) {
                    Float f = c859660XhB.LIZIZ;
                    if (f != null) {
                        duxTextView.setTextSize(1, f.floatValue());
                    }
                    Typeface typeface = c859660XhB.LIZLLL;
                    if (typeface != null) {
                        duxTextView.setTypeface(typeface);
                    }
                }
                if (c859660XhB != null && (iArr = c859660XhB.LIZJ) != null && iArr.length == 4) {
                    duxTextView.setPadding(iArr[0], iArr[1], iArr[2], iArr[3]);
                }
                duxTextView.setGravity(16);
                duxTextView.setSingleLine(true);
                C859610Xh6 c859610Xh62 = duxTextSwitcher.a;
                if (c859610Xh62 != null && c859610Xh62.LJI) {
                    duxTextView.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                    C859610Xh6 c859610Xh63 = duxTextSwitcher.a;
                    if (c859610Xh63 != null) {
                        i = c859610Xh63.LIZJ;
                    } else {
                        i = -1;
                    }
                    duxTextView.setMarqueeRepeatLimit(i);
                    duxTextView.setSelected(true);
                    duxTextView.setHorizontallyScrolling(true);
                    duxTextView.setFocusableInTouchMode(true);
                    return duxTextView;
                }
                duxTextView.setEllipsize(TextUtils.TruncateAt.END);
                return duxTextView;
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS545S0200000_20.l1, (Intent) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((MaskedFullscreenDialogFragment) aLambdaS545S0200000_20.l1).dismissCurrentFragment((Function0) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((BaseTabStageView) aLambdaS545S0200000_20.l1).LJFF((Function0) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((BaseTabStageView) aLambdaS545S0200000_20.l1).LJ((Function0) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) aLambdaS545S0200000_20.l1, (Intent) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static final Object invoke$63(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return new C0XUS((C0XUW) aLambdaS545S0200000_20.l0, (C0XUX) aLambdaS545S0200000_20.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((InterfaceC856520Xc7) aLambdaS545S0200000_20.l0).LIZ((C856210Xbc) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((InterfaceC856530Xc8) aLambdaS545S0200000_20.l0).LIZ((C856210Xbc) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForFragment((Fragment) aLambdaS545S0200000_20.l1, (Intent) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        m3138x2b4d38bd((ClipboardManager) aLambdaS545S0200000_20.l1, (ClipboardManager.OnPrimaryClipChangedListener) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        HomeSideBarEntryComponent homeSideBarEntryComponent = (HomeSideBarEntryComponent) aLambdaS545S0200000_20.l1;
        C0XQE c0xqe = (C0XQE) aLambdaS545S0200000_20.l0;
        homeSideBarEntryComponent.p = c0xqe;
        homeSideBarEntryComponent.LJJIIJ(c0xqe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        HomeSideBarEntryComponent homeSideBarEntryComponent = (HomeSideBarEntryComponent) aLambdaS545S0200000_20.l1;
        C0XQE c0xqe = (C0XQE) aLambdaS545S0200000_20.l0;
        homeSideBarEntryComponent.p = c0xqe;
        homeSideBarEntryComponent.LJJIIJ(c0xqe);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((Function1) aLambdaS545S0200000_20.l0).invoke((CheckResult) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((CombineCellComponent) aLambdaS545S0200000_20.l1).LJJJJL((C827090WPw) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((CombineCellComponent) aLambdaS545S0200000_20.l1).LJJJJLI(((C827090WPw) aLambdaS545S0200000_20.l0).LIZ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$99(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((VisitorEntranceView) aLambdaS545S0200000_20.l1).H1((User) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ArrayList<C828200WUd> value = ((CommentEditViewModel) aLambdaS545S0200000_20.l1).d.getValue();
        if (value != null) {
            value.addAll((List) aLambdaS545S0200000_20.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((C19545211Sd) aLambdaS545S0200000_20.l1).LJJZZI = false;
        ((Function2) aLambdaS545S0200000_20.l0).invoke(Boolean.TRUE, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return Boolean.valueOf(m3139xbd10d875((BluetoothAdapter) aLambdaS545S0200000_20.l1, (BluetoothAdapter.LeScanCallback) aLambdaS545S0200000_20.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return Boolean.valueOf(com_bytedance_bpea_entry_api_location_LocationEntry$Companion$addGpsStatusListener$1_264382945_android_location_LocationManager_addGpsStatusListener$4((LocationManager) aLambdaS545S0200000_20.l1, (GpsStatus.Listener) aLambdaS545S0200000_20.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((VideoCourseFragment) aLambdaS545S0200000_20.l1).wV();
        ((View) aLambdaS545S0200000_20.l0).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#DFE0E1"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((ResolutionChangeViewModel) aLambdaS545S0200000_20.l1).d = true;
        return new C842500Wub((IEPVideoResolution) aLambdaS545S0200000_20.l0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return new InitialRequestEvent(new C844500Wxp(((Course) aLambdaS545S0200000_20.l1).getCourseId(), false, (AnchorInfo) aLambdaS545S0200000_20.l0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return new LinearLayoutManager(QPresenterKt.getContext((LessonListViewInitPresenter) aLambdaS545S0200000_20.l1), !Intrinsics.areEqual(((LessonListPresenterParams) aLambdaS545S0200000_20.l0).getHorizontalStyle(), Boolean.TRUE) ? 1 : 0, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        WaveDrawable waveDrawable = new WaveDrawable((Context) aLambdaS545S0200000_20.l0);
        waveDrawable.setCallback((SplashAdLeftSlideView) aLambdaS545S0200000_20.l1);
        return waveDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        WaveDrawable waveDrawable = new WaveDrawable((Context) aLambdaS545S0200000_20.l0);
        waveDrawable.setCallback((SplashAdLeftSlideView) aLambdaS545S0200000_20.l1);
        return waveDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        CreativeWaveDrawable creativeWaveDrawable = new CreativeWaveDrawable((Context) aLambdaS545S0200000_20.l0, null, 1);
        creativeWaveDrawable.setCallback((C0X6P) aLambdaS545S0200000_20.l1);
        return creativeWaveDrawable;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return LayoutInflater.from((Context) aLambdaS545S0200000_20.l0).inflate(R.layout.__res_0x7f0d0f9b, (EmojiTitleBar) aLambdaS545S0200000_20.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Lazy<Pair<Float, Float>> lazy = ConfigAdapter.LJ;
        ConfigAdapter configAdapter = (ConfigAdapter) aLambdaS545S0200000_20.l1;
        C831620Wd3.LIZ(configAdapter.LIZJ, configAdapter, (ConfigContentBean) aLambdaS545S0200000_20.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (((ClickDanmakuCompat) aLambdaS545S0200000_20.l1).o) {
            ((C0XAI) aLambdaS545S0200000_20.l0).tryResumePlay();
            ((ClickDanmakuCompat) aLambdaS545S0200000_20.l1).o = false;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        new C0WNJ((Context) aLambdaS545S0200000_20.l0, true).LIZLLL(0, (SpannableStringBuilder) aLambdaS545S0200000_20.l1, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((C112J) aLambdaS545S0200000_20.l0).LIZIZ.getLifecycle().addObserver((C856460Xc1) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((C112J) aLambdaS545S0200000_20.l0).LIZIZ.getLifecycle().removeObserver((C856460Xc1) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((C112J) aLambdaS545S0200000_20.l0).LIZIZ.getLifecycle().addObserver((C856470Xc2) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((C112J) aLambdaS545S0200000_20.l0).LIZIZ.getLifecycle().removeObserver((C856470Xc2) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((ArrayList) ((AbstractC853360XSx) aLambdaS545S0200000_20.l1).LIZJ).add(new C0XT0(false, "数据校验不通过", (C852660XQf) aLambdaS545S0200000_20.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((ArrayList) ((AbstractC853360XSx) aLambdaS545S0200000_20.l1).LIZJ).add(new C0XT0(true, "", (C852660XQf) aLambdaS545S0200000_20.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((ArrayList) ((AbstractC853360XSx) aLambdaS545S0200000_20.l1).LIZJ).add(new C0XT0(false, "新消息版本号小于本地缓存", (C852660XQf) aLambdaS545S0200000_20.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Context context = (Context) aLambdaS545S0200000_20.l0;
        final FixWidthFrameLayout fixWidthFrameLayout = (FixWidthFrameLayout) aLambdaS545S0200000_20.l1;
        return new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.0WcW
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onSingleTapConfirmed(MotionEvent e) {
                Function0<Unit> function0;
                Intrinsics.checkNotNullParameter(e, "e");
                FixWidthFrameLayout fixWidthFrameLayout2 = fixWidthFrameLayout;
                if (fixWidthFrameLayout2.d && (function0 = fixWidthFrameLayout2.e) != null) {
                    function0.invoke();
                }
                return super.onSingleTapConfirmed(e);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return View.inflate(BasicPanelHeader.LIZ((AbsDialogHeader) aLambdaS545S0200000_20.l1, (Context) aLambdaS545S0200000_20.l0), ((AbsDialogHeader) aLambdaS545S0200000_20.l1).LJIIIIZZ(), null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ConstraintLayout constraintLayout = (ConstraintLayout) aLambdaS545S0200000_20.l0;
        final PandaProfilePagerInfo pandaProfilePagerInfo = (PandaProfilePagerInfo) aLambdaS545S0200000_20.l1;
        TimonTransmit.android_view_View_post(constraintLayout, new Runnable() { // from class: X.10TY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C10TZ c10tzLJJIZ = pandaProfilePagerInfo.LJJIZ();
                ProfileLoadFailedType type = ProfileLoadFailedType.USER;
                c10tzLJJIZ.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                PandaEventViewModel pandaEventViewModel = c10tzLJJIZ.e;
                pandaEventViewModel.getClass();
                pandaEventViewModel.h.setValue(type);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        BaseSideBarLynxComponent baseSideBarLynxComponent = (BaseSideBarLynxComponent) aLambdaS545S0200000_20.l1;
        BulletContainerViewOfCanClick bulletContainerViewOfCanClick = baseSideBarLynxComponent.x;
        if (bulletContainerViewOfCanClick != null) {
            baseSideBarLynxComponent.LJJL(bulletContainerViewOfCanClick, (String) ((Ref.ObjectRef) aLambdaS545S0200000_20.l0).element);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        return ContextCompat.getDrawable(((View) aLambdaS545S0200000_20.l0).getContext(), ((Number) ((C852040XNv) aLambdaS545S0200000_20.l1).f.getValue()).intValue());
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ((Function0) aLambdaS545S0200000_20.l0).invoke();
        ViewExtensionsKt.LJIIIZ((C0XHA) aLambdaS545S0200000_20.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$101(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (((com.tt.miniapp.business.ime.KeyboardDialog) aLambdaS545S0200000_20.l1).hideSoftInputFromWindow()) {
            KeyboardDialog.ActionCallback actionCallback = (KeyboardDialog.ActionCallback) aLambdaS545S0200000_20.l0;
            if (actionCallback != null) {
                actionCallback.onSucceed();
            }
        } else {
            KeyboardDialog.ActionCallback actionCallback2 = (KeyboardDialog.ActionCallback) aLambdaS545S0200000_20.l0;
            if (actionCallback2 != null) {
                actionCallback2.onFailure("Failed to hide soft input from window.");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        C21348218Zp c21348218Zp = new C21348218Zp((Context) aLambdaS545S0200000_20.l0);
        ((NormalAdButton) aLambdaS545S0200000_20.l1).setMIconTvAdImageLoader(c21348218Zp);
        ImageView imageViewLIZ = c21348218Zp.LIZ(ImageView.ScaleType.CENTER_CROP);
        imageViewLIZ.setId(R.id.ysp);
        SceneContextHookUtil.setViewInvokePoint(imageViewLIZ, "com.ss.android.ad.splash.core.ui.button.normal.NormalAdButton$iconIv$2.invoke()");
        return imageViewLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        LinearLayout linearLayout = new LinearLayout((Context) aLambdaS545S0200000_20.l0);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, C0X7D.LJ((Context) aLambdaS545S0200000_20.l0, 280));
        layoutParams.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        linearLayout.setOrientation(1);
        linearLayout.setBackground(((SplashCreativeContainerView) aLambdaS545S0200000_20.l1).getBackgroundLayer());
        ((SplashCreativeContainerView) aLambdaS545S0200000_20.l1).addView(linearLayout);
        return linearLayout;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ViewGroup viewGroupLIZ;
        InterfaceC1553110qPS interfaceC1553110qPS = ((C1569680qqB) aLambdaS545S0200000_20.l0).LJIIIZ;
        if (interfaceC1553110qPS == null || (viewGroupLIZ = interfaceC1553110qPS.LIZ()) == null) {
            View view = (View) ((PlatformTrustDelegate) aLambdaS545S0200000_20.l1).LIZIZ.getValue();
            if (view != null) {
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v90);
            }
            return null;
        }
        return viewGroupLIZ;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ViewGroup bulletContainer;
        InterfaceC1553110qPS interfaceC1553110qPS = ((C1569680qqB) aLambdaS545S0200000_20.l0).LJIIIZ;
        if (interfaceC1553110qPS == null || (bulletContainer = interfaceC1553110qPS.getBulletContainer()) == null) {
            View view = (View) ((PlatformTrustDelegate) aLambdaS545S0200000_20.l1).LIZLLL.getValue();
            if (view != null) {
                return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.v9m);
            }
            return null;
        }
        return bulletContainer;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (!((Bundle) aLambdaS545S0200000_20.l0).getBoolean("url_check_result", true)) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_alertShow(new AlertDialog.Builder((Context) aLambdaS545S0200000_20.l1).setMessage("anchor_url或api_url不在白名单内导致加载失败，具体咨询彭毅 pengyi.byte@bytedance.com。线下临时测试可通过悬浮球调试工具绕过"));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        ((AutoGroupEditFolderNameDialog) aLambdaS545S0200000_20.l1).excessTextLimitToastDisposable = publishSubjectCreate.throttleFirst(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS90S0100000_2((Context) aLambdaS545S0200000_20.l0, 78), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(91), 18));
        return publishSubjectCreate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        DanmakuActionBubble danmakuActionBubble = (DanmakuActionBubble) aLambdaS545S0200000_20.l1;
        C830640WbT.LIZ(danmakuActionBubble.LIZ, danmakuActionBubble.LIZIZ).LIZ((View) aLambdaS545S0200000_20.l0);
        C830680WbX c830680WbX = (C830680WbX) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) aLambdaS545S0200000_20.l0, R.id.if6);
        if (c830680WbX != null) {
            c830680WbX.a.getFrameRender().destroy();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Context context = ((DanmakuBlockingWordsListPortraitPanel) aLambdaS545S0200000_20.l1).getContext();
        if (context != null) {
            DanmakuBlockingWordsListPortraitPanel danmakuBlockingWordsListPortraitPanel = (DanmakuBlockingWordsListPortraitPanel) aLambdaS545S0200000_20.l1;
            Dialog dialogLJIIZILJ = PadCustomViewServiceImpl.LIZIZ().LJIIZILJ(danmakuBlockingWordsListPortraitPanel, context, 0, new ALambdaS545S0200000_20(danmakuBlockingWordsListPortraitPanel, (Bundle) aLambdaS545S0200000_20.l0, 45));
            if (dialogLJIIZILJ != null) {
                return dialogLJIIZILJ;
            }
        }
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (((com.bytedance.bdp.app.interactgame.biz.ime.KeyboardDialog) aLambdaS545S0200000_20.l1).LIZIZ()) {
            InterfaceC841300Wsf interfaceC841300Wsf = (InterfaceC841300Wsf) aLambdaS545S0200000_20.l0;
            if (interfaceC841300Wsf != null) {
                interfaceC841300Wsf.onSucceed();
            }
        } else {
            InterfaceC841300Wsf interfaceC841300Wsf2 = (InterfaceC841300Wsf) aLambdaS545S0200000_20.l0;
            if (interfaceC841300Wsf2 != null) {
                interfaceC841300Wsf2.onFailure("Failed to hide soft input from window.");
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Context context = ((DanmakuListPortraitPanel) aLambdaS545S0200000_20.l1).getContext();
        if (context != null) {
            DanmakuListPortraitPanel danmakuListPortraitPanel = (DanmakuListPortraitPanel) aLambdaS545S0200000_20.l1;
            Dialog dialogLJIIZILJ = PadCustomViewServiceImpl.LIZIZ().LJIIZILJ(danmakuListPortraitPanel, context, 0, new ALambdaS545S0200000_20(danmakuListPortraitPanel, (Bundle) aLambdaS545S0200000_20.l0, 49));
            if (dialogLJIIZILJ != null) {
                return dialogLJIIZILJ;
            }
        }
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Context context = ((DanmakuSettingPanel) aLambdaS545S0200000_20.l1).getContext();
        if (context != null) {
            DanmakuSettingPanel danmakuSettingPanel = (DanmakuSettingPanel) aLambdaS545S0200000_20.l1;
            Dialog dialogLJIIZILJ = PadCustomViewServiceImpl.LIZIZ().LJIIZILJ(danmakuSettingPanel, context, 0, new ALambdaS545S0200000_20(danmakuSettingPanel, (Bundle) aLambdaS545S0200000_20.l0, 52));
            if (dialogLJIIZILJ != null) {
                return dialogLJIIZILJ;
            }
        }
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Context context = ((DanmakuQuickSettingPanel) aLambdaS545S0200000_20.l1).getContext();
        if (context != null) {
            DanmakuQuickSettingPanel danmakuQuickSettingPanel = (DanmakuQuickSettingPanel) aLambdaS545S0200000_20.l1;
            Dialog dialogLJIIZILJ = PadCustomViewServiceImpl.LIZIZ().LJIIZILJ(danmakuQuickSettingPanel, context, 0, new ALambdaS545S0200000_20(danmakuQuickSettingPanel, (Bundle) aLambdaS545S0200000_20.l0, 55));
            if (dialogLJIIZILJ != null) {
                return dialogLJIIZILJ;
            }
        }
        return super/*com.bytedance.dux.panel.DuxBasicPanelFragment*/.onCreateDialog((Bundle) aLambdaS545S0200000_20.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        final FollowingGroupDetailAdapter.FollowingGroupDetailHolder followingGroupDetailHolder = (FollowingGroupDetailAdapter.FollowingGroupDetailHolder) aLambdaS545S0200000_20.l0;
        FollowUserButton followUserButton = followingGroupDetailHolder.b;
        final FollowingGroupDetailAdapter followingGroupDetailAdapter = (FollowingGroupDetailAdapter) aLambdaS545S0200000_20.l1;
        C19442610vF c19442610vF = new C19442610vF((InterfaceC1382030lxW) followUserButton, (InterfaceC19442910vI) new C19321610bj() { // from class: X.10p5
            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZ() {
                return 34;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int LIZIZ() {
                return 31;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final int getChannelId() {
                return 231;
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final String getEnterFrom() {
                return "follow_group_detail";
            }

            @Override // X.C19321610bj, X.InterfaceC19442910vI
            public final void LJ(int i, User user) throws Resources.NotFoundException {
                String str;
                String str2;
                String str3;
                String str4;
                Intrinsics.checkNotNullParameter(user, "user");
                followingGroupDetailHolder.b.LJIIIZ(i, user.getFollowerStatus());
                FollowingGroupDetailAdapter followingGroupDetailAdapter2 = followingGroupDetailAdapter;
                followingGroupDetailAdapter2.getClass();
                if (i == 0) {
                    str = "follow_cancel";
                } else {
                    str = "follow";
                }
                FollowUserEvent followUserEvent = new FollowUserEvent(str);
                followUserEvent.LJJJJZI = followingGroupDetailAdapter2.LLLLZIL().a.LIZ;
                followUserEvent.LIZJ = "follow_group_detail";
                followUserEvent.LJJLI = "follow_button";
                if (user.getFollowStatus() == 0) {
                    str2 = "1007";
                } else {
                    str2 = "1036";
                }
                followUserEvent.LJJJJZ = str2;
                String uid = user.getUid();
                followUserEvent.LJJJLL = uid;
                followUserEvent.LLFII = uid;
                followUserEvent.LJLI = C192241102q.LIZIZ(user);
                followUserEvent.LJLLLLLL = user.getFollowStatus();
                followUserEvent.LJLLILLLL = followingGroupDetailAdapter2.LLLLZIL().a.LIZIZ;
                followUserEvent.LJLLJ = followingGroupDetailAdapter2.LLLLZIL().a.LIZJ;
                if (Intrinsics.areEqual(str, "follow_cancel")) {
                    if (user.getFollowStatus() == 2) {
                        str4 = "be_followed";
                    } else {
                        str4 = "unfollow";
                    }
                    followUserEvent.LJJZ = str4;
                } else {
                    if (user.getFollowerStatus() == 1) {
                        str3 = "mutual";
                    } else {
                        str3 = "single";
                    }
                    followUserEvent.LJJZ = str3;
                }
                followUserEvent.post();
            }
        }, false);
        final FollowingGroupDetailAdapter followingGroupDetailAdapter2 = (FollowingGroupDetailAdapter) aLambdaS545S0200000_20.l1;
        c19442610vF.e = new InterfaceC19443510vO() { // from class: X.0XLh
            @Override // X.InterfaceC19443510vO
            public final void LIZ(FollowStatus followStatus) {
                FragmentActivity fragmentActivity = followingGroupDetailAdapter2.x;
                Intrinsics.checkNotNull(fragmentActivity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.group.FollowGroupDetailActivity");
                ((FollowGroupDetailActivity) fragmentActivity).g = true;
            }
        };
        return c19442610vF;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (HamletWorldRtcMgr.LJIIJ()) {
            ((DebugPanelManager) aLambdaS545S0200000_20.l1).LJIIZILJ((FragmentActivity) aLambdaS545S0200000_20.l0);
        } else {
            C12TL.LJ((FragmentActivity) aLambdaS545S0200000_20.l0, "加载hamlet_mars_plugin插件失败", new DuxToastCenterLocation(0, 0));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        String string;
        CharSequence charSequence = (CharSequence) aLambdaS545S0200000_20.l0;
        if (charSequence == null || (string = charSequence.toString()) == null || !((NumberSlipTextView) aLambdaS545S0200000_20.l1).LJJ(string)) {
            return null;
        }
        NumberSlipTextView numberSlipTextView = (NumberSlipTextView) aLambdaS545S0200000_20.l1;
        ViewGroup.LayoutParams layoutParams = numberSlipTextView.getLayoutParams();
        layoutParams.width = -2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(numberSlipTextView, layoutParams);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        InterfaceC850250XGy<Value> interfaceC850250XGy = ((C0XH3) aLambdaS545S0200000_20.l1).b;
        List list = (List) aLambdaS545S0200000_20.l0;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<Value of com.ss.android.ugc.aweme.kiwi.viewpager.internal.AsyncQPagingFetcher>");
        interfaceC850250XGy.LJIIIZ(((C0XH3) aLambdaS545S0200000_20.l1).a.getKey(), list, ((C0XH3) aLambdaS545S0200000_20.l1).a.hasPre());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        InterfaceC850250XGy<Value> interfaceC850250XGy = ((C0XH3) aLambdaS545S0200000_20.l1).b;
        List list = (List) aLambdaS545S0200000_20.l0;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<Value of com.ss.android.ugc.aweme.kiwi.viewpager.internal.AsyncQPagingFetcher>");
        interfaceC850250XGy.LIZ(((C0XH3) aLambdaS545S0200000_20.l1).a.getKey(), list, ((C0XH3) aLambdaS545S0200000_20.l1).a.hasMore());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        InterfaceC850250XGy<Value> interfaceC850250XGy = ((C0XH3) aLambdaS545S0200000_20.l1).b;
        List list = (List) aLambdaS545S0200000_20.l0;
        Intrinsics.checkNotNull(list, "null cannot be cast to non-null type kotlin.collections.List<Value of com.ss.android.ugc.aweme.kiwi.viewpager.internal.AsyncQPagingFetcher>");
        interfaceC850250XGy.LIZIZ(((C0XH3) aLambdaS545S0200000_20.l1).a.getKey(), list, ((C0XH3) aLambdaS545S0200000_20.l1).a.hasPre(), ((C0XH3) aLambdaS545S0200000_20.l1).a.hasMore());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (((SmartImageView) aLambdaS545S0200000_20.l1).getDrawable() == null) {
            ((SmartImageView) aLambdaS545S0200000_20.l1).setScaleType(ImageView.ScaleType.CENTER_CROP);
            ((SmartImageView) aLambdaS545S0200000_20.l1).setImageDrawable((C849400XDr) aLambdaS545S0200000_20.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        C19282610Pd c19282610Pd = (C19282610Pd) aLambdaS545S0200000_20.l0;
        String str = c19282610Pd.LIZIZ;
        ProfileDotBusiness profileDotBusiness = c19282610Pd.LIZJ;
        if (profileDotBusiness == null) {
            Intrinsics.throwUninitializedPropertyAccessException("profileDotBusiness");
            profileDotBusiness = null;
        }
        profileDotManager.getClass();
        InterfaceC535510Ksc interfaceC535510KscLLII = ProfileDotManager.LLII(profileDotBusiness, str);
        if (interfaceC535510KscLLII != null) {
            interfaceC535510KscLLII.LIZLLL((C853780XUn) aLambdaS545S0200000_20.l1, ((C19282610Pd) aLambdaS545S0200000_20.l0).LIZIZ, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        int iIntValue;
        if (((FrameLayout) aLambdaS545S0200000_20.l0).getMeasuredWidth() > 0) {
            iIntValue = ((FrameLayout) aLambdaS545S0200000_20.l0).getMeasuredWidth();
        } else {
            iIntValue = ((Number) ((MermaidCodeMarkdownView) aLambdaS545S0200000_20.l1).LJIIJ.getValue()).intValue();
        }
        return Integer.valueOf((int) Math.ceil(iIntValue * 0.6374269f));
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (StringUtilsKt.isNonNullOrEmpty(((C0XQL) aLambdaS545S0200000_20.l0).LJII())) {
            final HomeSideBarEntryComponent homeSideBarEntryComponent = (HomeSideBarEntryComponent) aLambdaS545S0200000_20.l1;
            final C0XQL c0xql = (C0XQL) aLambdaS545S0200000_20.l0;
            ThreadUtils.LIZJ(1000L, new Runnable() { // from class: X.0XQQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0XF5 c0xf5LJ = homeSideBarEntryComponent.LJ();
                    if (c0xf5LJ != null) {
                        String strLIZ = c0xql.LIZ();
                        String str = "";
                        if (strLIZ == null) {
                            strLIZ = "";
                        }
                        String strLJII = c0xql.LJII();
                        if (strLJII != null) {
                            str = strLJII;
                        }
                        final C0XQL c0xql2 = c0xql;
                        final HomeSideBarEntryComponent homeSideBarEntryComponent2 = homeSideBarEntryComponent;
                        c0xf5LJ.showBubble(strLIZ, str, new IHomePageBubbleListener() { // from class: X.0XQO
                            @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                            public final void onDismiss() {
                            }

                            @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                            public final void onClick() {
                                C0XQL c0xql3 = c0xql2;
                                Context context = homeSideBarEntryComponent2.a.LIZ.getContext();
                                String strLJFF = c0xql3.LJFF();
                                boolean zLJ = c0xql3.LJ();
                                boolean zLIZLLL = c0xql3.LIZLLL();
                                String strLIZJ = c0xql3.LIZJ();
                                String strLIZ2 = c0xql3.LIZ();
                                if (strLIZ2 == null) {
                                    strLIZ2 = "";
                                }
                                SideBarCaptionManager.Companion.LIZIZ(context, strLJFF, zLJ, zLIZLLL, strLIZJ, "", strLIZ2, "");
                            }

                            @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                            public final void onResult(int i) {
                                C1BQX c1bqx = C1BQX.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("showBubble result:");
                                sb.append(i);
                                sb.append(", bizId:");
                                sb.append(c0xql2.LIZ());
                                c1bqx.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb));
                                if (i == 0) {
                                    Lazy lazy = SideBarEntryLocalDataManager.LIZ;
                                    SideBarEntryLocalDataManager.LIZ().storeLong("bubble_version", c0xql2.LJIIIIZZ());
                                }
                            }
                        }, null);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        CombineCellComponent combineCellComponent = (CombineCellComponent) aLambdaS545S0200000_20.l1;
        combineCellComponent.U = false;
        combineCellComponent.u.LJIIIIZZ((C827090WPw) aLambdaS545S0200000_20.l0);
        CombineCellComponent combineCellComponent2 = (CombineCellComponent) aLambdaS545S0200000_20.l1;
        C827090WPw c827090WPw = (C827090WPw) aLambdaS545S0200000_20.l0;
        List<String> supportTabs = c827090WPw.LIZ;
        c827090WPw.getClass();
        Intrinsics.checkNotNullParameter(supportTabs, "supportTabs");
        combineCellComponent2.LJJJLIIL(new C827090WPw(supportTabs, true), new ALambdaS545S0200000_20((CombineCellComponent) aLambdaS545S0200000_20.l1, (C827090WPw) aLambdaS545S0200000_20.l0, 93));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        CombineCellComponent combineCellComponent = (CombineCellComponent) aLambdaS545S0200000_20.l1;
        if (combineCellComponent.T) {
            combineCellComponent.u.LJIIL(new C827090WPw((List) aLambdaS545S0200000_20.l0, true));
            ((CombineCellComponent) aLambdaS545S0200000_20.l1).LJJJJLI((List) aLambdaS545S0200000_20.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS545S0200000_20 aLambdaS545S0200000_20) throws Throwable {
        GameAsyncInflate.AsyncInflaterImpl.InflateTransactionImpl inflateTransactionImpl = (GameAsyncInflate.AsyncInflaterImpl.InflateTransactionImpl) aLambdaS545S0200000_20.l0;
        List<Integer> list = inflateTransactionImpl.LIZJ;
        GameAsyncInflate.AsyncInflaterImpl asyncInflaterImpl = (GameAsyncInflate.AsyncInflaterImpl) aLambdaS545S0200000_20.l1;
        Iterator<Integer> it = list.iterator();
        while (it.hasNext()) {
            int iIntValue = it.next().intValue();
            try {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflateTransactionImpl.LIZ, iIntValue, inflateTransactionImpl.LIZIZ, false);
                asyncInflaterImpl.b.put(Integer.valueOf(iIntValue), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.asyncinflate.GameAsyncInflate$AsyncInflaterImpl$InflateTransactionImpl$commit$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        for (Map.Entry<InterfaceC833600WgF, String> entry : PrivacyDialogManager.LIZJ.entrySet()) {
            if (Intrinsics.areEqual(entry.getValue(), String.valueOf(System.identityHashCode((PrivacyPolicyDialogNew) aLambdaS545S0200000_20.l0))) || entry.getValue() == null) {
                entry.getKey().LJI(((PrivacyPolicyDialogNew) aLambdaS545S0200000_20.l0).getMContext());
            }
        }
        ALog.i("PrivacyDialogNewManager", "onOnCreate");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS545S0200000_20 aLambdaS545S0200000_20) throws Resources.NotFoundException {
        DuxToastLocation duxToastTopLocation;
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        Activity activity = (Activity) aLambdaS545S0200000_20.l0;
        String string = activity.getResources().getString(R.string.__res_0x7f11118e);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        DuxToastContent.DuxToastTextContent duxToastTextContent = new DuxToastContent.DuxToastTextContent(string);
        if (((C21590719Uw) aLambdaS545S0200000_20.l1).j2()) {
            duxToastTopLocation = new DuxToastCenterLocation(0, 0);
        } else {
            duxToastTopLocation = new DuxToastTopLocation(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        duxToastV2.LJFF(activity, duxToastTextContent, null, duxToastTopLocation, 3000, true, false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        IDanmakuALog infoALog;
        int[] iArr = C848670XAw.LIZ;
        C848670XAw.LIZIZ(((IDanmakuView) aLambdaS545S0200000_20.l0).getView(), ((DanmakuMaskCompat) aLambdaS545S0200000_20.l1).LJIIIIZZ, false);
        ((DanmakuMaskCompat) aLambdaS545S0200000_20.l1).LJI.setValue(new Rect(((DanmakuMaskCompat) aLambdaS545S0200000_20.l1).LJIIIIZZ));
        DanmakuMaskCompat danmakuMaskCompat = (DanmakuMaskCompat) aLambdaS545S0200000_20.l1;
        DanmakuLogInstanceHolder danmakuLogInstanceHolder = DanmakuLogInstanceHolder.INSTANCE;
        if (danmakuLogInstanceHolder.getLevel() <= 4 && (infoALog = danmakuLogInstanceHolder.getInfoALog()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("danmaku rect: ");
            sb.append(danmakuMaskCompat.LJIIIIZZ);
            IDanmakuALog.DefaultImpls.log$default(infoALog, "DanmakuRect", StringBuilderCache.release(sb), null, 4, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Lazy lazy = MensaDebounceInterval.LIZ;
        final long jLongValue = ((Number) MensaDebounceInterval.LIZ.getValue()).longValue();
        final ViewGroup viewGroup = C19RT.LJFF((MensaContext) aLambdaS545S0200000_20.l0).LIZIZ;
        if (viewGroup != null) {
            final MensaContext mensaContext = (MensaContext) aLambdaS545S0200000_20.l0;
            final C19SJ c19sj = (C19SJ) aLambdaS545S0200000_20.l1;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new View.OnClickListener() { // from class: X.0WDq
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC823910WDq.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC823910WDq viewOnClickListenerC823910WDq, View view) {
                    String simpleName;
                    if (!NoDoubleClickUtils.LIZ(viewGroup, jLongValue) && !NoDoubleClickUtils.LIZ(C19RT.LJFF(mensaContext).LIZLLL, jLongValue)) {
                        c19sj.LIZ(C19S0.LIZIZ, mensaContext);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC823910WDq.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.co.MensaEventDispatcher$initialize$9$invoke$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_feed_mensa_core_MensaEventDispatcher$initialize$9$invoke$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        final ViewGroup viewGroup2 = C19RT.LJFF((MensaContext) aLambdaS545S0200000_20.l0).LIZLLL;
        if (viewGroup2 != null) {
            final C19SJ c19sj2 = (C19SJ) aLambdaS545S0200000_20.l1;
            final MensaContext mensaContext2 = (MensaContext) aLambdaS545S0200000_20.l0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup2, new View.OnClickListener() { // from class: X.0WDp
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC823900WDp.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC823900WDp viewOnClickListenerC823900WDp, View view) {
                    String simpleName;
                    if (!NoDoubleClickUtils.LIZ(viewGroup2, jLongValue)) {
                        c19sj2.LIZ(C19S2.LIZIZ, mensaContext2);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC823900WDp.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.men1.co.MensaEventDispatcher$initialize$9$invoke$$inlined$setDebounceClickListener$2", "com_ss_android_ugc_aweme_feed_mensa_core_MensaEventDispatcher$initialize$9$invoke$$inlined$setDebounceClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        if (C0Z8X.LIZ((Context) aLambdaS545S0200000_20.l0)) {
            return new LinearGradient(((VosMaskViewV2) aLambdaS545S0200000_20.l1).getWidth(), 0.0f, 0.0f, ((VosMaskViewV2) aLambdaS545S0200000_20.l1).getHeight(), ((VosMaskViewV2) aLambdaS545S0200000_20.l1).getDarkColors(), ((VosMaskViewV2) aLambdaS545S0200000_20.l1).getDarkPositions(), Shader.TileMode.CLAMP);
        }
        return new LinearGradient(((VosMaskViewV2) aLambdaS545S0200000_20.l1).getWidth(), 0.0f, 0.0f, ((VosMaskViewV2) aLambdaS545S0200000_20.l1).getHeight(), ((VosMaskViewV2) aLambdaS545S0200000_20.l1).getLightColors(), ((VosMaskViewV2) aLambdaS545S0200000_20.l1).getLightPositions(), Shader.TileMode.CLAMP);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        C0XF5 c0xf5LJ;
        if (StringUtilsKt.isNonNullOrEmpty(((C0XQL) aLambdaS545S0200000_20.l0).LJII()) && (c0xf5LJ = ((HomeSideBarEntryComponent) aLambdaS545S0200000_20.l1).LJ()) != null) {
            String strLIZ = ((C0XQL) aLambdaS545S0200000_20.l0).LIZ();
            String str = "";
            if (strLIZ == null) {
                strLIZ = "";
            }
            String strLJII = ((C0XQL) aLambdaS545S0200000_20.l0).LJII();
            if (strLJII != null) {
                str = strLJII;
            }
            final C0XQL c0xql = (C0XQL) aLambdaS545S0200000_20.l0;
            final HomeSideBarEntryComponent homeSideBarEntryComponent = (HomeSideBarEntryComponent) aLambdaS545S0200000_20.l1;
            c0xf5LJ.showBubble(strLIZ, str, new IHomePageBubbleListener() { // from class: X.0XQN
                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                public final void onDismiss() {
                }

                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                public final void onClick() {
                    C0XQL c0xql2 = c0xql;
                    Context context = homeSideBarEntryComponent.a.LIZ.getContext();
                    String strLJFF = c0xql2.LJFF();
                    boolean zLJ = c0xql2.LJ();
                    boolean zLIZLLL = c0xql2.LIZLLL();
                    String strLIZJ = c0xql2.LIZJ();
                    String strLIZ2 = c0xql2.LIZ();
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    SideBarCaptionManager.Companion.LIZIZ(context, strLJFF, zLJ, zLIZLLL, strLIZJ, "", strLIZ2, "");
                }

                @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                public final void onResult(int i) {
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("showBubble result:");
                    sb.append(i);
                    sb.append(", bizId:");
                    sb.append(c0xql.LIZ());
                    c1bqx.LIZLLL("HomeSideBarEntryComponent", StringBuilderCache.release(sb));
                    if (i == 0) {
                        Lazy lazy = SideBarEntryLocalDataManager.LIZ;
                        SideBarEntryLocalDataManager.LIZ().storeLong("bubble_version", c0xql.LJIIIIZZ());
                    }
                }
            }, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        CombineCellComponent combineCellComponent = (CombineCellComponent) aLambdaS545S0200000_20.l1;
        Map<String, Object> mapLIZ = ((C0XHP) aLambdaS545S0200000_20.l0).LIZ();
        combineCellComponent.getClass();
        if (mapLIZ != null && !mapLIZ.isEmpty()) {
            try {
                return (C829490WZc) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(mapLIZ), C829490WZc.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.com3.mor.com188", "realParseCellData", "java/lang/Exception", ProfileManager.VERSION);
                C1BQX.LIZIZ.LIZ("CombineCellComponent", "error: " + e);
                return null;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        CombineCellComponent combineCellComponent = (CombineCellComponent) aLambdaS545S0200000_20.l1;
        if (combineCellComponent.T) {
            combineCellComponent.u.LJIIL(new C827090WPw((List) aLambdaS545S0200000_20.l0, false));
            CombineCellComponent combineCellComponent2 = (CombineCellComponent) aLambdaS545S0200000_20.l1;
            if (combineCellComponent2.U && combineCellComponent2.S && !combineCellComponent2.f12676J) {
                combineCellComponent2.u.LJIIIIZZ(new C827090WPw((List) aLambdaS545S0200000_20.l0, false));
            }
            ((CombineCellComponent) aLambdaS545S0200000_20.l1).U = false;
        }
        ((CombineCellComponent) aLambdaS545S0200000_20.l1).LJJJLIIL(new C827090WPw((List) aLambdaS545S0200000_20.l0, true), new ALambdaS545S0200000_20((CombineCellComponent) aLambdaS545S0200000_20.l1, (CombineCellComponent) aLambdaS545S0200000_20.l0, (List<String>) 95));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        Object objCreateFailure;
        DuxComponent duxComponentLIZIZ = ((AbsTokenHolder) aLambdaS545S0200000_20.l1).LIZIZ();
        Gson gson = C809630Vig.LIZ;
        Intrinsics.checkNotNullParameter(duxComponentLIZIZ, "<this>");
        JsonObject second = C849450XDw.LIZIZ.LJII(duxComponentLIZIZ.getId()).getSecond();
        if (second == null) {
            return ((AbsTokenHolder) aLambdaS545S0200000_20.l1).LIZJ();
        }
        Map mapLIZJ = ((AbsTokenHolder) aLambdaS545S0200000_20.l1).LIZJ();
        Class cls = (Class) aLambdaS545S0200000_20.l0;
        ArrayList arrayList = new ArrayList(mapLIZJ.size());
        for (Map.Entry entry : mapLIZJ.entrySet()) {
            FontModeToken fontModeToken = (FontModeToken) entry.getKey();
            InterfaceC840120Wql interfaceC840120Wql = (InterfaceC840120Wql) entry.getValue();
            Object obj = null;
            try {
                JsonObject asJsonObject = second.getAsJsonObject(fontModeToken.getValue());
                if (asJsonObject == null) {
                    objCreateFailure = null;
                } else {
                    objCreateFailure = (InterfaceC840120Wql) C809630Vig.LIZ.fromJson((JsonElement) asJsonObject, cls);
                }
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.du.tok2.AbsTokenHolder$realTokenMap$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                kotlin.Result.m1866constructorimpl(objCreateFailure);
            }
            if (!kotlin.Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            arrayList.add(TuplesKt.to(fontModeToken, interfaceC840120Wql.LIZ((InterfaceC840120Wql) obj)));
        }
        return MapsKt__MapsKt.toMap(arrayList);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0WwH] */
    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        PlayEndTipItem playEndTipItem = (PlayEndTipItem) aLambdaS545S0200000_20.l1;
        final FragmentActivity fragmentActivityActivity = ((QContext) aLambdaS545S0200000_20.l0).activity();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final PlayEndTipItem playEndTipItem2 = (PlayEndTipItem) aLambdaS545S0200000_20.l1;
        final ?? r4 = new View.OnClickListener() { // from class: X.0WwH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC843540WwH.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC843540WwH viewOnClickListenerC843540WwH, View view) {
                String simpleName;
                InterfaceC843780Wwf interfaceC843780WwfLIZJ = playEndTipItem2.LIZJ();
                if (interfaceC843780WwfLIZJ != null) {
                    interfaceC843780WwfLIZJ.setLoop(true);
                }
                playEndTipItem2.LIZIZ().kl1(TipType.PLAY_NEXT);
                playEndTipItem2.LJFF = true;
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC843540WwH.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.tip.it.PlayEndTipItem$ClickPlayNextTip", "com_bytedance_ies_ugc_aweme_classroom_course_video_tips_item_PlayEndTipItem$ClickPlayNextTip_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        playEndTipItem.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("即将播放下一课时", new AbsoluteSizeSpan(iRoundToInt), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f060096))));
        spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("  |  ", new AbsoluteSizeSpan(iRoundToInt2), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f06009d))));
        spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("取消", new AbsoluteSizeSpan(iRoundToInt2), new StyleSpan(1), new ClickableSpan() { // from class: X.0Lup
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                r4.onClick(widget);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.ConstTextInverse));
                ds.setUnderlineText(false);
            }
        }));
        return SpannedString.valueOf(spannableStringBuilder);
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0Ww0] */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        PlayStartTipItem playStartTipItem = (PlayStartTipItem) aLambdaS545S0200000_20.l1;
        final FragmentActivity fragmentActivityActivity = ((QContext) aLambdaS545S0200000_20.l0).activity();
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 14, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        final PlayStartTipItem playStartTipItem2 = (PlayStartTipItem) aLambdaS545S0200000_20.l1;
        final ?? r4 = new View.OnClickListener() { // from class: X.0Ww0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC843370Ww0.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC843370Ww0 viewOnClickListenerC843370Ww0, View view) {
                String simpleName;
                playStartTipItem2.LIZIZ().jl1();
                InterfaceC843780Wwf interfaceC843780WwfLIZJ = playStartTipItem2.LIZJ();
                if (interfaceC843780WwfLIZJ != null) {
                    interfaceC843780WwfLIZJ.seek(0.0f);
                }
                InterfaceC843780Wwf interfaceC843780WwfLIZJ2 = playStartTipItem2.LIZJ();
                if (interfaceC843780WwfLIZJ2 != null) {
                    interfaceC843780WwfLIZJ2.resume();
                }
                C844120WxD.LIZIZ(((C843710WwY) playStartTipItem2.LIZLLL.getValue()).Zk1(), true);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC843370Ww0.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.tip.it.PlayStartTipItem$ClickContinuePlayTip", "com_bytedance_ies_ugc_aweme_classroom_course_video_tips_item_PlayStartTipItem$ClickContinuePlayTip_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        };
        playStartTipItem.getClass();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("已定位到上次播放位置", new AbsoluteSizeSpan(iRoundToInt), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f060096))));
        spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("  |  ", new AbsoluteSizeSpan(iRoundToInt2), new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.__res_0x7f06009d))));
        spannableStringBuilder.append((CharSequence) AbstractC843550WwI.LIZ("从头播放", new AbsoluteSizeSpan(iRoundToInt2), new StyleSpan(1), new ClickableSpan() { // from class: X.0Luq
            @Override // android.text.style.ClickableSpan
            public final void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                r4.onClick(widget);
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityActivity, R.color.ConstTextInverse));
                ds.setUnderlineText(false);
            }
        }));
        return SpannedString.valueOf(spannableStringBuilder);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        SplashAdLeftSlideView splashAdLeftSlideView = (SplashAdLeftSlideView) aLambdaS545S0200000_20.l1;
        valueAnimatorOfFloat.setDuration(400L);
        valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS205S0100000_20(splashAdLeftSlideView, 34));
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, -C2198208cb.LIZIZ((Context) aLambdaS545S0200000_20.l0, 16.0f));
        SplashAdLeftSlideView splashAdLeftSlideView2 = (SplashAdLeftSlideView) aLambdaS545S0200000_20.l1;
        valueAnimatorOfFloat2.setDuration(900L);
        valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.4f, 0.0f, 0.2f, 1.0f));
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS205S0100000_20(splashAdLeftSlideView2, 35));
        AnimatorSet animatorSet = new AnimatorSet();
        final SplashAdLeftSlideView splashAdLeftSlideView3 = (SplashAdLeftSlideView) aLambdaS545S0200000_20.l1;
        animatorSet.setStartDelay(500L);
        animatorSet.play(valueAnimatorOfFloat).with(valueAnimatorOfFloat2);
        TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0X6c
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                super.onAnimationStart(animator);
                splashAdLeftSlideView3.c.setAlpha(0.0f);
                splashAdLeftSlideView3.c.setVisibility(0);
            }
        });
        return animatorSet;
    }

    public static final Object invoke$3(ALambdaS545S0200000_20 aLambdaS545S0200000_20) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Class<?> cls = ((AppWindows) aLambdaS545S0200000_20.l1).LIZ;
        Unit unit = null;
        if (cls == null) {
            Intrinsics.throwUninitializedPropertyAccessException("classWindowManagerGlobal");
            cls = null;
        }
        Field declaredField = cls.getDeclaredField("mRoots");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(aLambdaS545S0200000_20.l0);
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
        List list = (List) obj;
        try {
            final AppWindows appWindows = (AppWindows) aLambdaS545S0200000_20.l1;
            ArrayList<Object> arrayList = new ArrayList<Object>() { // from class: com.bytedance.android.hook.window.AppWindows$hookViewRootsOfWMG$block$1$replacedViewRoots$1
                public /* bridge */ int getSize() {
                    return super.size();
                }

                @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
                public final /* bridge */ int size() {
                    return getSize();
                }

                @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
                public final /* bridge */ Object remove(int i) {
                    return removeAt(i);
                }

                @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
                public boolean remove(Object obj2) {
                    if (obj2 == null) {
                        return false;
                    }
                    appWindows.LJ(obj2);
                    InterfaceC833560WgB interfaceC833560WgB = appWindows.LJII;
                    if (interfaceC833560WgB != null) {
                        interfaceC833560WgB.LIZ(obj2);
                    }
                    return super.remove(obj2);
                }

                @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
                public boolean add(Object element) {
                    Intrinsics.checkNotNullParameter(element, "element");
                    AppWindows appWindows2 = appWindows;
                    appWindows2.getClass();
                    appWindows2.LIZJ.put(Integer.valueOf(element.hashCode()), new WeakReference<>(element));
                    InterfaceC833560WgB interfaceC833560WgB = appWindows.LJII;
                    if (interfaceC833560WgB != null) {
                        interfaceC833560WgB.LIZLLL(element);
                    }
                    return super.add(element);
                }

                public Object removeAt(int i) {
                    AppWindows appWindows2 = appWindows;
                    Object obj2 = get(i);
                    Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                    appWindows2.LJ(obj2);
                    InterfaceC833560WgB interfaceC833560WgB = appWindows.LJII;
                    if (interfaceC833560WgB != null) {
                        Object obj3 = get(i);
                        Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                        interfaceC833560WgB.LIZ(obj3);
                    }
                    Object objRemove = super.remove(i);
                    Intrinsics.checkNotNullExpressionValue(objRemove, "removeAt(...)");
                    return objRemove;
                }

                @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
                public void add(int i, Object element) {
                    Intrinsics.checkNotNullParameter(element, "element");
                    AppWindows appWindows2 = appWindows;
                    appWindows2.getClass();
                    appWindows2.LIZJ.put(Integer.valueOf(element.hashCode()), new WeakReference<>(element));
                    InterfaceC833560WgB interfaceC833560WgB = appWindows.LJII;
                    if (interfaceC833560WgB != null) {
                        interfaceC833560WgB.LIZIZ(i, element);
                    }
                    super.add(i, element);
                }
            };
            arrayList.addAll(list);
            declaredField.set(aLambdaS545S0200000_20.l0, arrayList);
            AppWindows appWindows2 = (AppWindows) aLambdaS545S0200000_20.l1;
            Iterator<Object> it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                appWindows2.LIZJ.put(Integer.valueOf(next.hashCode()), new WeakReference<>(next));
                InterfaceC833560WgB interfaceC833560WgB = appWindows2.LJII;
                if (interfaceC833560WgB != null) {
                    interfaceC833560WgB.LIZLLL(next);
                }
            }
            unit = Unit.INSTANCE;
            return unit;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.AppWindows$hookViewRootsOfWMG$block$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            AppWindows appWindows3 = (AppWindows) aLambdaS545S0200000_20.l1;
            for (Object obj2 : list) {
                appWindows3.LIZJ.put(Integer.valueOf(obj2.hashCode()), new WeakReference<>(obj2));
            }
            if (th.getMessage() != null) {
                return 0;
            }
            return unit;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$47(kotlin.jvm.internal.ALambdaS545S0200000_20 r7) {
        /*
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight r0 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight) r0
            android.app.Activity r4 = r0.getActivity()
            boolean r0 = r4 instanceof androidx.fragment.app.FragmentActivity
            r1 = 0
            if (r0 == 0) goto L85
            androidx.fragment.app.FragmentActivity r4 = (androidx.fragment.app.FragmentActivity) r4
            if (r4 == 0) goto L85
            com.bytedance.dux.sheet.DuxActionSheet$DuxActionSheetBuilder r5 = new com.bytedance.dux.sheet.DuxActionSheet$DuxActionSheetBuilder
            r5.<init>()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r6 = r0.getCurUserId()
            if (r6 == 0) goto L57
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r0
            java.lang.String r0 = r0.getUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L44
            java.lang.Object r0 = r7.l1
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight r0 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight) r0
            X.0X32 r0 = r0.m2()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.i
            if (r0 == 0) goto L3e
            java.lang.String r1 = r0.getAuthorUid()
        L3e:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r1)
            if (r0 == 0) goto L57
        L44:
            kotlin.jvm.internal.ALambdaS339S0300000_20 r3 = new kotlin.jvm.internal.ALambdaS339S0300000_20
            java.lang.Object r2 = r7.l1
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight r2 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight) r2
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r1 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r1
            r0 = 1
            r3.<init>(r2, r4, r1, r0)
            java.lang.String r0 = "删除"
            r5.addHighlightAction(r0, r3)
        L57:
            java.lang.Object r0 = r7.l0
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r0
            java.lang.String r0 = r0.getUserId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 != 0) goto L78
            kotlin.jvm.internal.ALambdaS339S0300000_20 r3 = new kotlin.jvm.internal.ALambdaS339S0300000_20
            java.lang.Object r2 = r7.l1
            com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight r2 = (com.ss.android.ugc.aweme.feed.danmaku.ui.DanmakuListItemViewHolderLight) r2
            java.lang.Object r1 = r7.l0
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r1 = (com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct) r1
            r0 = 2
            r3.<init>(r2, r4, r1, r0)
            java.lang.String r0 = "举报"
            r5.addHighlightAction(r0, r3)
        L78:
            com.bytedance.dux.sheet.DuxActionSheet r2 = r5.build()
            androidx.fragment.app.FragmentManager r1 = r4.getSupportFragmentManager()
            java.lang.String r0 = "DanmakuListItemViewHolderLight"
            r2.show(r1, r0)
        L85:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS545S0200000_20.invoke$47(kotlin.jvm.internal.ALambdaS545S0200000_20):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        IPrivacyDialogBusinessCodeService iPrivacyDialogBusinessCodeServiceLIZIZ;
        PrivacyDialogManager privacyDialogManager = PrivacyDialogManager.LIZ;
        if (!PrivacyDialogManager.LJII()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("privacy dialog do not show,activity:");
            sb.append(((Activity) aLambdaS545S0200000_20.l1).getClass().getName());
            sb.append(",reason: not enable");
            ALog.i("PrivacyDialogNewManager", StringBuilderCache.release(sb));
            return null;
        }
        if (!PrivacyDialogManageUtil.LIZ.getBoolean("shouldShowPrivacyPolicyDialog", true)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("privacy dialog do not show,activity:");
            sb2.append(((Activity) aLambdaS545S0200000_20.l1).getClass().getName());
            sb2.append(",reason: has agree");
            ALog.i("PrivacyDialogNewManager", StringBuilderCache.release(sb2));
            return null;
        }
        if (!PrivacyDialogManager.LIZLLL) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPrivacyDialogBusinessCodeService.class, false);
            if (serviceFromMap != null) {
                iPrivacyDialogBusinessCodeServiceLIZIZ = (IPrivacyDialogBusinessCodeService) serviceFromMap;
            } else {
                iPrivacyDialogBusinessCodeServiceLIZIZ = PrivacyDialogBusinessCodeService.LIZIZ();
            }
            iPrivacyDialogBusinessCodeServiceLIZIZ.LIZ();
            PrivacyDialogManager.LIZLLL = true;
            ALog.i("PrivacyDialogNewManager", "privacy dialog has init");
        }
        String strValueOf = String.valueOf(System.identityHashCode((Activity) aLambdaS545S0200000_20.l1));
        PrivacyPolicyDialogNew privacyPolicyDialogNew = PrivacyDialogManager.LIZIZ.get(strValueOf);
        if (privacyPolicyDialogNew != null && privacyPolicyDialogNew.isShowing()) {
            Activity mContext = privacyPolicyDialogNew.getMContext();
            Intrinsics.checkNotNull(mContext);
            if (!mContext.isFinishing()) {
                Activity mContext2 = privacyPolicyDialogNew.getMContext();
                Intrinsics.checkNotNull(mContext2);
                if (!mContext2.isDestroyed()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("privacy dialog do not show,activity:");
                    sb3.append(((Activity) aLambdaS545S0200000_20.l1).getClass().getName());
                    sb3.append(",reason: is showing");
                    ALog.i("PrivacyDialogNewManager", StringBuilderCache.release(sb3));
                    return null;
                }
            }
        }
        C824620WGj c824620WGj = PrivacyPolicyDialogNew.Companion;
        Activity context = (Activity) aLambdaS545S0200000_20.l1;
        c824620WGj.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        PrivacyPolicyDialogNew privacyPolicyDialogNew2 = new PrivacyPolicyDialogNew(context);
        PrivacyDialogManager.LIZIZ.put(strValueOf, privacyPolicyDialogNew2);
        PrivacyDialogManager.LJIJI((InterfaceC833600WgF) aLambdaS545S0200000_20.l0, privacyPolicyDialogNew2);
        Activity context2 = (Activity) aLambdaS545S0200000_20.l1;
        synchronized (privacyDialogManager) {
            Intrinsics.checkNotNullParameter(context2, "context");
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("show privacy dialog,activity:");
        sb4.append(((Activity) aLambdaS545S0200000_20.l1).getClass().getName());
        ALog.i("PrivacyDialogNewManager", StringBuilderCache.release(sb4));
        new WeakReference(privacyPolicyDialogNew2);
        new WeakReference(privacyPolicyDialogNew2.getMContext());
        Intrinsics.checkNotNull(privacyPolicyDialogNew2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(privacyPolicyDialogNew2);
        return privacyPolicyDialogNew2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS545S0200000_20 aLambdaS545S0200000_20) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final LunaMusicDetailHeadMainMusicView lunaMusicDetailHeadMainMusicView = (LunaMusicDetailHeadMainMusicView) aLambdaS545S0200000_20.l1;
        C318990CVq c318990CVq = lunaMusicDetailHeadMainMusicView.F;
        if (c318990CVq != null) {
            C2226908hE c2226908hELJII = lunaMusicDetailHeadMainMusicView.LJII((Music) aLambdaS545S0200000_20.l0);
            if (MusicDetailPageStyleOptimized.LIZ() && lunaMusicDetailHeadMainMusicView.E) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(c2226908hELJII);
                lightenImageRequestBuilderLoad.bitmapConfig(Bitmap.Config.ARGB_8888);
                lightenImageRequestBuilderLoad.with(UGFileUtilsKt.getContext());
                lightenImageRequestBuilderLoad.loadBitmap(new DummyImageLoadListener() { // from class: X.0Wlk
                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onFailed(Throwable th) {
                    }

                    @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                    public final void onCompleted(Bitmap bitmap) {
                        Bitmap bitmapLIZIZ;
                        SmartImageView smartImageView;
                        if (bitmap == null) {
                            return;
                        }
                        float f = 186;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), true);
                        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                        Paint paint = new Paint();
                        paint.setColor(-1);
                        paint.setAlpha(178);
                        new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap).drawRect(0.0f, 0.0f, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getWidth(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.getHeight(), paint);
                        Bitmap bitmapLIZIZ2 = C2293861Ejl.LIZIZ(25, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                        if (bitmapLIZIZ2 != null && (bitmapLIZIZ = C2293861Ejl.LIZIZ(21, bitmapLIZIZ2)) != null && (smartImageView = lunaMusicDetailHeadMainMusicView.i) != null) {
                            smartImageView.setImageBitmap(C2293861Ejl.LIZLLL(bitmapLIZIZ));
                        }
                    }
                });
            }
            Integer num = c318990CVq.LIZ;
            if (num != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(lunaMusicDetailHeadMainMusicView.a.getWindow()), android.R.id.content), R.id._0vq_res_0x7f0aaee1)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                Drawable drawable = ResourcesCompat.getDrawable(lunaMusicDetailHeadMainMusicView.a.getResources(), R.drawable.__res_0x7f084955, null);
                if (drawable != null) {
                    int intrinsicWidth = drawable.getIntrinsicWidth();
                    int intrinsicHeight = drawable.getIntrinsicHeight();
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, intrinsicHeight, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
                    drawable.draw(canvas);
                    LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 104.0f, 268.0f, num.intValue(), 872415231, Shader.TileMode.CLAMP);
                    Paint paint = new Paint();
                    paint.setShader(linearGradient);
                    paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
                    paint.setAntiAlias(true);
                    canvas.drawRect(0.0f, 0.0f, intrinsicWidth, intrinsicHeight, paint);
                    Bitmap bitmapLIZIZ = C2293861Ejl.LIZIZ(25, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    if (bitmapLIZIZ != null) {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = bitmapLIZIZ;
                    }
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(new BitmapDrawable(lunaMusicDetailHeadMainMusicView.a.getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
                    ImmersionBar immersionBarWith = ImmersionBar.with(lunaMusicDetailHeadMainMusicView.a);
                    immersionBarWith.transparentStatusBar();
                    immersionBarWith.statusBarDarkFont(true);
                    immersionBarWith.init();
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(lunaMusicDetailHeadMainMusicView.a.getWindow()), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(lunaMusicDetailHeadMainMusicView.a.getWindow())) | 8192);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) | 1024);
                }
            }
            Integer num2 = c318990CVq.LIZIZ;
            Integer num3 = c318990CVq.LIZJ;
            if (num2 != null) {
                num2.intValue();
                if (lunaMusicDetailHeadMainMusicView.j != null) {
                    GradientDrawable gradientDrawable = new GradientDrawable();
                    gradientDrawable.setShape(1);
                    gradientDrawable.setColor(num2.intValue());
                    gradientDrawable.setAlpha(25);
                    if (num3 != null) {
                        num3.intValue();
                        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), Color.argb(25, Color.red(num3.intValue()), Color.green(num3.intValue()), Color.blue(num3.intValue())));
                    }
                    DuxImageView duxImageView = lunaMusicDetailHeadMainMusicView.j;
                    if (duxImageView != null) {
                        duxImageView.setBackground(gradientDrawable);
                    }
                }
            }
            final float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            SmartImageView smartImageView = lunaMusicDetailHeadMainMusicView.h;
            if (smartImageView != null) {
                TimonTransmit.android_view_View_post(smartImageView, new Runnable() { // from class: X.04Fc
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SmartImageView smartImageView2 = lunaMusicDetailHeadMainMusicView.h;
                        if (smartImageView2 != null && smartImageView2.getWidth() != 0 && smartImageView2.getHeight() != 0) {
                            float width = smartImageView2.getWidth();
                            float height = smartImageView2.getHeight();
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(smartImageView2.getWidth(), smartImageView2.getHeight(), Bitmap.Config.ARGB_8888);
                            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                            Canvas canvas2 = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                            Drawable drawable2 = smartImageView2.getDrawable();
                            if (drawable2 != null) {
                                drawable2.draw(canvas2);
                            }
                            Paint paint2 = new Paint();
                            paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33FFFFFF"));
                            paint2.setStyle(Paint.Style.STROKE);
                            paint2.setStrokeWidth(fRoundToInt);
                            paint2.setAntiAlias(true);
                            float f = 2;
                            canvas2.drawCircle(width / f, height / f, (Math.min(width, height) / f) - (fRoundToInt / f), paint2);
                            smartImageView2.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2);
                        }
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static void lambda$semisugar$invoke$lambda$1$lambda$0$0$5(SplashAdLeftSlideView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LinearLayout linearLayout = this$0.c;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        linearLayout.setAlpha(((Float) animatedValue).floatValue());
    }

    public static void lambda$semisugar$invoke$lambda$3$lambda$2$0$6(SplashAdLeftSlideView this$0, ValueAnimator valueAnimator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        LinearLayout linearLayout = this$0.c;
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        linearLayout.setTranslationX(((Float) animatedValue).floatValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(View view, C852040XNv c852040XNv, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l1 = c852040XNv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(C112J c112j, C856470Xc2 c856470Xc2, int i) {
        super(0);
        this.$t = i;
        this.l0 = c112j;
        this.l1 = c856470Xc2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, NormalAdButton normalAdButton, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = normalAdButton;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(C0XQL c0xql, HomeSideBarEntryComponent homeSideBarEntryComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = c0xql;
        this.l1 = homeSideBarEntryComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(Context context, EmojiTitleBar emojiTitleBar, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = emojiTitleBar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(InterfaceC856530Xc8 interfaceC856530Xc8, C856210Xbc c856210Xbc, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC856530Xc8;
        this.l1 = c856210Xbc;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(MensaContext mensaContext, C19SJ c19sj, int i) {
        super(0);
        this.$t = i;
        this.l0 = mensaContext;
        this.l1 = c19sj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS545S0200000_20(IDanmakuView iDanmakuView, DanmakuMaskCompat danmakuMaskCompat, int i) {
        super(0);
        this.$t = i;
        this.l0 = iDanmakuView;
        this.l1 = danmakuMaskCompat;
    }
}
