package kotlin.jvm.internal;

import X.AbstractC1022410cbU;
import X.AbstractViewOnClickListenerC1395280mIt;
import X.AnonymousClass0851;
import X.C037O;
import X.C0E62;
import X.C0E66;
import X.C0E69;
import X.C0GU1;
import X.C1375530ln2;
import X.C1413040mlX;
import X.C1766590vxm;
import X.C19785312Mm;
import X.C1BTG;
import X.C1BVU;
import X.C1BW5;
import X.C1F25;
import X.C1F26;
import X.C1FBX;
import X.C1FGE;
import X.C1FSV;
import X.C1FYU;
import X.C2207811BMi;
import X.C2301781EwX;
import X.C2307581FEb;
import X.C2307681FEl;
import X.C2317371Fga;
import X.C2324581FsD;
import X.C2324591FsE;
import X.C2324601FsF;
import X.C2324771FsW;
import X.C359060Dvh;
import X.C363060E5d;
import X.C744200T1b;
import X.C853280XSp;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1790950wb4;
import X.InterfaceC2306861FBh;
import X.InterfaceC737660Spt;
import Y.ACListenerS568S0100000_50;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.android.bst.api.BaseBstModel;
import com.bytedance.android.bst.api.p004const.EventType;
import com.bytedance.android.bst.impl.BstServiceImpl;
import com.bytedance.android.bst.impl.alogemit.ParamsMergeStrategy;
import com.bytedance.android.bst.impl.click.BSTClickManager;
import com.bytedance.android.bst.impl.config.SettingsManager;
import com.bytedance.android.bst.impl.utils.UtilsKt;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItem;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.ec.yata.chain.event.EventState;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.event.core.YataEventCenterV1;
import com.bytedance.android.live.base.model.NameValuePair;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectBaseContext;
import com.bytedance.android.live.effect.utils.EffectNetworkAPIForSaas;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.foundation.IHostNetwork;
import com.bytedance.android.livesdk.config.LiveConfigSettingKeys;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.model.HttpResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.util.UrlUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Retrofit;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.cache.AbsLocalCache;
import com.ss.android.ugc.aweme.cache.LocalUrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.commerce.sdk.aiassistant.BehaviorAIDelegate;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.editSticker.downloader.persistence.PrioritySerialTaskScheduler;
import com.ss.android.ugc.aweme.effectplatform.EffectPlatformExtension;
import com.ss.android.ugc.aweme.homepage.tab.bottom.MPFBottomTabComponent;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.tab.top.MFTopTabComponent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.assistpanel.AssistantPanel;
import com.ss.android.ugc.aweme.services.effectplatform.EffectPlatformBuilder;
import com.ss.android.ugc.aweme.services.external.ability.IAVEffectService;
import com.ss.android.ugc.aweme.setting.EnableVoiceClone;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleDialogFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditDataDelegate;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.bean.CacheDeleteReason;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.EffectConfiguration;
import com.ss.android.ugc.effectmanager.common.EffectRequest;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryResponse;
import com.ss.android.ugc.effectmanager.knadapt.InputStreamByteRead;
import com.ss.android.ugc.effectmanager.link.model.host.Host;
import com.ss.android.ugc.gamora.editor.sticker.read.ReadTextEffectScene;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter;
import dmt.av.video.loader.TELibraryLoaderManager;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes47.dex */
public class ALambdaS323S0300000_50 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(AbstractC1022410cbU abstractC1022410cbU, InterfaceC1005100c9Z interfaceC1005100c9Z, InterfaceC1790950wb4 interfaceC1790950wb4, int i) {
        super(0);
        this.$t = i;
        this.l0 = abstractC1022410cbU;
        this.l2 = interfaceC1005100c9Z;
        this.l1 = interfaceC1790950wb4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(C2324591FsE c2324591FsE, C2324601FsF c2324601FsF, C2324581FsD c2324581FsD, int i) {
        super(0);
        this.$t = i;
        this.l0 = c2324591FsE;
        this.l1 = c2324601FsF;
        this.l2 = c2324581FsD;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS323S0300000_50(BehaviorAIDelegate behaviorAIDelegate, BehaviorAIDelegate behaviorAIDelegate2, Ref.ObjectRef<C2301781EwX> objectRef, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = behaviorAIDelegate;
        this.l1 = behaviorAIDelegate2;
        this.l0 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(MPFBottomTabComponent mPFBottomTabComponent, C2307681FEl c2307681FEl, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.l2 = mPFBottomTabComponent;
        this.l1 = c2307681FEl;
        this.l0 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(AssistantPanel assistantPanel, View view, C1FYU c1fyu, int i) {
        super(0);
        this.$t = i;
        this.l2 = assistantPanel;
        this.l1 = view;
        this.l0 = c1fyu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS323S0300000_50(IAVEffectService.IAVEffectReadyCallback iAVEffectReadyCallback, IAVEffectService.IAVEffectReadyCallback<C0GU1> iAVEffectReadyCallback2, Context context, Function1<? super EffectPlatformBuilder, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = iAVEffectReadyCallback;
        this.l1 = iAVEffectReadyCallback2;
        this.l2 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS323S0300000_50(Collection collection, Collection<LocalUrlModel> collection2, AbsLocalCache absLocalCache, CacheDeleteReason cacheDeleteReason) {
        super(0);
        this.$t = cacheDeleteReason;
        this.l0 = collection;
        this.l2 = collection2;
        this.l1 = absLocalCache;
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
            default:
                return null;
        }
    }

    public static final Object invoke$7(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        return Boolean.valueOf(((PrioritySerialTaskScheduler) aLambdaS323S0300000_50.l2).LIZLLL().remove(aLambdaS323S0300000_50.l1, (C1FSV) aLambdaS323S0300000_50.l0));
    }

    public static final Object invoke$9(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        return new C1FBX((AbstractC1022410cbU) aLambdaS323S0300000_50.l0, (InterfaceC1005100c9Z) aLambdaS323S0300000_50.l2, (InterfaceC1790950wb4) aLambdaS323S0300000_50.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        Map<String, Object> map;
        C2307581FEb c2307581FEb = ((MPFBottomTabComponent) aLambdaS323S0300000_50.l2).A;
        if (c2307581FEb != null) {
            c2307581FEb.LJIIIZ(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZ);
        }
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        C2307681FEl c2307681FEl = (C2307681FEl) aLambdaS323S0300000_50.l1;
        String str = c2307681FEl.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c2307681FEl.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        String str4 = c2307681FEl.LIZJ;
        C853280XSp c853280XSp = (C853280XSp) aLambdaS323S0300000_50.l0;
        if (c853280XSp != null) {
            map = c853280XSp.LIZ;
        } else {
            map = null;
        }
        HomepageGuideComponentMobHelper.LIZLLL(str, str2, "deformation_lottie", str4, null, null, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        C2324771FsW c2324771FsW = new C2324771FsW(true);
        c2324771FsW.LIZLLL = ((C2324591FsE) aLambdaS323S0300000_50.l0).LJIIL;
        ShoppingGuideViewModel shoppingGuideViewModel = ((C2324601FsF) aLambdaS323S0300000_50.l1).LIZ;
        ((C2324581FsD) aLambdaS323S0300000_50.l2).itemView.getContext();
        c2324771FsW.LIZJ(shoppingGuideViewModel, null, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        C1766590vxm c1766590vxm = TELibraryLoaderManager.LJFF;
        Application application = C2317371Fga.LIZ;
        Intrinsics.checkNotNullExpressionValue(application, "application");
        c1766590vxm.LIZ(application).LIZ();
        ((IAVEffectService.IAVEffectReadyCallback) aLambdaS323S0300000_50.l0).finish(EffectPlatformExtension.LIZIZ((Context) aLambdaS323S0300000_50.l1, true, new ALambdaS913S0100000_29((Function1) aLambdaS323S0300000_50.l2, (Function1<? super EffectPlatformBuilder, Unit>) 301)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        BtmItem btmItemBuild = ((BtmItemBuilder) aLambdaS323S0300000_50.l0).build();
        BSTClickManager bSTClickManager = ((BstServiceImpl) aLambdaS323S0300000_50.l2).clickManager;
        BaseBstModel baseBstModel = (BaseBstModel) aLambdaS323S0300000_50.l1;
        bSTClickManager.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("btm_id", BtmSDK.INSTANCE.createBtmId(btmItemBuild));
        bSTClickManager.LIZIZ.LIZ.LIZIZ(C1F25.LIZ(EventType.INSTANCE.getCLICK(), UtilsKt.LIZ(), new C1F26(btmItemBuild.getBtm(), baseBstModel, SettingsManager.LIZIZ(baseBstModel)), ParamsMergeStrategy.EXTRA_INNER_BASE, linkedHashMap, new HashMap(), null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        EventState eventState;
        List<C363060E5d> listLJ;
        C0E66 c0e66LJIIL;
        C359060Dvh c359060DvhLJIIIIZZ;
        YaTaLog yaTaLog = YaTaLog.INSTANCE;
        ALambdaS881S0100000_50 aLambdaS881S0100000_50 = new ALambdaS881S0100000_50(aLambdaS323S0300000_50, 56);
        yaTaLog.getClass();
        YaTaLog.LJI("EventCenter", aLambdaS881S0100000_50);
        C0E66 c0e66LJIIL2 = ((C0E62) aLambdaS323S0300000_50.l1).LJIIL();
        if (c0e66LJIIL2 != null && (eventState = c0e66LJIIL2.LIZ) != null) {
            int i = C0E69.LIZ[eventState.ordinal()];
            if (i != 1) {
                if (i == 2 && (c359060DvhLJIIIIZZ = ((C363060E5d) aLambdaS323S0300000_50.l0).LJIIIIZZ()) != null) {
                    listLJ = c359060DvhLJIIIIZZ.LIZ();
                    if (listLJ != null && !listLJ.isEmpty() && ((c0e66LJIIL = ((C0E62) aLambdaS323S0300000_50.l1).LJIIL()) == null || !c0e66LJIIL.LIZIZ)) {
                        ((YataEventCenterV1) aLambdaS323S0300000_50.l2).LJIIL((C0E62) aLambdaS323S0300000_50.l1, listLJ);
                    }
                }
            } else {
                C359060Dvh c359060DvhLJIIIIZZ2 = ((C363060E5d) aLambdaS323S0300000_50.l0).LJIIIIZZ();
                if (c359060DvhLJIIIIZZ2 != null) {
                    listLJ = c359060DvhLJIIIIZZ2.LJ();
                    if (listLJ != null) {
                        ((YataEventCenterV1) aLambdaS323S0300000_50.l2).LJIIL((C0E62) aLambdaS323S0300000_50.l1, listLJ);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        ((AssistantPanel) aLambdaS323S0300000_50.l2).addView((View) aLambdaS323S0300000_50.l1);
        if (((C1FYU) aLambdaS323S0300000_50.l0).getUiConfig().LIZIZ != null) {
            final AssistantPanel assistantPanel = (AssistantPanel) aLambdaS323S0300000_50.l2;
            final C1FYU c1fyu = (C1FYU) aLambdaS323S0300000_50.l0;
            assistantPanel.getClass();
            final View viewLIZIZ = c1fyu.LIZIZ();
            final AnonymousClass0851 anonymousClass0851 = c1fyu.getUiConfig().LIZIZ;
            Intrinsics.checkNotNull(anonymousClass0851);
            viewLIZIZ.measure(View.MeasureSpec.makeMeasureSpec(assistantPanel.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(0, 0));
            final float f = 0.0f;
            AssistantPanel.LIZJ(viewLIZIZ, viewLIZIZ.getMeasuredHeight(), 0.0f, anonymousClass0851.LIZJ, new ALambdaS272S0300000_50(c1fyu, anonymousClass0851, viewLIZIZ, 14), new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.component.assistpanel.AssistantPanel$showPanelWithScrollAnim$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    viewLIZIZ.setTranslationY(f);
                    int iLJ = c1fyu.LJ() - anonymousClass0851.LIZIZ;
                    if (iLJ <= viewLIZIZ.getMeasuredHeight()) {
                        c1fyu.LIZLLL(iLJ - viewLIZIZ.getMeasuredHeight());
                    }
                    assistantPanel.onAnimationEnd();
                    return Unit.INSTANCE;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        Collection<LocalUrlModel> collection = (Collection) aLambdaS323S0300000_50.l0;
        AbsLocalCache absLocalCache = (AbsLocalCache) aLambdaS323S0300000_50.l2;
        CacheDeleteReason cacheDeleteReason = (CacheDeleteReason) aLambdaS323S0300000_50.l1;
        for (LocalUrlModel localUrlModel : collection) {
            if (absLocalCache.LJFF.add(localUrlModel.getId())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("removeFiles, filePath: ");
                sb.append(localUrlModel.getPath());
                AbsLocalCache.LJII(StringBuilderCache.release(sb));
                CreativeMonitorExperiment.LJII("tools_remove_local_personal_video_cache", new ALambdaS522S0200000_50(localUrlModel, cacheDeleteReason, 20));
                try {
                    Result.m1866constructorimpl(Boolean.valueOf(FileHelper.LJIJJ(localUrlModel.getPath())));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.AbsLocalCache$removeFiles$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                absLocalCache.LJFF.remove(localUrlModel.getId());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        Keva keva = ((BehaviorAIDelegate) aLambdaS323S0300000_50.l2).LJIJI;
        Intrinsics.checkNotNullParameter(keva, "keva");
        keva.storeBoolean("commerce_key_is_data_not_empty", true);
        if (((Ref.ObjectRef) aLambdaS323S0300000_50.l1).element != 0 && !((BehaviorAIDelegate) aLambdaS323S0300000_50.l2).LJIIIIZZ().isWorking()) {
            final BehaviorAIDelegate behaviorAIDelegate = (BehaviorAIDelegate) aLambdaS323S0300000_50.l2;
            TransmitHandler transmitHandler = behaviorAIDelegate.LJJIIZI;
            final Function0 function0 = (Function0) aLambdaS323S0300000_50.l0;
            final Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS323S0300000_50.l1;
            transmitHandler.postDelayed(new Runnable() { // from class: X.1Ft7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    function0.invoke();
                    behaviorAIDelegate.LIZIZ(objectRef.element);
                }
            }, 500L);
        }
        ((BehaviorAIDelegate) aLambdaS323S0300000_50.l2).LJIIJJI();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        C1BW5 c1bw5;
        C2207811BMi c2207811BMi = C2207811BMi.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation: ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZIZ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZJ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZLLL);
        c2207811BMi.LIZLLL("MPFBottomTabComponent", StringBuilderCache.release(sb));
        ViewParent viewParentLLILIL = ((MPFBottomTabComponent) aLambdaS323S0300000_50.l2).LLILIL(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZ);
        if ((viewParentLLILIL instanceof C1BW5) && (c1bw5 = (C1BW5) viewParentLLILIL) != null) {
            C2307681FEl c2307681FEl = (C2307681FEl) aLambdaS323S0300000_50.l1;
            c1bw5.LIZLLL(c2307681FEl, new ALambdaS575S0200000_50(c2307681FEl, (C853280XSp) aLambdaS323S0300000_50.l0, 36));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        Map<String, Object> map;
        C1BTG c1btg = C1BTG.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAnimation: ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZIZ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZJ);
        sb.append(", ");
        sb.append(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZLLL.LIZLLL);
        c1btg.LIZLLL("MFTopTabComponent", StringBuilderCache.release(sb));
        C1BVU c1bvuLLIILZL = ((MFTopTabComponent) aLambdaS323S0300000_50.l2).LLIILZL(((C2307681FEl) aLambdaS323S0300000_50.l1).LIZ);
        if (c1bvuLLIILZL != null) {
            C2307681FEl c2307681FEl = (C2307681FEl) aLambdaS323S0300000_50.l1;
            c1bvuLLIILZL.LIZLLL(c2307681FEl, new ALambdaS881S0100000_50(c2307681FEl, 211));
        }
        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
        C2307681FEl c2307681FEl2 = (C2307681FEl) aLambdaS323S0300000_50.l1;
        String str = c2307681FEl2.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = c2307681FEl2.LIZIZ;
        if (str3 != null) {
            str2 = str3;
        }
        String str4 = c2307681FEl2.LIZJ;
        C853280XSp c853280XSp = (C853280XSp) aLambdaS323S0300000_50.l0;
        if (c853280XSp != null) {
            map = c853280XSp.LIZ;
        } else {
            map = null;
        }
        HomepageGuideComponentMobHelper.LIZLLL(str, str2, "deformation_lottie", str4, null, null, map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        String hostEffectAccessKey;
        List<Host> listListOf;
        C1413040mlX c1413040mlX = new SSettingKey<C037O>() { // from class: X.0mlX
            {
                new C037O(true, true, CollectionsKt__CollectionsJVMKt.listOf("41931"), Boolean.TRUE);
                new C037O(true, true, CollectionsKt__CollectionsJVMKt.listOf("41931"), Boolean.TRUE);
            }
        };
        if (c1413040mlX.getValue().LIZ()) {
            List<Host> list = LiveEffectBaseContext.LJFF;
            hostEffectAccessKey = "142710f02c3a11e8b42429f14557854a";
        } else {
            hostEffectAccessKey = ((IHostContext) aLambdaS323S0300000_50.l2).getHostEffectAccessKey();
        }
        if (c1413040mlX.getValue().LIZIZ()) {
            listListOf = LiveEffectBaseContext.LJFF;
        } else {
            Uri.Builder builderScheme = new Uri.Builder().scheme("https");
            String hostDomain = ((IHostNetwork) ServiceManager.LJIIJ(IHostNetwork.class)).getHostDomain();
            Intrinsics.checkNotNullExpressionValue(hostDomain, "getHostDomain(...)");
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Host(builderScheme.authority((String) CollectionsKt___CollectionsKt.last(StringsKt__StringsKt.split$default((CharSequence) hostDomain, new String[]{"//"}, false, 0, 6, (Object) null))).path("open").build().toString()));
        }
        EffectConfiguration.Builder builder = (EffectConfiguration.Builder) aLambdaS323S0300000_50.l0;
        builder.accessKey(hostEffectAccessKey);
        builder.appID(String.valueOf(((IHostContext) aLambdaS323S0300000_50.l2).hostAppId()));
        builder.appLanguage("zh-Hans");
        String versionCode = ((IHostContext) aLambdaS323S0300000_50.l2).getVersionCode();
        versionCode.toString();
        builder.appVersion(versionCode);
        builder.sdkVersion(BuildConfig.VERSION_NAME);
        builder.channel("online");
        builder.region("CN");
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Context) aLambdaS323S0300000_50.l1);
        List<Host> list2 = LiveEffectBaseContext.LJFF;
        builder.effectDir(new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, "effect/"));
        builder.hosts(listListOf);
        builder.effectNetWorker(new C19785312Mm() { // from class: X.12Mn
            public final HashMap<String, Retrofit> LIZIZ = new HashMap<>();

            public final String LIZIZ(SsResponse<TypedInput> ssResponse) {
                if (Lists.notEmpty(ssResponse.headers())) {
                    for (Header header : ssResponse.headers()) {
                        if (StringsKt__StringsJVMKt.equals("x-tt-logid", header.getName(), true)) {
                            String value = header.getValue();
                            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                            return value;
                        }
                    }
                    return "";
                }
                return "";
            }

            /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final com.bytedance.retrofit2.Retrofit LIZJ(java.lang.String r11) {
                /*
                    r10 = this;
                    java.util.HashMap<java.lang.String, com.bytedance.retrofit2.Retrofit> r0 = r10.LIZIZ
                    java.lang.Object r1 = r0.get(r11)
                    com.bytedance.retrofit2.Retrofit r1 = (com.bytedance.retrofit2.Retrofit) r1
                    if (r1 != 0) goto L62
                    com.bytedance.android.live.network.LiveClient r0 = com.bytedance.android.live.network.LiveClient.get()
                    com.bytedance.retrofit2.Retrofit r0 = r0.getRetrofit()
                    com.bytedance.retrofit2.Retrofit$Builder r6 = r0.newBuilder()
                    r6.setEndpoint(r11)
                    r2 = 8400100(0x802ce4, float:1.1771047E-38)
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
                    if (r0 != 0) goto L63
                    r1 = 0
                    java.lang.Object[] r7 = new java.lang.Object[r1]
                    boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
                    if (r0 != 0) goto L63
                    com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
                    r2.<init>()
                    com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
                    java.lang.String r0 = "()Lcom/bytedance/retrofit2/Retrofit;"
                    r9.<init>(r1, r0)
                    r0 = -892467250(0xffffffffcace07ce, float:-6751207.0)
                    r9.setHashTokenValue(r0)
                    r9.psm = r1
                    r3 = 8400100(0x802ce4, float:1.1771047E-38)
                    java.lang.String r4 = "com/bytedance/retrofit2/Retrofit$Builder"
                    java.lang.String r5 = "build"
                    java.lang.String r8 = "com.bytedance.retrofit2.Retrofit"
                    com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
                    boolean r0 = r1.isIntercept()
                    if (r0 == 0) goto L63
                    java.lang.Object r1 = r1.getReturnValue()
                    com.bytedance.retrofit2.Retrofit r1 = (com.bytedance.retrofit2.Retrofit) r1
                L58:
                    java.util.HashMap<java.lang.String, com.bytedance.retrofit2.Retrofit> r0 = r10.LIZIZ
                    r0.put(r11, r1)
                    java.lang.String r0 = "let(...)"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                L62:
                    return r1
                L63:
                    com.bytedance.retrofit2.Retrofit r1 = r6.build()
                    goto L58
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C19785412Mn.LIZJ(java.lang.String):com.bytedance.retrofit2.Retrofit");
            }

            @Override // X.C19785312Mm, com.ss.android.ugc.effectmanager.common.listener.IEffectNetWorker
            public final InputStream execute(EffectRequest request) {
                SsResponse<TypedInput> ssResponseExecute;
                String strLIZ;
                InputStream inputStreamIn;
                Intrinsics.checkNotNullParameter(request, "request");
                InputStream inputStreamIn2 = null;
                if (TextUtils.isEmpty(request.getHttpMethod())) {
                    return null;
                }
                if (Intrinsics.areEqual("GET", request.getHttpMethod())) {
                    String url = request.getUrl();
                    Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                    Map<String, String> headers = request.getHeaders();
                    Intrinsics.checkNotNullExpressionValue(headers, "getHeaders(...)");
                    return LIZ(url, headers);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                boolean zIsUseCommonParams = request.isUseCommonParams();
                Pair<String, String> url2 = UrlUtils.parseUrl(request.getUrl(), linkedHashMap);
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("request begin : ");
                    sb.append(request.getUrl());
                    ALogger.i("EffectPlatform", StringBuilderCache.release(sb));
                    String str = (String) url2.first;
                    String str2 = (String) url2.second;
                    Intrinsics.checkNotNull(str);
                    Object objCreate = LIZJ(str).create(EffectNetworkAPIForSaas.class);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    EffectNetworkAPIForSaas effectNetworkAPIForSaas = (EffectNetworkAPIForSaas) objCreate;
                    if (Intrinsics.areEqual("POST", request.getHttpMethod())) {
                        Intrinsics.checkNotNull(str2);
                        Map<String, Object> params = request.getParams();
                        Intrinsics.checkNotNullExpressionValue(params, "getParams(...)");
                        ssResponseExecute = effectNetworkAPIForSaas.doPost(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, params).execute();
                        Intrinsics.checkNotNull(ssResponseExecute);
                    } else {
                        Intrinsics.checkNotNull(str2);
                        ssResponseExecute = effectNetworkAPIForSaas.doGet(zIsUseCommonParams, UserPublishActiveness.INVALID_VALUE, str2, linkedHashMap).execute();
                        Intrinsics.checkNotNull(ssResponseExecute);
                    }
                    List<Header> listHeaders = ssResponseExecute.headers();
                    if (listHeaders != null) {
                        HashMap map = new HashMap();
                        for (Header header : listHeaders) {
                            if (header != null && !TextUtils.isEmpty(header.getName()) && !TextUtils.isEmpty(header.getValue())) {
                                map.put(header.getName(), header.getValue());
                            }
                        }
                        request.setResponseHeaders(map);
                    }
                    if (ssResponseExecute.isSuccessful()) {
                        inputStreamIn2 = ssResponseExecute.body().in();
                        request.setContentLength(ssResponseExecute.body().length());
                    } else {
                        if (ssResponseExecute.errorBody() != null && (inputStreamIn = ssResponseExecute.errorBody().in()) != null) {
                            strLIZ = C2315881FeB.LIZ(new InputStreamByteRead(inputStreamIn));
                        } else {
                            strLIZ = null;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("statusCode:");
                        sb2.append(ssResponseExecute.code());
                        sb2.append("errorMsg:");
                        sb2.append(strLIZ);
                        request.setErrorMsg(StringBuilderCache.release(sb2));
                    }
                    request.setLogId(LIZIZ(ssResponseExecute));
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.ef.ut.EffectNetWorkerForSaas", "dopo", "java/io/IOException", ProfileManager.VERSION);
                    request.setErrorMsg(e.getMessage());
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.ef.ut.EffectNetWorkerForSaas", "dopo", "java/lang/Exception", ProfileManager.VERSION);
                    request.setErrorMsg(e2.getMessage());
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request end: ");
                sb3.append(request.getUrl());
                ALogger.i("EffectPlatform", StringBuilderCache.release(sb3));
                return inputStreamIn2;
            }

            @Override // X.C19785312Mm
            public final InputStream LIZ(String url, Map<String, String> headers) {
                boolean z;
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(headers, "headers");
                ArrayList arrayList = new ArrayList();
                if (headers.size() > 0) {
                    for (Map.Entry<String, String> entry : headers.entrySet()) {
                        if (entry != null) {
                            arrayList.add(new NameValuePair(entry.getKey(), entry.getValue()));
                        }
                    }
                }
                try {
                    boolean z2 = false;
                    if (StringsKt__StringsJVMKt.startsWith$default(url, "https://webcast-open.douyin.com/", false, 2, null)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    boolean zStartsWith$default = StringsKt__StringsJVMKt.startsWith$default(url, "https://effect.snssdk.com", false, 2, null);
                    if (z || zStartsWith$default || LiveConfigSettingKeys.USE_COMMON_PARAM_FOR_EFFECT_DOWNLOAD.getValue().booleanValue()) {
                        z2 = true;
                    }
                    InterfaceC1430280nDL<HttpResponse> interfaceC1430280nDLDownloadFileStreaming = this.LIZ.downloadFileStreaming(z2, UserPublishActiveness.INVALID_VALUE, url, arrayList, null);
                    if (interfaceC1430280nDLDownloadFileStreaming != null) {
                        return interfaceC1430280nDLDownloadFileStreaming.LIZ().LJFF;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.ef.ut.EffectNetWorkerForSaas", "dog", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                return null;
            }
        });
        builder.deviceId(((IHostContext) aLambdaS323S0300000_50.l2).getServerDeviceId());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        if (((AbsLocalCache) aLambdaS323S0300000_50.l2).LJFF.add(((LocalUrlModel) aLambdaS323S0300000_50.l0).getId())) {
            AbsLocalCache absLocalCache = (AbsLocalCache) aLambdaS323S0300000_50.l2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removeFile, filePath: ");
            sb.append(((LocalUrlModel) aLambdaS323S0300000_50.l0).getPath());
            String strRelease = StringBuilderCache.release(sb);
            absLocalCache.getClass();
            AbsLocalCache.LJII(strRelease);
            CreativeMonitorExperiment.LJII("tools_remove_local_personal_video_cache", new ALambdaS522S0200000_50((LocalUrlModel) aLambdaS323S0300000_50.l0, (CacheDeleteReason) aLambdaS323S0300000_50.l1, 19));
            try {
                Result.m1866constructorimpl(Boolean.valueOf(FileHelper.LJIJJ(((LocalUrlModel) aLambdaS323S0300000_50.l0).getPath())));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ca.AbsLocalCache$removeFile$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            ((AbsLocalCache) aLambdaS323S0300000_50.l2).LJFF.remove(((LocalUrlModel) aLambdaS323S0300000_50.l0).getId());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS323S0300000_50 aLambdaS323S0300000_50) {
        ?? EmptyList;
        ChallengeCenter challengeCenterLJJIIZ;
        List<AVChallenge> challenges;
        List mutableList;
        if (!EnableVoiceClone.enable()) {
            TextView textView = ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).P0;
            if (textView != null) {
                textView.setVisibility(8);
            }
            ViewPager viewPager = ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).f13874Y;
            if (viewPager != null) {
                viewPager.setVisibility(0);
            }
        }
        ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).LLLLIILL();
        final ReadTextEffectScene readTextEffectScene = (ReadTextEffectScene) aLambdaS323S0300000_50.l2;
        View view = readTextEffectScene.w;
        if (view != null) {
            view.setVisibility(8);
        }
        View view2 = readTextEffectScene.w;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.1FGP
                {
                    super(0, 3);
                }

                /* JADX WARN: Type inference failed for: r4v5, types: [X.1FGT] */
                /* JADX WARN: Type inference failed for: r5v1, types: [X.1FGT] */
                @Override // X.AbstractViewOnClickListenerC1395280mIt
                public final void LIZ(View v) {
                    String speakerID;
                    String str;
                    PagerAdapter adapter;
                    boolean z;
                    C1FGX c1fgxLIZJ;
                    List<C1FGE> mutableList2;
                    String str2;
                    int i;
                    ArrayList arrayList;
                    PagerAdapter adapter2;
                    C1FGX c1fgxLIZJ2;
                    Intrinsics.checkNotNullParameter(v, "v");
                    final ReadTextEffectScene readTextEffectScene2 = readTextEffectScene;
                    InterfaceC734580Skv interfaceC734580Skv = readTextEffectScene2.k;
                    if (interfaceC734580Skv != null && (speakerID = interfaceC734580Skv.LIZJ().getSpeakerID()) != null && NetworkUtils.isNetworkAvailable(readTextEffectScene2.requireSceneContext())) {
                        final boolean z2 = true;
                        final String effectId = "";
                        C1FGF c1fgfLJJI = null;
                        final boolean z3 = false;
                        if (readTextEffectScene2.LLLLLJLJLL(speakerID)) {
                            View view3 = readTextEffectScene2.w;
                            if (view3 != null) {
                                C1473905j4.LIZ(view3, "已取消收藏");
                            }
                            List<C1FGE> list = readTextEffectScene2.u;
                            if (list == null) {
                                str2 = "";
                                i = 0;
                            } else {
                                str2 = "";
                                int i2 = 0;
                                i = 0;
                                for (Object obj : list) {
                                    int i3 = i2 + 1;
                                    if (i2 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    C1FGE c1fge = (C1FGE) obj;
                                    if (Intrinsics.areEqual(c1fge.LIZJ.LIZ(), speakerID)) {
                                        effectId = c1fge.LIZ.getEffectId();
                                        str2 = c1fge.LIZJ.LIZ;
                                        i = i2;
                                    }
                                    i2 = i3;
                                }
                            }
                            List<C1FGE> list2 = readTextEffectScene2.u;
                            if (list2 != null) {
                                arrayList = new ArrayList();
                                int i4 = 0;
                                for (Object obj2 : list2) {
                                    int i5 = i4 + 1;
                                    if (i4 < 0) {
                                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                                    }
                                    if (i4 != i) {
                                        arrayList.add(obj2);
                                    }
                                    i4 = i5;
                                }
                            } else {
                                arrayList = null;
                            }
                            readTextEffectScene2.u = arrayList;
                            readTextEffectScene2.LLLZIIL(speakerID);
                            ViewPager viewPager2 = readTextEffectScene2.f13874Y;
                            if (viewPager2 != null) {
                                adapter2 = viewPager2.getAdapter();
                            } else {
                                adapter2 = null;
                            }
                            C1FGH c1fgh = (C1FGH) adapter2;
                            InterfaceC734580Skv interfaceC734580Skv2 = readTextEffectScene2.k;
                            if (interfaceC734580Skv2 != null && (c1fgxLIZJ2 = interfaceC734580Skv2.LIZJ()) != null) {
                                if (c1fgh != null && (c1fgfLJJI = c1fgh.LJJI()) != null) {
                                    c1fgfLJJI.LIZJ(readTextEffectScene2.u);
                                    ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter = c1fgfLJJI.o;
                                    if (readTextPageRecyclerViewAdapter != null) {
                                        readTextPageRecyclerViewAdapter.o = -1;
                                        readTextPageRecyclerViewAdapter.LLLLJI();
                                    }
                                }
                                if (c1fgxLIZJ2.getHasReadTextAudio() && c1fgfLJJI != null) {
                                    c1fgfLJJI.LIZ(4, c1fgxLIZJ2.getSpeakerID());
                                }
                            }
                            VideoEditPageMobHelper.LJLJJI(readTextEffectScene2.a.LIZLLL(), readTextEffectScene2.E, speakerID, str2, readTextEffectScene2.C, readTextEffectScene2.B);
                            final ?? r4 = new IModFavoriteList() { // from class: X.1FGT
                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                                public final void onFail(ExceptionResult exceptionResult) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final /* bridge */ /* synthetic */ void onSuccess(List<String> list3) {
                                }
                            };
                            IModFavoriteList iModFavoriteList = new IModFavoriteList() { // from class: X.1FGQ
                                @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                                public final /* bridge */ /* synthetic */ void onSuccess(List<String> list3) {
                                }

                                @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                                public final void onFail(ExceptionResult exceptionResult) {
                                    ReadTextEffectScene readTextEffectScene3 = readTextEffectScene2;
                                    String str3 = effectId;
                                    boolean z4 = z3;
                                    C1FGT c1fgt = r4;
                                    readTextEffectScene3.getClass();
                                    if (str3 != null) {
                                        readTextEffectScene3.LLLJIL().LJIIIZ(c1fgt, "speaking-voice", CollectionsKt__CollectionsJVMKt.listOf(str3), z4);
                                    }
                                }
                            };
                            if (effectId != null) {
                                readTextEffectScene2.LLLJIL().LJIIIZ(iModFavoriteList, "speaking-voice", CollectionsKt__CollectionsJVMKt.listOf(effectId), false);
                                return;
                            }
                            return;
                        }
                        View view4 = readTextEffectScene2.w;
                        if (view4 != null) {
                            C1473905j4.LIZ(view4, "已收藏");
                        }
                        List<C1FGE> list3 = readTextEffectScene2.r;
                        if (list3 == null) {
                            str = "";
                        } else {
                            str = "";
                            for (C1FGE c1fge2 : list3) {
                                if (Intrinsics.areEqual(c1fge2.LIZJ.LIZ(), speakerID)) {
                                    effectId = c1fge2.LIZ.getEffectId();
                                    str = c1fge2.LIZJ.LIZ;
                                    List<C1FGE> list4 = readTextEffectScene2.u;
                                    if (list4 != null) {
                                        mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) list4);
                                        if (mutableList2 != null) {
                                            mutableList2.add(0, c1fge2);
                                        }
                                    } else {
                                        mutableList2 = null;
                                    }
                                    readTextEffectScene2.u = mutableList2;
                                }
                            }
                        }
                        readTextEffectScene2.LLLZIIL(speakerID);
                        ViewPager viewPager3 = readTextEffectScene2.f13874Y;
                        if (viewPager3 != null) {
                            adapter = viewPager3.getAdapter();
                        } else {
                            adapter = null;
                        }
                        C1FGH c1fgh2 = (C1FGH) adapter;
                        if (c1fgh2 != null && (c1fgfLJJI = c1fgh2.LJJI()) != null) {
                            c1fgfLJJI.LIZJ(readTextEffectScene2.u);
                        }
                        InterfaceC734580Skv interfaceC734580Skv3 = readTextEffectScene2.k;
                        if (interfaceC734580Skv3 != null && (c1fgxLIZJ = interfaceC734580Skv3.LIZJ()) != null && c1fgxLIZJ.getHasReadTextAudio() && c1fgfLJJI != null) {
                            c1fgfLJJI.LIZ(4, c1fgxLIZJ.getSpeakerID());
                        }
                        IEditDataDelegate iEditDataDelegateLIZLLL = readTextEffectScene2.a.LIZLLL();
                        boolean z4 = readTextEffectScene2.E;
                        String str3 = readTextEffectScene2.C;
                        String str4 = readTextEffectScene2.B;
                        boolean zLLLLLILLIL = readTextEffectScene2.LLLLLILLIL();
                        C1882720yz5 c1882720yz5 = readTextEffectScene2.n;
                        if (c1882720yz5 != null && c1882720yz5.LJ) {
                            z = true;
                        } else {
                            z = false;
                        }
                        VideoEditPageMobHelper.LJLJI(iEditDataDelegateLIZLLL, z4, speakerID, str, str3, str4, zLLLLLILLIL, z);
                        final ?? r5 = new IModFavoriteList() { // from class: X.1FGT
                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                            public final void onFail(ExceptionResult exceptionResult) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final /* bridge */ /* synthetic */ void onSuccess(List<String> list32) {
                            }
                        };
                        IModFavoriteList iModFavoriteList2 = new IModFavoriteList() { // from class: X.1FGQ
                            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
                            public final /* bridge */ /* synthetic */ void onSuccess(List<String> list32) {
                            }

                            @Override // com.ss.android.ugc.effectmanager.effect.listener.IModFavoriteList
                            public final void onFail(ExceptionResult exceptionResult) {
                                ReadTextEffectScene readTextEffectScene3 = readTextEffectScene2;
                                String str32 = effectId;
                                boolean z42 = z2;
                                C1FGT c1fgt = r5;
                                readTextEffectScene3.getClass();
                                if (str32 != null) {
                                    readTextEffectScene3.LLLJIL().LJIIIZ(c1fgt, "speaking-voice", CollectionsKt__CollectionsJVMKt.listOf(str32), z42);
                                }
                            }
                        };
                        if (effectId != null) {
                            readTextEffectScene2.LLLJIL().LJIIIZ(iModFavoriteList2, "speaking-voice", CollectionsKt__CollectionsJVMKt.listOf(effectId), true);
                        }
                    }
                }
            });
        }
        ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).LLLIIL((List) aLambdaS323S0300000_50.l0);
        ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).LLLLLZL(true);
        List<C1FGE> list = null;
        if (EnableVoiceClone.enable()) {
            final ReadTextEffectScene readTextEffectScene2 = (ReadTextEffectScene) aLambdaS323S0300000_50.l2;
            View view3 = readTextEffectScene2.z;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = readTextEffectScene2.z;
            if (view4 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view4, new AbstractViewOnClickListenerC1395280mIt() { // from class: X.0mIx
                    {
                        super(0, 3);
                    }

                    @Override // X.AbstractViewOnClickListenerC1395280mIt
                    public final void LIZ(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        ReadTextEffectScene readTextEffectScene3 = readTextEffectScene2;
                        Activity activity = readTextEffectScene3.getActivity();
                        if (activity != null) {
                            Context contextRequireSceneContext = readTextEffectScene3.requireSceneContext();
                            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
                            C1DRD c1drd = new C1DRD();
                            c1drd.LIZ.LIZIZ = activity.getString(R.string.__res_0x7f11b7cf);
                            c1drd.LIZ(activity.getString(R.string.__res_0x7f11b7d6), new DialogInterface.OnClickListener() { // from class: X.0mIy
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i) {
                                    dialogInterface.dismiss();
                                }
                            });
                            c1drd.LIZIZ(activity.getString(R.string.__res_0x7f11b7ce), new ACListenerS568S0100000_50(readTextEffectScene3, 2));
                            c1drd.LIZ.LJFF = 2;
                            CreativeStyleDialogFactory.LIZ(contextRequireSceneContext, 4022, c1drd).show();
                        }
                    }
                });
            }
            ReadTextEffectScene readTextEffectScene3 = (ReadTextEffectScene) aLambdaS323S0300000_50.l2;
            int i = readTextEffectScene3.u2;
            if (i == 0) {
                if (readTextEffectScene3.v != null) {
                    TextView textView2 = readTextEffectScene3.P0;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    ReadTextEffectScene readTextEffectScene4 = (ReadTextEffectScene) aLambdaS323S0300000_50.l2;
                    List<C1FGE> list2 = readTextEffectScene4.r;
                    if (list2 != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list2)) != null) {
                        List<C1FGE> list3 = ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).v;
                        Intrinsics.checkNotNull(list3);
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : list3) {
                            if (!mutableList.contains(obj)) {
                                arrayList.add(obj);
                            }
                        }
                        mutableList.addAll(0, arrayList);
                        list = CollectionsKt___CollectionsKt.toList(mutableList);
                    }
                    readTextEffectScene4.r = list;
                    EffectCategoryResponse effectCategoryResponse = (EffectCategoryResponse) ((List) aLambdaS323S0300000_50.l1).get(0);
                    List mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) ((EffectCategoryResponse) ((List) aLambdaS323S0300000_50.l1).get(0)).getTotalEffects());
                    List<C1FGE> list4 = ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).v;
                    if (list4 != null) {
                        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                        Iterator it = list4.iterator();
                        while (it.hasNext()) {
                            arrayList2.add(((C744200T1b) it.next()).LIZ);
                        }
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it2 = arrayList2.iterator();
                        while (it2.hasNext()) {
                            Object next = it2.next();
                            if (!mutableList2.contains(next)) {
                                arrayList3.add(next);
                            }
                        }
                        mutableList2.addAll(0, arrayList3);
                    }
                    effectCategoryResponse.setTotalEffects(CollectionsKt___CollectionsKt.toList(mutableList2));
                    ReadTextEffectScene readTextEffectScene5 = (ReadTextEffectScene) aLambdaS323S0300000_50.l2;
                    List<? extends EffectCategoryResponse> list5 = (List) aLambdaS323S0300000_50.l1;
                    if (list5 != null) {
                        List<C1FGE> list6 = (List) aLambdaS323S0300000_50.l0;
                        if (list6 != null) {
                            readTextEffectScene5.LLLZI(list5, list6);
                        } else {
                            "Required value was null.".toString();
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    } else {
                        "Required value was null.".toString();
                        throw new IllegalArgumentException("Required value was null.");
                    }
                }
            } else if (i == 2) {
                TextView textView3 = readTextEffectScene3.P0;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                ViewPager viewPager2 = ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).f13874Y;
                if (viewPager2 != null) {
                    viewPager2.setVisibility(8);
                }
                View view5 = ((ReadTextEffectScene) aLambdaS323S0300000_50.l2).g1;
                if (view5 != null) {
                    view5.setVisibility(4);
                }
            }
        } else {
            ReadTextEffectScene readTextEffectScene6 = (ReadTextEffectScene) aLambdaS323S0300000_50.l2;
            List<? extends EffectCategoryResponse> list7 = (List) aLambdaS323S0300000_50.l1;
            if (list7 != null) {
                List<C1FGE> list8 = (List) aLambdaS323S0300000_50.l0;
                if (list8 != null) {
                    readTextEffectScene6.LLLZI(list7, list8);
                } else {
                    "Required value was null.".toString();
                    throw new IllegalArgumentException("Required value was null.");
                }
            } else {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        ReadTextEffectScene readTextEffectScene7 = (ReadTextEffectScene) aLambdaS323S0300000_50.l2;
        if (readTextEffectScene7.LLJLLIL()) {
            InterfaceC737660Spt interfaceC737660SptLJLJL = readTextEffectScene7.a.LIZLLL().LJLJL();
            if (interfaceC737660SptLJLJL != null && (challengeCenterLJJIIZ = interfaceC737660SptLJLJL.LJJIIZ()) != null && (challenges = challengeCenterLJJIIZ.getChallenges()) != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(challenges, 10));
                Iterator it3 = challenges.iterator();
                while (it3.hasNext()) {
                    EmptyList.add(((AVChallenge) it3.next()).cid);
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            List<C1FGE> list9 = readTextEffectScene7.r;
            if (list9 != null) {
                Iterator it4 = list9.iterator();
                while (it4.hasNext()) {
                    Effect effect = ((C744200T1b) it4.next()).LIZ;
                    List<String> challenge = effect.getChallenge();
                    if (challenge != null) {
                        Set<String> setIntersect = CollectionsKt___CollectionsKt.intersect(challenge, EmptyList);
                        if (!setIntersect.isEmpty()) {
                            if (!((ArrayList) readTextEffectScene7.u1).contains(effect.getEffectId())) {
                                ((ArrayList) readTextEffectScene7.u1).add(effect.getEffectId());
                                for (String str : setIntersect) {
                                    Activity activity = readTextEffectScene7.getActivity();
                                    Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
                                    new C1375530ln2((FragmentActivity) activity, str).LIZ(new ALambdaS174S1100000_50(readTextEffectScene7, str, 27));
                                }
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(YataEventCenterV1 yataEventCenterV1, C363060E5d c363060E5d, C0E62 c0e62, int i) {
        super(0);
        this.$t = i;
        this.l2 = yataEventCenterV1;
        this.l0 = c363060E5d;
        this.l1 = c0e62;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(IHostContext iHostContext, EffectConfiguration.Builder builder, Context context, int i) {
        super(0);
        this.$t = i;
        this.l2 = iHostContext;
        this.l0 = builder;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(BstServiceImpl bstServiceImpl, BtmItemBuilder btmItemBuilder, BaseBstModel baseBstModel, int i) {
        super(0);
        this.$t = i;
        this.l2 = bstServiceImpl;
        this.l0 = btmItemBuilder;
        this.l1 = baseBstModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS323S0300000_50(ReadTextEffectScene readTextEffectScene, ReadTextEffectScene readTextEffectScene2, List<C1FGE> list, List<? extends EffectCategoryResponse> list2) {
        super(0);
        this.$t = list2;
        this.l2 = readTextEffectScene;
        this.l0 = readTextEffectScene2;
        this.l1 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(AbsLocalCache absLocalCache, LocalUrlModel localUrlModel, CacheDeleteReason cacheDeleteReason, int i) {
        super(0);
        this.$t = i;
        this.l2 = absLocalCache;
        this.l0 = localUrlModel;
        this.l1 = cacheDeleteReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(C2307681FEl c2307681FEl, MPFBottomTabComponent mPFBottomTabComponent, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2307681FEl;
        this.l2 = mPFBottomTabComponent;
        this.l0 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS323S0300000_50(C2307681FEl c2307681FEl, MFTopTabComponent mFTopTabComponent, C853280XSp c853280XSp, int i) {
        super(0);
        this.$t = i;
        this.l1 = c2307681FEl;
        this.l2 = mFTopTabComponent;
        this.l0 = c853280XSp;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS323S0300000_50(PrioritySerialTaskScheduler prioritySerialTaskScheduler, PrioritySerialTaskScheduler<Param, Target> prioritySerialTaskScheduler2, Param param, C1FSV<Param, Target> c1fsv) {
        super(0);
        this.$t = c1fsv;
        this.l2 = prioritySerialTaskScheduler;
        this.l1 = prioritySerialTaskScheduler2;
        this.l0 = param;
    }
}
