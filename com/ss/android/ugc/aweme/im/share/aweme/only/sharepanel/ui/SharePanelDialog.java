package com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui;

import X.AbstractC1089880eMJ;
import X.AbstractC1090160eMl;
import X.AbstractC1844090xym;
import X.C03HC;
import X.C1034450cuu;
import X.C1066630dko;
import X.C1082370eAC;
import X.C1082380eAD;
import X.C1082390eAE;
import X.C1082400eAF;
import X.C1082440eAJ;
import X.C1087260eI5;
import X.C1087290eI8;
import X.C1087350eIE;
import X.C1087500eIT;
import X.C1088100eJR;
import X.C1088190eJa;
import X.C1089460eLd;
import X.C1089700eM1;
import X.C1089710eM2;
import X.C1089720eM3;
import X.C1089730eM4;
import X.C1089740eM5;
import X.C1089860eMH;
import X.C1089890eMK;
import X.C1089900eML;
import X.C1089970eMS;
import X.C1089980eMT;
import X.C1090140eMj;
import X.C1295080jhH;
import X.C1310304xm;
import X.C1730100v0v;
import X.C1748690vUu;
import X.C1754270vdu;
import X.C1846420y2X;
import X.C1846430y2Y;
import X.C1846490y2e;
import X.C1846710y30;
import X.C1848560y5z;
import X.C202371140g;
import X.C20647415k5;
import X.C20648415kF;
import X.C21337418Vl;
import X.C21629519e6;
import X.C811450Vlc;
import X.C853520XTn;
import X.C858520XfL;
import X.InterfaceC1034380cun;
import X.InterfaceC1082490eAO;
import X.InterfaceC1088000eJH;
import X.InterfaceC1090110eMg;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS162S0100000_24;
import Y.ASListenerS15S0100000_24;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bd.im.model.share.ShareFunctionKey;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.im.sugar.input.IMViewExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.challenge.ui.behavior.LockableBottomSheetBehavior;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelPostScriptUIOpt;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.SharePanelBtn;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.SharePanelFuncConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.SharePanelLine;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.experiment.ImShareInputEmoticonExp;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.share.abtest.IMAbSharePanelVerticalExp;
import com.ss.android.ugc.aweme.im.share.api.abtest.NewSharePanelRefactorExp;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.config.FeedAwemeFunctionFinder;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.core.ShareFunctionManager;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.ui.SharePanelDialog;
import com.ss.android.ugc.aweme.im.share.aweme.only.sharepanel.utils.SharePanelAnimUtil;
import com.ss.android.ugc.aweme.im.share.sharelist.DisableNestScrollBehavior;
import com.ss.android.ugc.aweme.im.share.sharelist.MultiNestedBottomSheetBehavior;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.setting.model.ShareSettings;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ChannelUiKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.DisplayUtil;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public class SharePanelDialog extends BottomSheetDialog {
    public static final int DIALOG_HEIGHT_INIT_STATUS = 0;
    public View contactAndFirstFunSpaceView;
    public InterfaceC1082490eAO contactListComponent;
    public ViewGroup contactListContainer;
    public Pair<Integer, Integer> dialogInitHeightAndState;
    public View dialogRootView;
    public long dialogShowTimeStamp;
    public View divider;
    public final Lazy enableBigEmoji$delegate;
    public C1089890eMK firstLineFunctionAdapter;
    public List<C1089970eMS> firstLineFunctionList;
    public RecyclerView firstLineFunctionRv;
    public LinearLayoutManager firstLineLayoutManager;
    public final Fragment fragment;
    public final Context inContext;
    public boolean isDismissed;
    public final Lazy needAnim$delegate;
    public ConstraintLayout panelListContainer;
    public ViewGroup postScriptContainer;
    public InterfaceC1090110eMg postscriptComponent;
    public C1089890eMK secondLineFunctionAdapter;
    public List<C1089970eMS> secondLineFunctionList;
    public RecyclerView secondLineFunctionRv;
    public LinearLayoutManager secondLineLayoutManager;
    public final C1089860eMH sharePanelConfig;
    public C1089740eM5 sharePanelViewModel;
    public final Lazy supportVert$delegate;
    public Observer<C21337418Vl> topViewObserver;
    public static final C1090140eMj Companion = new Object() { // from class: X.0eMj
    };
    public static final int ANIM_SPACE_VIEW_HEIGHT_DP = 62;
    public static final int DIALOG_HEIGHT_MEASURED_STATUS = 1;

    public String btm() {
        return "a1128.b98633";
    }

    public boolean shareDataReady() {
        return true;
    }

    public final View getContactAndFirstFunSpaceView() {
        return this.contactAndFirstFunSpaceView;
    }

    public final ViewGroup getContactListContainer() {
        return this.contactListContainer;
    }

    public final View getDialogRootView() {
        return this.dialogRootView;
    }

    public final RecyclerView getFirstLineFunctionRv() {
        return this.firstLineFunctionRv;
    }

    public final Fragment getFragment() {
        return this.fragment;
    }

    public final ConstraintLayout getPanelListContainer() {
        return this.panelListContainer;
    }

    public final ViewGroup getPostScriptContainer() {
        return this.postScriptContainer;
    }

    public final InterfaceC1090110eMg getPostscriptComponent() {
        return this.postscriptComponent;
    }

    public final RecyclerView getSecondLineFunctionRv() {
        return this.secondLineFunctionRv;
    }

    public final C1089860eMH getSharePanelConfig() {
        return this.sharePanelConfig;
    }

    public final C1089740eM5 getSharePanelViewModel() {
        return this.sharePanelViewModel;
    }

    /* JADX WARN: Type inference failed for: r0v193, types: [X.0eKQ] */
    /* JADX WARN: Type inference failed for: r0v219, types: [X.0eKQ] */
    /* JADX WARN: Type inference failed for: r0v236, types: [X.0eKQ] */
    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        C1089740eM5 c1089740eM5;
        List<SharePanelLine> listEmptyList;
        super.onCreate(bundle);
        C20648415kF.LJFF("share_dialog_rendering_time");
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(this, btm(), 1, this.sharePanelConfig.LIZIZ, "SharePanelDialog");
        wrapAndSetContentView();
        Fragment fragment = this.fragment;
        if (fragment == null || fragment.getHost() == null) {
            c1089740eM5 = null;
        } else {
            c1089740eM5 = (C1089740eM5) ViewModelProviders.of(fragment).get(C1089740eM5.class);
        }
        this.sharePanelViewModel = c1089740eM5;
        if (c1089740eM5 != null) {
            C1089860eMH shareConfig = this.sharePanelConfig;
            Context context = this.inContext;
            Intrinsics.checkNotNullParameter(shareConfig, "shareConfig");
            ArrayList arrayList = new ArrayList();
            IBusinessData iBusinessDataLJJJJLL = C1754270vdu.LIZIZ().LJJJJLL("share_panel_config", new C1730100v0v(null, null, null, null, null, null, null, null, null, shareConfig.LIZ, null, null, null, null, C21629519e6.LJJJJLL(PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(shareConfig.LIZIZ)), 31743));
            SharePanelFuncConfig sharePanelFuncConfig = iBusinessDataLJJJJLL instanceof SharePanelFuncConfig ? (SharePanelFuncConfig) iBusinessDataLJJJJLL : null;
            SharePanelFuncConfig sharePanelFuncConfig2 = sharePanelFuncConfig;
            if (sharePanelFuncConfig == null) {
                SharePanelFuncConfig sharePanelFuncConfig3 = new SharePanelFuncConfig();
                String str = shareConfig.LIZ;
                if (Intrinsics.areEqual(str, SharePanelScene.LANDSCAPE_SHARE_PANEL.getScene())) {
                    ShareSettings shareSettings = C1295080jhH.LIZJ().c;
                    if (shareSettings != null && shareSettings.LJJLJ()) {
                        listEmptyList = new Object() { // from class: X.0eKQ
                            public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.WHATSAPP.getFunctionKey(), ShareFunctionKey.FACEBOOK.getFunctionKey(), ShareFunctionKey.INSTAGRAM.getFunctionKey(), ShareFunctionKey.INSTAGRAM_DIRECT.getFunctionKey()});
                            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.ANALYSIS.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey()});

                            public final List<SharePanelLine> LIZ() {
                                ArrayList arrayList2 = new ArrayList();
                                ArrayList arrayList3 = new ArrayList();
                                ArrayList arrayList4 = new ArrayList();
                                List<String> list = this.LIZ;
                                ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                                for (String str2 : list) {
                                    SharePanelBtn sharePanelBtn = new SharePanelBtn();
                                    sharePanelBtn.LIZLLL(str2);
                                    arrayList5.add(Boolean.valueOf(arrayList3.add(sharePanelBtn)));
                                }
                                List<String> list2 = this.LIZIZ;
                                ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                                for (String str3 : list2) {
                                    SharePanelBtn sharePanelBtn2 = new SharePanelBtn();
                                    sharePanelBtn2.LIZLLL(str3);
                                    arrayList6.add(Boolean.valueOf(arrayList4.add(sharePanelBtn2)));
                                }
                                SharePanelLine sharePanelLine = new SharePanelLine();
                                sharePanelLine.LIZIZ(arrayList3);
                                arrayList2.add(sharePanelLine);
                                SharePanelLine sharePanelLine2 = new SharePanelLine();
                                sharePanelLine2.LIZIZ(arrayList4);
                                arrayList2.add(sharePanelLine2);
                                return arrayList2;
                            }
                        }.LIZ();
                    } else {
                        ArrayList arrayList2 = new ArrayList();
                        ArrayList arrayList3 = new ArrayList();
                        ArrayList arrayList4 = new ArrayList();
                        List<String> list = C1089700eM1.LIZ;
                        ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                        for (String str2 : list) {
                            SharePanelBtn sharePanelBtn = new SharePanelBtn();
                            sharePanelBtn.LIZLLL(str2);
                            arrayList5.add(Boolean.valueOf(arrayList3.add(sharePanelBtn)));
                        }
                        List<String> list2 = C1089700eM1.LIZIZ;
                        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
                        for (String str3 : list2) {
                            SharePanelBtn sharePanelBtn2 = new SharePanelBtn();
                            sharePanelBtn2.LIZLLL(str3);
                            arrayList6.add(Boolean.valueOf(arrayList4.add(sharePanelBtn2)));
                        }
                        SharePanelLine sharePanelLine = new SharePanelLine();
                        sharePanelLine.LIZIZ(arrayList3);
                        arrayList2.add(sharePanelLine);
                        SharePanelLine sharePanelLine2 = new SharePanelLine();
                        sharePanelLine2.LIZIZ(arrayList4);
                        arrayList2.add(sharePanelLine2);
                        listEmptyList = arrayList2;
                    }
                } else if (Intrinsics.areEqual(str, SharePanelScene.FEED_SHARE_PANEL.getScene())) {
                    ShareSettings shareSettings2 = C1295080jhH.LIZJ().c;
                    if (shareSettings2 != null && shareSettings2.LJJLJ()) {
                        listEmptyList = new Object() { // from class: X.0eKQ
                            public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.WHATSAPP.getFunctionKey(), ShareFunctionKey.FACEBOOK.getFunctionKey(), ShareFunctionKey.INSTAGRAM.getFunctionKey(), ShareFunctionKey.INSTAGRAM_DIRECT.getFunctionKey()});
                            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.ANALYSIS.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey()});

                            public final List<SharePanelLine> LIZ() {
                                ArrayList arrayList22 = new ArrayList();
                                ArrayList arrayList32 = new ArrayList();
                                ArrayList arrayList42 = new ArrayList();
                                List<String> list3 = this.LIZ;
                                ArrayList arrayList52 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                for (String str22 : list3) {
                                    SharePanelBtn sharePanelBtn3 = new SharePanelBtn();
                                    sharePanelBtn3.LIZLLL(str22);
                                    arrayList52.add(Boolean.valueOf(arrayList32.add(sharePanelBtn3)));
                                }
                                List<String> list22 = this.LIZIZ;
                                ArrayList arrayList62 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list22, 10));
                                for (String str32 : list22) {
                                    SharePanelBtn sharePanelBtn22 = new SharePanelBtn();
                                    sharePanelBtn22.LIZLLL(str32);
                                    arrayList62.add(Boolean.valueOf(arrayList42.add(sharePanelBtn22)));
                                }
                                SharePanelLine sharePanelLine3 = new SharePanelLine();
                                sharePanelLine3.LIZIZ(arrayList32);
                                arrayList22.add(sharePanelLine3);
                                SharePanelLine sharePanelLine22 = new SharePanelLine();
                                sharePanelLine22.LIZIZ(arrayList42);
                                arrayList22.add(sharePanelLine22);
                                return arrayList22;
                            }
                        }.LIZ();
                    } else {
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        ArrayList arrayList9 = new ArrayList();
                        if (NewSharePanelRefactorExp.LIZ() == 1) {
                            List<String> value = FeedAwemeFunctionFinder.LIZ.getValue();
                            ArrayList arrayList10 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                            for (String str4 : value) {
                                SharePanelBtn sharePanelBtn3 = new SharePanelBtn();
                                sharePanelBtn3.LIZLLL(str4);
                                arrayList10.add(Boolean.valueOf(arrayList8.add(sharePanelBtn3)));
                            }
                            SharePanelLine sharePanelLine3 = new SharePanelLine();
                            sharePanelLine3.LIZIZ(arrayList8);
                            arrayList7.add(sharePanelLine3);
                            listEmptyList = arrayList7;
                        } else {
                            listEmptyList = arrayList7;
                            if (NewSharePanelRefactorExp.LIZ() == 2) {
                                List<String> list3 = FeedAwemeFunctionFinder.LIZIZ;
                                ArrayList arrayList11 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list3, 10));
                                for (String str5 : list3) {
                                    SharePanelBtn sharePanelBtn4 = new SharePanelBtn();
                                    sharePanelBtn4.LIZLLL(str5);
                                    arrayList11.add(Boolean.valueOf(arrayList8.add(sharePanelBtn4)));
                                }
                                List<String> list4 = FeedAwemeFunctionFinder.LIZJ;
                                ArrayList arrayList12 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                for (String str6 : list4) {
                                    SharePanelBtn sharePanelBtn5 = new SharePanelBtn();
                                    sharePanelBtn5.LIZLLL(str6);
                                    arrayList12.add(Boolean.valueOf(arrayList9.add(sharePanelBtn5)));
                                }
                                SharePanelLine sharePanelLine4 = new SharePanelLine();
                                sharePanelLine4.LIZIZ(arrayList8);
                                arrayList7.add(sharePanelLine4);
                                SharePanelLine sharePanelLine5 = new SharePanelLine();
                                sharePanelLine5.LIZIZ(arrayList9);
                                arrayList7.add(sharePanelLine5);
                                listEmptyList = arrayList7;
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(str, SharePanelScene.FEED_AD_SHARE_PANEL.getScene())) {
                    ShareSettings shareSettings3 = C1295080jhH.LIZJ().c;
                    if (shareSettings3 != null && shareSettings3.LJJLJ()) {
                        listEmptyList = new Object() { // from class: X.0eKQ
                            public final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ShareFunctionKey.WEXIN.getFunctionKey(), ShareFunctionKey.WHATSAPP.getFunctionKey(), ShareFunctionKey.FACEBOOK.getFunctionKey(), ShareFunctionKey.INSTAGRAM.getFunctionKey(), ShareFunctionKey.INSTAGRAM_DIRECT.getFunctionKey()});
                            public final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{ShareFunctionKey.RECOMMEND_FRIEND.getFunctionKey(), ShareFunctionKey.SHARE_TO_STORY.getFunctionKey(), ShareFunctionKey.COPY_LINK.getFunctionKey(), ShareFunctionKey.DISLIKE.getFunctionKey(), ShareFunctionKey.ANALYSIS.getFunctionKey(), ShareFunctionKey.PERMISSION.getFunctionKey(), ShareFunctionKey.REEDIT.getFunctionKey(), ShareFunctionKey.DELETE.getFunctionKey(), ShareFunctionKey.TOP.getFunctionKey(), ShareFunctionKey.VIDEO_FEEDBACK.getFunctionKey()});

                            public final List<SharePanelLine> LIZ() {
                                ArrayList arrayList22 = new ArrayList();
                                ArrayList arrayList32 = new ArrayList();
                                ArrayList arrayList42 = new ArrayList();
                                List<String> list32 = this.LIZ;
                                ArrayList arrayList52 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list32, 10));
                                for (String str22 : list32) {
                                    SharePanelBtn sharePanelBtn32 = new SharePanelBtn();
                                    sharePanelBtn32.LIZLLL(str22);
                                    arrayList52.add(Boolean.valueOf(arrayList32.add(sharePanelBtn32)));
                                }
                                List<String> list22 = this.LIZIZ;
                                ArrayList arrayList62 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list22, 10));
                                for (String str32 : list22) {
                                    SharePanelBtn sharePanelBtn22 = new SharePanelBtn();
                                    sharePanelBtn22.LIZLLL(str32);
                                    arrayList62.add(Boolean.valueOf(arrayList42.add(sharePanelBtn22)));
                                }
                                SharePanelLine sharePanelLine32 = new SharePanelLine();
                                sharePanelLine32.LIZIZ(arrayList32);
                                arrayList22.add(sharePanelLine32);
                                SharePanelLine sharePanelLine22 = new SharePanelLine();
                                sharePanelLine22.LIZIZ(arrayList42);
                                arrayList22.add(sharePanelLine22);
                                return arrayList22;
                            }
                        }.LIZ();
                    } else {
                        ArrayList arrayList13 = new ArrayList();
                        ArrayList arrayList14 = new ArrayList();
                        ArrayList arrayList15 = new ArrayList();
                        if (NewSharePanelRefactorExp.LIZ() == 1) {
                            List<String> list5 = C1087260eI5.LIZ;
                            ArrayList arrayList16 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list5, 10));
                            for (String str7 : list5) {
                                SharePanelBtn sharePanelBtn6 = new SharePanelBtn();
                                sharePanelBtn6.LIZLLL(str7);
                                arrayList16.add(Boolean.valueOf(arrayList14.add(sharePanelBtn6)));
                            }
                            SharePanelLine sharePanelLine6 = new SharePanelLine();
                            sharePanelLine6.LIZIZ(arrayList14);
                            arrayList13.add(sharePanelLine6);
                            listEmptyList = arrayList13;
                        } else {
                            listEmptyList = arrayList13;
                            if (NewSharePanelRefactorExp.LIZ() == 2) {
                                List<String> list6 = C1087260eI5.LIZIZ;
                                ArrayList arrayList17 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list6, 10));
                                for (String str8 : list6) {
                                    SharePanelBtn sharePanelBtn7 = new SharePanelBtn();
                                    sharePanelBtn7.LIZLLL(str8);
                                    arrayList17.add(Boolean.valueOf(arrayList14.add(sharePanelBtn7)));
                                }
                                List<String> list7 = C1087260eI5.LIZJ;
                                ArrayList arrayList18 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list7, 10));
                                for (String str9 : list7) {
                                    SharePanelBtn sharePanelBtn8 = new SharePanelBtn();
                                    sharePanelBtn8.LIZLLL(str9);
                                    arrayList18.add(Boolean.valueOf(arrayList15.add(sharePanelBtn8)));
                                }
                                SharePanelLine sharePanelLine7 = new SharePanelLine();
                                sharePanelLine7.LIZIZ(arrayList14);
                                arrayList13.add(sharePanelLine7);
                                SharePanelLine sharePanelLine8 = new SharePanelLine();
                                sharePanelLine8.LIZIZ(arrayList15);
                                arrayList13.add(sharePanelLine8);
                                listEmptyList = arrayList13;
                            }
                        }
                    }
                } else if (Intrinsics.areEqual(str, SharePanelScene.MINI_PROGRAM_SHARE_PANEL.getScene())) {
                    ArrayList arrayList19 = new ArrayList();
                    ArrayList arrayList20 = new ArrayList();
                    List<String> list8 = C1089720eM3.LIZ;
                    ArrayList arrayList21 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list8, 10));
                    for (String str10 : list8) {
                        SharePanelBtn sharePanelBtn9 = new SharePanelBtn();
                        sharePanelBtn9.LIZLLL(str10);
                        arrayList21.add(Boolean.valueOf(arrayList20.add(sharePanelBtn9)));
                    }
                    SharePanelLine sharePanelLine9 = new SharePanelLine();
                    sharePanelLine9.LIZIZ(arrayList20);
                    arrayList19.add(sharePanelLine9);
                    listEmptyList = arrayList19;
                } else if (Intrinsics.areEqual(str, SharePanelScene.GROUP_SHARE_PANEL.getScene())) {
                    ArrayList arrayList22 = new ArrayList();
                    ArrayList arrayList23 = new ArrayList();
                    List<String> list9 = C1087290eI8.LIZ;
                    ArrayList arrayList24 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list9, 10));
                    for (String str11 : list9) {
                        SharePanelBtn sharePanelBtn10 = new SharePanelBtn();
                        sharePanelBtn10.LIZLLL(str11);
                        arrayList24.add(Boolean.valueOf(arrayList23.add(sharePanelBtn10)));
                    }
                    SharePanelLine sharePanelLine10 = new SharePanelLine();
                    sharePanelLine10.LIZIZ(arrayList23);
                    arrayList22.add(sharePanelLine10);
                    listEmptyList = arrayList22;
                } else if (Intrinsics.areEqual(str, SharePanelScene.GROUP_CHAT_QRCODE_PANEL.getScene())) {
                    ArrayList arrayList25 = new ArrayList();
                    ArrayList arrayList26 = new ArrayList();
                    List<String> list10 = C1087500eIT.LIZ;
                    ArrayList arrayList27 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list10, 10));
                    for (String str12 : list10) {
                        SharePanelBtn sharePanelBtn11 = new SharePanelBtn();
                        sharePanelBtn11.LIZLLL(str12);
                        arrayList27.add(Boolean.valueOf(arrayList26.add(sharePanelBtn11)));
                    }
                    SharePanelLine sharePanelLine11 = new SharePanelLine();
                    sharePanelLine11.LIZIZ(arrayList26);
                    arrayList25.add(sharePanelLine11);
                    listEmptyList = arrayList25;
                } else if (Intrinsics.areEqual(str, SharePanelScene.USER_CARD_SHARE_PANEL.getScene())) {
                    ArrayList arrayList28 = new ArrayList();
                    ArrayList arrayList29 = new ArrayList();
                    ArrayList arrayList30 = new ArrayList();
                    if (NewSharePanelRefactorExp.LIZ() == 1) {
                        List<String> list11 = C1089730eM4.LIZ;
                        ArrayList arrayList31 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list11, 10));
                        for (String str13 : list11) {
                            SharePanelBtn sharePanelBtn12 = new SharePanelBtn();
                            sharePanelBtn12.LIZLLL(str13);
                            arrayList31.add(Boolean.valueOf(arrayList29.add(sharePanelBtn12)));
                        }
                        SharePanelLine sharePanelLine12 = new SharePanelLine();
                        sharePanelLine12.LIZIZ(arrayList29);
                        arrayList28.add(sharePanelLine12);
                        listEmptyList = arrayList28;
                    } else {
                        listEmptyList = arrayList28;
                        if (NewSharePanelRefactorExp.LIZ() == 2) {
                            List<String> list12 = C1089730eM4.LIZIZ;
                            ArrayList arrayList32 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list12, 10));
                            for (String str14 : list12) {
                                SharePanelBtn sharePanelBtn13 = new SharePanelBtn();
                                sharePanelBtn13.LIZLLL(str14);
                                arrayList32.add(Boolean.valueOf(arrayList29.add(sharePanelBtn13)));
                            }
                            List<String> list13 = C1089730eM4.LIZJ;
                            ArrayList arrayList33 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list13, 10));
                            for (String str15 : list13) {
                                SharePanelBtn sharePanelBtn14 = new SharePanelBtn();
                                sharePanelBtn14.LIZLLL(str15);
                                arrayList33.add(Boolean.valueOf(arrayList30.add(sharePanelBtn14)));
                            }
                            SharePanelLine sharePanelLine13 = new SharePanelLine();
                            sharePanelLine13.LIZIZ(arrayList29);
                            arrayList28.add(sharePanelLine13);
                            SharePanelLine sharePanelLine14 = new SharePanelLine();
                            sharePanelLine14.LIZIZ(arrayList30);
                            arrayList28.add(sharePanelLine14);
                            listEmptyList = arrayList28;
                        }
                    }
                } else if (Intrinsics.areEqual(str, SharePanelScene.LONG_ARTICLE.getScene())) {
                    ArrayList arrayList34 = new ArrayList();
                    ArrayList arrayList35 = new ArrayList();
                    ArrayList arrayList36 = new ArrayList();
                    if (NewSharePanelRefactorExp.LIZ() == 1) {
                        List<String> list14 = C1089710eM2.LIZ;
                        ArrayList arrayList37 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list14, 10));
                        for (String str16 : list14) {
                            SharePanelBtn sharePanelBtn15 = new SharePanelBtn();
                            sharePanelBtn15.LIZLLL(str16);
                            arrayList37.add(Boolean.valueOf(arrayList35.add(sharePanelBtn15)));
                        }
                        SharePanelLine sharePanelLine15 = new SharePanelLine();
                        sharePanelLine15.LIZIZ(arrayList35);
                        arrayList34.add(sharePanelLine15);
                        listEmptyList = arrayList34;
                    } else {
                        listEmptyList = arrayList34;
                        if (NewSharePanelRefactorExp.LIZ() == 2) {
                            List<String> list15 = C1089710eM2.LIZIZ;
                            ArrayList arrayList38 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list15, 10));
                            for (String str17 : list15) {
                                SharePanelBtn sharePanelBtn16 = new SharePanelBtn();
                                sharePanelBtn16.LIZLLL(str17);
                                arrayList38.add(Boolean.valueOf(arrayList35.add(sharePanelBtn16)));
                            }
                            List<String> list16 = C1089710eM2.LIZJ;
                            ArrayList arrayList39 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list16, 10));
                            for (String str18 : list16) {
                                SharePanelBtn sharePanelBtn17 = new SharePanelBtn();
                                sharePanelBtn17.LIZLLL(str18);
                                arrayList39.add(Boolean.valueOf(arrayList36.add(sharePanelBtn17)));
                            }
                            SharePanelLine sharePanelLine16 = new SharePanelLine();
                            sharePanelLine16.LIZIZ(arrayList35);
                            arrayList34.add(sharePanelLine16);
                            SharePanelLine sharePanelLine17 = new SharePanelLine();
                            sharePanelLine17.LIZIZ(arrayList36);
                            arrayList34.add(sharePanelLine17);
                            listEmptyList = arrayList34;
                        }
                    }
                } else if (Intrinsics.areEqual(str, SharePanelScene.TEMPLATE_SHARE_PANEL.getScene())) {
                    ArrayList arrayList40 = new ArrayList();
                    ArrayList arrayList41 = new ArrayList();
                    List<String> list17 = C1087350eIE.LIZ;
                    ArrayList arrayList42 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list17, 10));
                    for (String str19 : list17) {
                        SharePanelBtn sharePanelBtn18 = new SharePanelBtn();
                        sharePanelBtn18.LIZLLL(str19);
                        arrayList42.add(Boolean.valueOf(arrayList41.add(sharePanelBtn18)));
                    }
                    SharePanelLine sharePanelLine18 = new SharePanelLine();
                    sharePanelLine18.LIZIZ(arrayList41);
                    arrayList40.add(sharePanelLine18);
                    listEmptyList = arrayList40;
                } else {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                sharePanelFuncConfig3.LIZIZ(listEmptyList);
                sharePanelFuncConfig2 = sharePanelFuncConfig3;
            }
            List<SharePanelLine> listLIZ = sharePanelFuncConfig2.LIZ();
            if (listLIZ != null) {
                for (SharePanelLine sharePanelLine19 : listLIZ) {
                    ArrayList arrayList43 = new ArrayList();
                    List<SharePanelBtn> listLIZ2 = sharePanelLine19.LIZ();
                    if (listLIZ2 != null) {
                        for (SharePanelBtn sharePanelBtn19 : listLIZ2) {
                            String key = sharePanelBtn19.getKey();
                            if (key != null) {
                                AbstractC1089880eMJ abstractC1089880eMJLIZ = ShareFunctionManager.LIZ(key);
                                if (C1748690vUu.LIZ(sharePanelBtn19.LIZJ()) && abstractC1089880eMJLIZ != null) {
                                    String strLIZJ = sharePanelBtn19.LIZJ();
                                    if (strLIZJ == null) {
                                        strLIZJ = "";
                                    }
                                    abstractC1089880eMJLIZ.LIZLLL = strLIZJ;
                                }
                                if (C1748690vUu.LIZ(sharePanelBtn19.LIZIZ()) && abstractC1089880eMJLIZ != null) {
                                    abstractC1089880eMJLIZ.LIZIZ = sharePanelBtn19.LIZIZ();
                                }
                                if (C1748690vUu.LIZ(sharePanelBtn19.LIZ())) {
                                    if (abstractC1089880eMJLIZ != null) {
                                        abstractC1089880eMJLIZ.LIZJ = sharePanelBtn19.LIZ();
                                        arrayList43.add(abstractC1089880eMJLIZ);
                                    }
                                } else if (abstractC1089880eMJLIZ != null) {
                                    arrayList43.add(abstractC1089880eMJLIZ);
                                }
                            }
                        }
                    }
                    arrayList.add(arrayList43);
                }
            }
            ArrayList arrayList44 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                List list18 = (List) it.next();
                ArrayList arrayList45 = new ArrayList();
                int i = 0;
                for (Object obj : list18) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AbstractC1089880eMJ abstractC1089880eMJ = (AbstractC1089880eMJ) obj;
                    C1088100eJR c1088100eJR = new C1088100eJR();
                    c1088100eJR.LIZ = shareConfig.LIZIZ;
                    c1088100eJR.LIZLLL = shareConfig;
                    c1088100eJR.LIZIZ = context;
                    c1088100eJR.LIZJ = this;
                    c1088100eJR.LJFF = i;
                    if (shareConfig.LJIIIIZZ) {
                        c1088100eJR.LJ = ChannelUiKey.LANDSCAPE_UI_TYPE_V2.getKey();
                    }
                    abstractC1089880eMJ.getClass();
                    abstractC1089880eMJ.LIZ = c1088100eJR;
                    i = i2;
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list18);
                Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(shareConfig.LIZIZ);
                if (awemeExtractAwemeFromSharePackage == null) {
                    awemeExtractAwemeFromSharePackage = new Aweme();
                }
                C1089460eLd.LIZ(mutableList, awemeExtractAwemeFromSharePackage, shareConfig);
                ArrayList arrayList46 = new ArrayList();
                for (Object obj2 : mutableList) {
                    if (((AbstractC1089880eMJ) obj2).LIZ()) {
                        arrayList46.add(obj2);
                    }
                }
                ArrayList arrayList47 = new ArrayList();
                Iterator it2 = arrayList46.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    AbstractC1089880eMJ abstractC1089880eMJ2 = (AbstractC1089880eMJ) next;
                    if (!shareConfig.LIZLLL || !c1089740eM5.a.contains(abstractC1089880eMJ2.LJII())) {
                        arrayList47.add(next);
                    }
                }
                ArrayList arrayList48 = new ArrayList();
                Iterator it3 = arrayList47.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (!shareConfig.LJFF.contains(((AbstractC1089880eMJ) next2).LJII())) {
                        arrayList48.add(next2);
                    }
                }
                Iterator it4 = arrayList48.iterator();
                int i3 = 0;
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    AbstractC1089880eMJ abstractC1089880eMJ3 = (AbstractC1089880eMJ) next3;
                    abstractC1089880eMJ3.LIZ.LJI = i3;
                    arrayList45.add(abstractC1089880eMJ3);
                    i3 = i4;
                }
                arrayList44.add(arrayList45);
            }
            MutableLiveData<List<List<AbstractC1089880eMJ>>> mutableLiveData = c1089740eM5.c;
            ArrayList arrayList49 = new ArrayList();
            Iterator it5 = arrayList44.iterator();
            while (it5.hasNext()) {
                Object next4 = it5.next();
                if (!((List) next4).isEmpty()) {
                    arrayList49.add(next4);
                }
            }
            mutableLiveData.setValue(arrayList49);
        }
        if (C1089900eML.c <= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadStartTime=");
            sb.append(C1089900eML.c);
            sb.append(", startShowPanelTime=");
            sb.append(C1089900eML.d);
            IMLog.LIZJ(StringBuilderCache.release(sb));
        } else {
            C1089900eML.h = SystemClock.uptimeMillis();
        }
        this.isDismissed = false;
        if (getFunctionLine() == 2) {
            this.sharePanelConfig.LJIL = false;
        }
        initView();
        initFunctionView();
        initObserver();
        initListener();
        initConfig();
        fixEmojiPanel();
        resolveNestedScroll();
    }

    public View getRootView() {
        return findViewById(R.id.root);
    }

    public SharePackage getSharePackage() {
        return this.sharePanelConfig.LIZIZ;
    }

    private final boolean getEnableBigEmoji() {
        return ((Boolean) this.enableBigEmoji$delegate.getValue()).booleanValue();
    }

    private final boolean getNeedAnim() {
        return ((Boolean) this.needAnim$delegate.getValue()).booleanValue();
    }

    public final FrameLayout getDialogBottomSheet() {
        return (FrameLayout) findViewById(R.id.ehu);
    }

    public final boolean getSupportVert() {
        return ((Boolean) this.supportVert$delegate.getValue()).booleanValue();
    }

    public final void onDestroy() {
        InterfaceC1090110eMg interfaceC1090110eMg = this.postscriptComponent;
        if (interfaceC1090110eMg != null) {
            interfaceC1090110eMg.onDestroy();
        }
        InterfaceC1082490eAO interfaceC1082490eAO = this.contactListComponent;
        if (interfaceC1082490eAO != null) {
            interfaceC1082490eAO.onDestroy();
        }
    }

    private final void disableBehavior() {
        CoordinatorLayout.LayoutParams layoutParams;
        FrameLayout dialogBottomSheet = getDialogBottomSheet();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (dialogBottomSheet != null) {
            layoutParams2 = dialogBottomSheet.getLayoutParams();
        }
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            LockableBottomSheetBehavior lockableBottomSheetBehavior = new LockableBottomSheetBehavior();
            lockableBottomSheetBehavior.a = true;
            layoutParams.setBehavior(lockableBottomSheetBehavior);
        }
    }

    private final /* synthetic */ <T> T getBehavior() {
        CoordinatorLayout.LayoutParams layoutParams;
        FrameLayout dialogBottomSheet = getDialogBottomSheet();
        T t2 = null;
        if (dialogBottomSheet == null) {
            return null;
        }
        ViewGroup.LayoutParams layoutParams2 = dialogBottomSheet.getLayoutParams();
        if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
            t2 = (T) layoutParams.getBehavior();
        }
        Intrinsics.reifiedOperationMarker(2, "T");
        return t2;
    }

    private final void initListener() {
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 2945));
        }
        setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: X.04pb
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                InterfaceC1090110eMg postscriptComponent;
                if (keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 4 || (postscriptComponent = this.a.getPostscriptComponent()) == null) {
                    return false;
                }
                return postscriptComponent.onBackPressed();
            }
        });
    }

    public final int getFunctionLine() {
        MutableLiveData<List<List<AbstractC1089880eMJ>>> mutableLiveData;
        List<List<AbstractC1089880eMJ>> value;
        C1089740eM5 c1089740eM5 = this.sharePanelViewModel;
        if (c1089740eM5 != null && (mutableLiveData = c1089740eM5.c) != null && (value = mutableLiveData.getValue()) != null) {
            return value.size();
        }
        return 0;
    }

    public final void initObserver() {
        MutableLiveData<List<List<AbstractC1089880eMJ>>> mutableLiveData;
        C1089740eM5 c1089740eM5 = this.sharePanelViewModel;
        if (c1089740eM5 != null && (mutableLiveData = c1089740eM5.c) != null) {
            mutableLiveData.observe(this.fragment, new C1310304xm(new ALambdaS908S0100000_24(this, 530)));
        }
    }

    private final CoordinatorLayout.Behavior<?> createNestScrollBehavior() {
        MultiNestedBottomSheetBehavior multiNestedBottomSheetBehavior = new MultiNestedBottomSheetBehavior();
        DisplayUtil.ScreenType screenType = DisplayUtil.LIZ;
        multiNestedBottomSheetBehavior.setPeekHeight(DisplayUtil.LIZIZ(getContext()));
        multiNestedBottomSheetBehavior.setFitToContents(true);
        multiNestedBottomSheetBehavior.j = true;
        multiNestedBottomSheetBehavior.k = true;
        multiNestedBottomSheetBehavior.u = new AbstractC1090160eMl() { // from class: X.0eMb
            @Override // X.AbstractC1090160eMl
            public final void LIZ(View bottomSheet) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.AbstractC1090160eMl
            public final void LIZIZ(View p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i == 5) {
                    this.LIZ.cancel();
                }
            }
        };
        return multiNestedBottomSheetBehavior;
    }

    private final CoordinatorLayout.Behavior<?> createNotSupportDragBehavior() {
        DisableNestScrollBehavior disableNestScrollBehavior = new DisableNestScrollBehavior();
        DisplayUtil.ScreenType screenType = DisplayUtil.LIZ;
        disableNestScrollBehavior.setPeekHeight(DisplayUtil.LIZIZ(getContext()));
        disableNestScrollBehavior.setFitToContents(true);
        disableNestScrollBehavior.setHideable(true);
        disableNestScrollBehavior.setSkipCollapsed(true);
        disableNestScrollBehavior.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0eMW
            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onSlide(View bottomSheet, float f) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
            public final void onStateChanged(View p0, int i) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                if (i == 5) {
                    this.LIZ.cancel();
                }
            }
        });
        return disableNestScrollBehavior;
    }

    private final int getLayoutId() {
        boolean z = true;
        if (!((C1846490y2e) IMSharePanelPostScriptUIOpt.LIZIZ.getValue()).LIZIZ() || IMSharePanelPostScriptUIOpt.LIZIZ() || this.sharePanelConfig.LJIIIIZZ) {
            z = false;
        }
        if (getSupportVert()) {
            return R.layout.__res_0x7f0d1fb3;
        }
        if (z) {
            return R.layout.__res_0x7f0d1fb5;
        }
        if (getNeedAnim()) {
            return R.layout.__res_0x7f0d1fb1;
        }
        return R.layout.__res_0x7f0d1fb2;
    }

    private final void initConfig() {
        View view;
        View view2;
        if (this.sharePanelConfig.LJJIIJ) {
            disableBehavior();
        }
        this.sharePanelConfig.getClass();
        if (this.sharePanelConfig.LJII && (view2 = this.divider) != null) {
            view2.setBackgroundResource(R.color.__res_0x7f0610ce);
        }
        if (!this.sharePanelConfig.LIZJ && (view = this.divider) != null) {
            view.setVisibility(8);
        }
    }

    private final void fixEmojiPanel() {
        InterfaceC1090110eMg interfaceC1090110eMg;
        CoordinatorLayout.Behavior behavior;
        CoordinatorLayout.LayoutParams layoutParams;
        if ((!getSupportVert() || ((C1089980eMT) IMAbSharePanelVerticalExp.LIZIZ.getValue()).LIZLLL() != 1) && ImShareInputEmoticonExp.LIZ()) {
            FrameLayout dialogBottomSheet = getDialogBottomSheet();
            CoordinatorLayout.Behavior behavior2 = null;
            if (dialogBottomSheet != null) {
                ViewGroup.LayoutParams layoutParams2 = dialogBottomSheet.getLayoutParams();
                if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                    behavior = layoutParams.getBehavior();
                } else {
                    behavior = null;
                }
                if (behavior instanceof BottomSheetBehavior) {
                    behavior2 = behavior;
                }
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) behavior2;
                if (bottomSheetBehavior != null) {
                    bottomSheetBehavior.setSkipCollapsed(true);
                }
            }
            View view = this.dialogRootView;
            if (view != null && (interfaceC1090110eMg = this.postscriptComponent) != null) {
                interfaceC1090110eMg.LIZIZ(view);
            }
        }
    }

    private final void resolveNestedScroll() {
        CoordinatorLayout.LayoutParams layoutParams;
        if (getSupportVert()) {
            View viewFindViewById = findViewById(R.id.ehu);
            ViewGroup.LayoutParams layoutParams2 = null;
            if (viewFindViewById != null) {
                layoutParams2 = viewFindViewById.getLayoutParams();
            }
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                if (((C1089980eMT) IMAbSharePanelVerticalExp.LIZIZ.getValue()).LIZLLL() == 1) {
                    layoutParams.setBehavior(createNestScrollBehavior());
                } else {
                    layoutParams.setBehavior(createNotSupportDragBehavior());
                }
            }
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewFindViewById, new View.OnTouchListener() { // from class: X.0eMk
                    @Override // android.view.View.OnTouchListener
                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                        return true;
                    }
                });
            }
            View viewFindViewById2 = findViewById(R.id.v9__res_0x7f0a9185);
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 2946));
            }
        }
    }

    private final void wrapAndSetContentView() {
        if (getFunctionLine() == 2) {
            C1846710y30.LIZ.getClass();
            C1846710y30.LIZIZ = false;
        } else {
            C1846710y30 c1846710y30 = C1846710y30.LIZ;
            boolean z = this.sharePanelConfig.LJIL;
            c1846710y30.getClass();
            C1846710y30.LIZIZ = z;
        }
        int layoutId = getLayoutId();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Context contextLJIILL = ZoomUtils.LJIILL(context, C1846710y30.LIZ, true);
        View viewInflate = LayoutInflater.from(contextLJIILL).inflate(layoutId, (ViewGroup) null);
        if (layoutId == R.layout.__res_0x7f0d1fb3) {
            getDelegate().setContentView(viewInflate);
            this.dialogInitHeightAndState = TuplesKt.to(Integer.valueOf(contextLJIILL.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706ce)), Integer.valueOf(DIALOG_HEIGHT_INIT_STATUS));
            FrameLayout dialogBottomSheet = getDialogBottomSheet();
            if (dialogBottomSheet != null) {
                IMViewExtKt.LIZIZ(dialogBottomSheet, this.dialogInitHeightAndState.getFirst().intValue());
                return;
            }
            return;
        }
        setContentView(viewInflate);
    }

    public C1082370eAC initContactListConfig() {
        C1082440eAJ c1082440eAJ = new C1082440eAJ();
        c1082440eAJ.LIZ = this.contactListContainer;
        c1082440eAJ.LIZLLL = getSharePackage();
        c1082440eAJ.LIZIZ = this.fragment;
        c1082440eAJ.LJFF = true;
        C1089860eMH c1089860eMH = this.sharePanelConfig;
        c1082440eAJ.LIZJ = c1089860eMH.LIZJ;
        c1082440eAJ.LJIILL = false;
        c1082440eAJ.LJI = c1089860eMH.LJJ;
        c1082440eAJ.LJIJ = c1089860eMH.LJIL;
        c1082440eAJ.LJIILJJIL = new C1082380eAD(10, 16, 6, 10);
        C1082400eAF c1082400eAF = new C1082400eAF();
        c1082400eAF.LIZIZ = true;
        c1082400eAF.LIZJ = true;
        c1082400eAF.LJ = new C1082380eAD(20, 8, 14, 8);
        c1082400eAF.LIZLLL = 15.0f;
        C1082390eAE params = c1082400eAF.LIZ();
        Intrinsics.checkNotNullParameter(params, "params");
        c1082440eAJ.LJII = params;
        C1089860eMH c1089860eMH2 = this.sharePanelConfig;
        c1082440eAJ.LJIIL = c1089860eMH2.LIZ;
        c1082440eAJ.LJIIIZ = c1089860eMH2.LJ;
        c1082440eAJ.LJIIIIZZ = new InterfaceC1034380cun() { // from class: X.0eMC
            @Override // X.InterfaceC1034380cun
            public final void LIZIZ(IMContact iMContact, boolean z) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onScrollStateChanged(int i) {
            }

            @Override // X.InterfaceC1034380cun
            public final void onCancelClick() {
                String str;
                this.LIZ.dismiss();
                SharePackage sharePackage = this.LIZ.getSharePanelConfig().LIZIZ;
                if (sharePackage != null) {
                    SharePanelDialog sharePanelDialog = this.LIZ;
                    IImShareCallback iImShareCallback = sharePanelDialog.getSharePanelConfig().LJ;
                    if (iImShareCallback != null) {
                        iImShareCallback.onShareCancel(sharePackage);
                    }
                    C1089740eM5 sharePanelViewModel = sharePanelDialog.getSharePanelViewModel();
                    if (sharePanelViewModel == null || (str = sharePanelViewModel.b) == null) {
                        str = "";
                    }
                    new C1848570y60(sharePackage, str, null, 0, "close", false, true, "select", null, 604).report();
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZLLL(boolean z) {
                boolean z2;
                if (z) {
                    IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                    SharePackage sharePackage = this.LIZ.getSharePackage();
                    C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(this.LIZ.getFragment());
                    if (c1034450cuuLIZ != null && !c1034450cuuLIZ.g) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    iShareFeedServiceLJJI.LJIIJ("show", "friend", sharePackage, z2);
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZ(List<IMContact> list) throws Resources.NotFoundException {
                int iLJI;
                int i;
                int i2;
                int i3 = 1;
                if (list != null && !list.isEmpty()) {
                    View dialogRootView = this.LIZ.getDialogRootView();
                    if (this.LIZ.getSupportVert() && dialogRootView != null) {
                        Context context = dialogRootView.getContext();
                        SharePanelDialog sharePanelDialog = this.LIZ;
                        Intrinsics.checkNotNull(context);
                        int size = list.size();
                        C1089980eMT c1089980eMT = IMAbSharePanelVerticalExp.LIZ;
                        int iLIZ = IMAbSharePanelVerticalExp.LIZ(this.LIZ.getSharePanelConfig().LIZ);
                        Intrinsics.checkNotNullParameter(context, "context");
                        try {
                            int i4 = size / iLIZ;
                            if (size % iLIZ <= 0) {
                                i3 = 0;
                            }
                            int iMin = Math.min(3, i4 + i3);
                            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f0706ce);
                            if (iLIZ == 4) {
                                i = R.dimen.__res_0x7f0706c9;
                            } else {
                                i = R.dimen.__res_0x7f0706c8;
                            }
                            int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(i);
                            if (iMin >= 3) {
                                i2 = (int) (dimensionPixelSize2 * (iMin - 0.7d));
                            } else {
                                i2 = dimensionPixelSize2 * iMin;
                            }
                            iLJI = dimensionPixelSize + i2;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.aw.only.sha3.ut.SharePanelUtil", "calVertDialogHeight", "java/lang/Exception", ProfileManager.VERSION);
                            C559630LqQ.LJI(e, false, false, 14);
                            iLJI = ZoomUtils.LJI(context, 484);
                        }
                        sharePanelDialog.dialogInitHeightAndState = TuplesKt.to(Integer.valueOf(iLJI), Integer.valueOf(SharePanelDialog.DIALOG_HEIGHT_MEASURED_STATUS));
                        FrameLayout dialogBottomSheet = this.LIZ.getDialogBottomSheet();
                        if (dialogBottomSheet != null) {
                            IMViewExtKt.LIZIZ(dialogBottomSheet, this.LIZ.dialogInitHeightAndState.getFirst().intValue());
                            return;
                        }
                        return;
                    }
                    return;
                }
                View view = this.LIZ.divider;
                if (view != null) {
                    view.setVisibility(8);
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LIZJ(IMShareContactType itemType, IMContact iMContact) {
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                IImShareCallback iImShareCallback = this.LIZ.getSharePanelConfig().LJ;
                if (iImShareCallback != null) {
                    iImShareCallback.onPanelHeadClick(false, iMContact, itemType.getKey());
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LJFF(IMContact iMContact, String str) {
                C1089740eM5 sharePanelViewModel;
                if (str != null && (sharePanelViewModel = this.LIZ.getSharePanelViewModel()) != null && !((ArrayList) sharePanelViewModel.g).contains(str)) {
                    ((ArrayList) sharePanelViewModel.g).add(str);
                }
            }

            @Override // X.InterfaceC1034380cun
            public final void LJ(IMShareContactType itemType, IMContact iMContact) {
                boolean z;
                IImShareCallback iImShareCallback;
                Intrinsics.checkNotNullParameter(itemType, "itemType");
                IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
                SharePackage sharePackage = this.LIZ.getSharePackage();
                C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(this.LIZ.getFragment());
                if (c1034450cuuLIZ != null && !c1034450cuuLIZ.g) {
                    z = true;
                } else {
                    z = false;
                }
                iShareFeedServiceLJJI.LJIIJ("click", "friend", sharePackage, z);
                if (iMContact != null) {
                    SharePanelDialog sharePanelDialog = this.LIZ;
                    IImShareCallback iImShareCallback2 = sharePanelDialog.getSharePanelConfig().LJ;
                    if (iImShareCallback2 != null) {
                        iImShareCallback2.onPanelHeadClick(true, iMContact, itemType.getKey());
                    }
                    IImShareCallback iImShareCallback3 = sharePanelDialog.getSharePanelConfig().LJ;
                    if (iImShareCallback3 != null) {
                        iImShareCallback3.onContactSelect(iMContact);
                    }
                }
                if (IMShareContactType.RECENT != itemType && (IMShareContactType.WECHAT == itemType || C1081650e92.LIZ(itemType))) {
                    this.LIZ.dismiss();
                }
                SharePackage sharePackage2 = this.LIZ.getSharePanelConfig().LIZIZ;
                if (sharePackage2 != null && (iImShareCallback = this.LIZ.getSharePanelConfig().LJ) != null) {
                    iImShareCallback.onChannelShare(itemType.getKey(), sharePackage2);
                }
            }
        };
        return c1082440eAJ.LIZ();
    }

    public C1846430y2Y initPostScriptConfig() {
        final Ref.IntRef intRef = new Ref.IntRef();
        final Ref.IntRef intRef2 = new Ref.IntRef();
        C1846420y2X c1846420y2X = new C1846420y2X();
        c1846420y2X.LIZ = this.postScriptContainer;
        c1846420y2X.LIZJ = getSharePackage();
        c1846420y2X.LIZIZ = this.fragment;
        C1089860eMH c1089860eMH = this.sharePanelConfig;
        c1846420y2X.LJI = c1089860eMH.LJJ;
        c1846420y2X.LJIILLIIL = c1089860eMH.LJIL;
        c1846420y2X.LJIJ = true;
        c1846420y2X.LJIIJ = c1089860eMH.LJ;
        c1846420y2X.LJIJI = c1089860eMH.LJIIIZ;
        c1846420y2X.LJIL = c1089860eMH.LJJII;
        c1846420y2X.LJIJJ = c1089860eMH.LIZ;
        c1846420y2X.LJIIIZ = new AbstractC1844090xym() { // from class: X.0eME
            public Animator LIZ;

            @Override // X.AbstractC1844090xym
            public final void LIZLLL() {
                IImShareCallback iImShareCallback;
                this.LIZIZ.dismiss();
                SharePackage sharePackage = this.LIZIZ.getSharePanelConfig().LIZIZ;
                if (sharePackage != null && (iImShareCallback = this.LIZIZ.getSharePanelConfig().LJ) != null) {
                    iImShareCallback.onShareCancel(sharePackage);
                }
            }

            @Override // X.AbstractC1844090xym
            public final boolean LIZ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                return this.LIZIZ.shareDataReady();
            }

            @Override // X.AbstractC1844090xym
            public final boolean LIZIZ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                return this.LIZIZ.shareDataReady();
            }

            @Override // X.AbstractC1844090xym
            public final void LIZJ(List<? extends IMContact> toIMContact) {
                Intrinsics.checkNotNullParameter(toIMContact, "toIMContact");
                DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
                this.LIZIZ.dismiss();
            }

            @Override // X.AbstractC1844090xym
            public final void LJ(boolean z) {
                this.LIZIZ.getSharePanelConfig().LJIIJJI = z;
                View contactAndFirstFunSpaceView = this.LIZIZ.getContactAndFirstFunSpaceView();
                RecyclerView firstLineFunctionRv = this.LIZIZ.getFirstLineFunctionRv();
                if (!z) {
                    Animator animator = this.LIZ;
                    if (animator != null) {
                        animator.cancel();
                    }
                    ViewGroup postScriptContainer = this.LIZIZ.getPostScriptContainer();
                    if (postScriptContainer != null) {
                        postScriptContainer.setVisibility(8);
                    }
                    if (IMSharePanelPostScriptUIOpt.LIZ() && contactAndFirstFunSpaceView != null && firstLineFunctionRv != null) {
                        Lazy lazy = SharePanelAnimUtil.LIZ;
                        SharePanelAnimUtil.LIZ(0, contactAndFirstFunSpaceView);
                        SharePanelAnimUtil.LIZIZ(firstLineFunctionRv, true);
                        return;
                    }
                    return;
                }
                if (IMSharePanelPostScriptUIOpt.LIZ() && contactAndFirstFunSpaceView != null && firstLineFunctionRv != null) {
                    Lazy lazy2 = SharePanelAnimUtil.LIZ;
                    Context context = this.LIZIZ.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(contactAndFirstFunSpaceView.getHeight(), ZoomUtils.LJI(context, SharePanelDialog.ANIM_SPACE_VIEW_HEIGHT_DP));
                    valueAnimatorOfInt.setDuration(150L);
                    valueAnimatorOfInt.setInterpolator((InterpolatorC699100RNp) SharePanelAnimUtil.LIZ.getValue());
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS189S0100000_1(contactAndFirstFunSpaceView, 351));
                    valueAnimatorOfInt.start();
                    Intrinsics.checkNotNull(valueAnimatorOfInt);
                    this.LIZ = valueAnimatorOfInt;
                    SharePanelAnimUtil.LIZIZ(firstLineFunctionRv, false);
                    Animator animator2 = this.LIZ;
                    if (animator2 == null) {
                        return;
                    }
                    final SharePanelDialog sharePanelDialog = this.LIZIZ;
                    final Ref.IntRef intRef3 = intRef2;
                    final Ref.IntRef intRef4 = intRef;
                    TimonTransmit.android_animation_Animator_addListener(animator2, new Animator.AnimatorListener() { // from class: X.0eMP
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator3) {
                            Intrinsics.checkNotNullParameter(animator3, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator3) {
                            Intrinsics.checkNotNullParameter(animator3, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator3) {
                            Intrinsics.checkNotNullParameter(animator3, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator3) {
                            Intrinsics.checkNotNullParameter(animator3, "animator");
                            IMLog2.LIZ(IMModuleTag.NEW_SHARE_PANEL, "liftDialogPanel anim end", null);
                            ViewGroup postScriptContainer2 = sharePanelDialog.getPostScriptContainer();
                            if (postScriptContainer2 != null) {
                                postScriptContainer2.setVisibility(0);
                            }
                            ViewGroup postScriptContainer3 = sharePanelDialog.getPostScriptContainer();
                            if (postScriptContainer3 != null) {
                                final Ref.IntRef intRef5 = intRef3;
                                final SharePanelDialog sharePanelDialog2 = sharePanelDialog;
                                final Ref.IntRef intRef6 = intRef4;
                                TimonTransmit.android_view_View_post(postScriptContainer3, new Runnable() { // from class: X.0eMU
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        int height;
                                        Ref.IntRef intRef7 = intRef5;
                                        ViewGroup postScriptContainer4 = sharePanelDialog2.getPostScriptContainer();
                                        int height2 = 0;
                                        if (postScriptContainer4 != null) {
                                            height = postScriptContainer4.getHeight();
                                        } else {
                                            height = 0;
                                        }
                                        intRef7.element = height;
                                        Ref.IntRef intRef8 = intRef6;
                                        ViewGroup contactListContainer = sharePanelDialog2.getContactListContainer();
                                        if (contactListContainer != null) {
                                            height2 = contactListContainer.getHeight();
                                        }
                                        intRef8.element = height2;
                                    }
                                });
                            }
                        }
                    });
                    return;
                }
                ViewGroup postScriptContainer2 = this.LIZIZ.getPostScriptContainer();
                if (postScriptContainer2 != null) {
                    postScriptContainer2.setVisibility(0);
                }
                ViewGroup postScriptContainer3 = this.LIZIZ.getPostScriptContainer();
                if (postScriptContainer3 == null) {
                    return;
                }
                final Ref.IntRef intRef5 = intRef2;
                final SharePanelDialog sharePanelDialog2 = this.LIZIZ;
                final Ref.IntRef intRef6 = intRef;
                TimonTransmit.android_view_View_post(postScriptContainer3, new Runnable() { // from class: X.0eMV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int height;
                        Ref.IntRef intRef7 = intRef5;
                        ViewGroup postScriptContainer4 = sharePanelDialog2.getPostScriptContainer();
                        int height2 = 0;
                        if (postScriptContainer4 != null) {
                            height = postScriptContainer4.getHeight();
                        } else {
                            height = 0;
                        }
                        intRef7.element = height;
                        Ref.IntRef intRef8 = intRef6;
                        ViewGroup contactListContainer = sharePanelDialog2.getContactListContainer();
                        if (contactListContainer != null) {
                            height2 = contactListContainer.getHeight();
                        }
                        intRef8.element = height2;
                    }
                });
            }

            @Override // X.AbstractC1844090xym
            public final void LJFF(int i, boolean z, boolean z2) {
                int height;
                int iMin;
                int height2;
                InterfaceC1090110eMg postscriptComponent;
                InterfaceC1090110eMg postscriptComponent2;
                FrameLayout dialogBottomSheet = this.LIZIZ.getDialogBottomSheet();
                if (dialogBottomSheet == null) {
                    return;
                }
                if (this.LIZIZ.getSupportVert()) {
                    iMin = UIUtils.getScreenHeight(dialogBottomSheet.getContext());
                } else {
                    int screenHeight = UIUtils.getScreenHeight(dialogBottomSheet.getContext());
                    int i2 = intRef2.element;
                    ViewGroup contactListContainer = this.LIZIZ.getContactListContainer();
                    if (contactListContainer != null) {
                        height = contactListContainer.getHeight();
                    } else {
                        height = intRef.element;
                    }
                    iMin = Math.min(screenHeight, i2 + height + i);
                }
                IMModuleTag iMModuleTag = IMModuleTag.NEW_SHARE_PANEL;
                StringBuilder sb = new StringBuilder("showKeyBoard: ");
                sb.append(UIUtils.getScreenHeight(dialogBottomSheet.getContext()));
                sb.append(' ');
                sb.append(intRef2.element);
                sb.append(' ');
                ViewGroup contactListContainer2 = this.LIZIZ.getContactListContainer();
                if (contactListContainer2 != null) {
                    height2 = contactListContainer2.getHeight();
                } else {
                    height2 = intRef.element;
                }
                sb.append(height2);
                sb.append(' ');
                sb.append(i);
                IMLog2.LIZ(iMModuleTag, sb.toString(), null);
                if (z) {
                    this.LIZIZ.setPeekHeight(iMin);
                    if (this.LIZIZ.getFunctionLine() == 2 && (postscriptComponent2 = this.LIZIZ.getPostscriptComponent()) != null) {
                        postscriptComponent2.LIZLLL(UExKt.LIZIZ(8));
                    }
                } else {
                    if (this.LIZIZ.getFunctionLine() == 2 && (postscriptComponent = this.LIZIZ.getPostscriptComponent()) != null) {
                        postscriptComponent.LIZLLL(UExKt.LIZIZ(16));
                    }
                    if (z2) {
                        this.LIZIZ.setPeekHeight(iMin);
                    }
                }
                if (this.LIZIZ.getSupportVert()) {
                    if (!z && !z2) {
                        if (this.LIZIZ.dialogInitHeightAndState.getSecond().intValue() == SharePanelDialog.DIALOG_HEIGHT_MEASURED_STATUS) {
                            Lazy lazy = SharePanelAnimUtil.LIZ;
                            SharePanelAnimUtil.LIZ(this.LIZIZ.dialogInitHeightAndState.getFirst().intValue(), dialogBottomSheet);
                            return;
                        }
                        return;
                    }
                    IMViewExtKt.LIZIZ(dialogBottomSheet, iMin);
                }
            }
        };
        return c1846420y2X.LIZ();
    }

    private final void initView() {
        FrameLayout dialogBottomSheet;
        this.dialogRootView = getRootView();
        Window window = getWindow();
        if (window != null) {
            C853520XTn.LJIILL(window);
            window.setSoftInputMode(48);
        }
        View view = this.dialogRootView;
        if (view != null) {
            C811450Vlc.LIZ(this, view, true, true);
        }
        if (getSupportVert() && (dialogBottomSheet = getDialogBottomSheet()) != null) {
            dialogBottomSheet.setPadding(0, UIUtils.getStatusBarHeight(getContext()), 0, 0);
        }
        Observer<C21337418Vl> observer = this.topViewObserver;
        if (observer == null) {
            this.topViewObserver = new AObjectS162S0100000_24(this, 82);
        } else {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.observe(this.fragment, observer, false);
        }
        this.dialogShowTimeStamp = System.currentTimeMillis();
        this.contactListContainer = (ViewGroup) findViewById(R.id.ex__res_0x7f0a2438);
        this.postScriptContainer = (ViewGroup) findViewById(R.id.postscript_container);
        this.contactAndFirstFunSpaceView = findViewById(R.id.ex__res_0x7f0a2437);
        this.firstLineFunctionRv = (RecyclerView) findViewById(R.id.jo__res_0x7f0a4236);
        this.secondLineFunctionRv = (RecyclerView) findViewById(R.id.jpa);
        this.panelListContainer = (ConstraintLayout) findViewById(R.id.s2v);
        this.divider = findViewById(R.id.contact_list_divider);
        this.contactListComponent = IMProxy.get().getShareService().LJFF(initContactListConfig());
        this.postscriptComponent = IMProxy.get().getShareService().LJII(initPostScriptConfig());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        int size;
        String string;
        if (this.isDismissed) {
            return;
        }
        int size2 = 0;
        ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getShareService().LJIL(this, btm(), 3, this.sharePanelConfig.LIZIZ, "SharePanelDialog");
        C202371140g.LIZJ(C202371140g.LIZ, "video_share", 0L, null, 6);
        SharePackage sharePackage = this.sharePanelConfig.LIZIZ;
        if (sharePackage != null) {
            Bundle bundle = new Bundle();
            C1089740eM5 c1089740eM5 = this.sharePanelViewModel;
            if (c1089740eM5 != null) {
                size = ((ArrayList) c1089740eM5.g).size();
            } else {
                size = 0;
            }
            bundle.putInt("cell_cnt", size);
            C1089740eM5 c1089740eM52 = this.sharePanelViewModel;
            if (c1089740eM52 != null) {
                size2 = ((ArrayList) c1089740eM52.d).size();
            }
            bundle.putInt("button_cnt", size2);
            C1089740eM5 c1089740eM53 = this.sharePanelViewModel;
            if (c1089740eM53 == null || (string = c1089740eM53.d.toString()) == null) {
                string = "";
            }
            bundle.putString("button_list", string);
            IImShareCallback iImShareCallback = this.sharePanelConfig.LJ;
            if (iImShareCallback != null) {
                iImShareCallback.onDismiss(Long.valueOf(System.currentTimeMillis() - this.dialogShowTimeStamp), sharePackage, this.inContext, bundle);
            }
        }
        View view = this.dialogRootView;
        if (view != null) {
            KeyboardUtils.dismissKeyboard(view);
        }
        super.dismiss();
        this.isDismissed = true;
        Observer<C21337418Vl> observer = this.topViewObserver;
        if (observer != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(observer);
        }
        this.topViewObserver = null;
        C1088190eJa.LIZIZ.LJ(this.inContext);
    }

    private final void initFunctionView() {
        String str;
        final int iLIZIZ;
        final int iLIZIZ2;
        this.firstLineFunctionAdapter = new C1089890eMK(this.sharePanelConfig, this.sharePanelViewModel, this.firstLineFunctionRv);
        this.firstLineLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        RecyclerView recyclerView = this.firstLineFunctionRv;
        if (recyclerView != null) {
            recyclerView.setAdapter(this.firstLineFunctionAdapter);
        }
        RecyclerView recyclerView2 = this.firstLineFunctionRv;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(this.firstLineLayoutManager);
        }
        RecyclerView recyclerView3 = this.firstLineFunctionRv;
        if (recyclerView3 != null) {
            if (this.sharePanelConfig.LJIL) {
                iLIZIZ2 = UExKt.LIZIZ(6);
            } else {
                iLIZIZ2 = UExKt.LIZIZ(12);
            }
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ2) { // from class: X.08k6
                public final int a;
                public final int b = -1;

                {
                    this.a = iLIZIZ2;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getItemOffsets position ");
                    sb.append(childAdapterPosition);
                    sb.append(' ');
                    sb.append(childAdapterPosition);
                    CrashlyticsWrapper.log("FunctionItemDecoration", StringBuilderCache.release(sb));
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition < itemCount - 1) {
                        outRect.right = this.a;
                    }
                    if (childAdapterPosition == 0 && (i = this.b) != -1) {
                        outRect.left = i;
                    }
                }
            });
        }
        RecyclerView recyclerView4 = this.firstLineFunctionRv;
        if (recyclerView4 != null) {
            recyclerView4.addOnScrollListener(new ASListenerS15S0100000_24(this, 9));
        }
        RecyclerView recyclerView5 = this.firstLineFunctionRv;
        if (recyclerView5 != null) {
            recyclerView5.addOnItemTouchListener(new C858520XfL() { // from class: X.0XfO
                @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e.getAction() == 2) {
                        rv.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    return super.onInterceptTouchEvent(rv, e);
                }
            });
        }
        this.secondLineFunctionAdapter = new C1089890eMK(this.sharePanelConfig, this.sharePanelViewModel, this.secondLineFunctionRv);
        this.secondLineLayoutManager = new LinearLayoutManager(getContext(), 0, false);
        RecyclerView recyclerView6 = this.secondLineFunctionRv;
        if (recyclerView6 != null) {
            recyclerView6.setAdapter(this.secondLineFunctionAdapter);
        }
        RecyclerView recyclerView7 = this.secondLineFunctionRv;
        if (recyclerView7 != null) {
            recyclerView7.setLayoutManager(this.secondLineLayoutManager);
        }
        RecyclerView recyclerView8 = this.secondLineFunctionRv;
        if (recyclerView8 != null) {
            if (this.sharePanelConfig.LJIL) {
                iLIZIZ = UExKt.LIZIZ(6);
            } else {
                iLIZIZ = UExKt.LIZIZ(12);
            }
            recyclerView8.addItemDecoration(new RecyclerView.ItemDecoration(iLIZIZ) { // from class: X.08k6
                public final int a;
                public final int b = -1;

                {
                    this.a = iLIZIZ;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    int i;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getItemOffsets position ");
                    sb.append(childAdapterPosition);
                    sb.append(' ');
                    sb.append(childAdapterPosition);
                    CrashlyticsWrapper.log("FunctionItemDecoration", StringBuilderCache.release(sb));
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition < itemCount - 1) {
                        outRect.right = this.a;
                    }
                    if (childAdapterPosition == 0 && (i = this.b) != -1) {
                        outRect.left = i;
                    }
                }
            });
        }
        RecyclerView recyclerView9 = this.secondLineFunctionRv;
        if (recyclerView9 != null) {
            recyclerView9.addOnScrollListener(new ASListenerS15S0100000_24(this, 10));
        }
        RecyclerView recyclerView10 = this.secondLineFunctionRv;
        if (recyclerView10 != null) {
            recyclerView10.addOnItemTouchListener(new C858520XfL() { // from class: X.0XfP
                @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e.getAction() == 2) {
                        rv.getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    return super.onInterceptTouchEvent(rv, e);
                }
            });
        }
        C1089740eM5 c1089740eM5 = this.sharePanelViewModel;
        if (c1089740eM5 == null || (str = c1089740eM5.b) == null) {
            str = "share_2row_panel";
        }
        List<C1089970eMS> channelList = this.firstLineFunctionList;
        List<C1089970eMS> actionList = this.secondLineFunctionList;
        C1089860eMH c1089860eMH = this.sharePanelConfig;
        int i = c1089860eMH.LJIIJ;
        boolean z = c1089860eMH.LJIIIIZZ;
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        Intrinsics.checkNotNullParameter(actionList, "actionList");
        ArrayList arrayList = new ArrayList();
        Iterator<C1089970eMS> it = channelList.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().LIZ.LJII());
        }
        Iterator<C1089970eMS> it2 = actionList.iterator();
        while (it2.hasNext()) {
            arrayList.add(it2.next().LIZ.LJII());
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("panel_name", str);
        eventMapBuilderNewBuilder.appendParam("channel_keys", arrayList.toString());
        eventMapBuilderNewBuilder.appendParam("schema_type", i);
        eventMapBuilderNewBuilder.appendParam("is_land", z ? 1 : 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_share_channel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.share.aweme.only.mob.UgShareReportHelper", "com.ss.android.ugc.aweme.im.share.aweme.only.mob.UgShareReportHelper", "reportChannels", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;IZ)V", "0");
    }

    public final void setContactAndFirstFunSpaceView(View view) {
        this.contactAndFirstFunSpaceView = view;
    }

    public final void setContactListContainer(ViewGroup viewGroup) {
        this.contactListContainer = viewGroup;
    }

    public final void setDialogRootView(View view) {
        this.dialogRootView = view;
    }

    public final void setFirstLineFunctionRv(RecyclerView recyclerView) {
        this.firstLineFunctionRv = recyclerView;
    }

    public final void setPanelListContainer(ConstraintLayout constraintLayout) {
        this.panelListContainer = constraintLayout;
    }

    public final void setPostScriptContainer(ViewGroup viewGroup) {
        this.postScriptContainer = viewGroup;
    }

    public final void setPostscriptComponent(InterfaceC1090110eMg interfaceC1090110eMg) {
        this.postscriptComponent = interfaceC1090110eMg;
    }

    public final void setSecondLineFunctionRv(RecyclerView recyclerView) {
        this.secondLineFunctionRv = recyclerView;
    }

    public final void setSharePanelViewModel(C1089740eM5 c1089740eM5) {
        this.sharePanelViewModel = c1089740eM5;
    }

    public final void onTopViewStateChange(C21337418Vl c21337418Vl) {
        if (c21337418Vl != null && c21337418Vl.LIZ) {
            dismiss();
        }
    }

    public void addPanelShowEvent(String panelName) {
        Intrinsics.checkNotNullParameter(panelName, "panelName");
        C1034450cuu c1034450cuuLIZ = C1066630dko.LIZ(this.fragment);
        if (c1034450cuuLIZ != null) {
            c1034450cuuLIZ.h = panelName;
        }
        C1089740eM5 c1089740eM5 = this.sharePanelViewModel;
        if (c1089740eM5 != null) {
            c1089740eM5.b = panelName;
        }
        SharePackage sharePackage = getSharePackage();
        if (sharePackage != null) {
            new C1848560y5z(sharePackage, panelName).report();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (!this.isDismissed) {
            try {
                return super.dispatchTouchEvent(ev);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sha.aw.only.sha3.ui.SharePanelDialog", "dis2toe", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "SharePanelDialog", "dispatchTouchEvent error " + e);
            }
        }
        return false;
    }

    public final void setPeekHeight(int i) {
        CoordinatorLayout.Behavior behavior;
        CoordinatorLayout.LayoutParams layoutParams;
        FrameLayout dialogBottomSheet = getDialogBottomSheet();
        CoordinatorLayout.Behavior behavior2 = null;
        if (dialogBottomSheet != null) {
            ViewGroup.LayoutParams layoutParams2 = dialogBottomSheet.getLayoutParams();
            if ((layoutParams2 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams2) != null) {
                behavior = layoutParams.getBehavior();
            } else {
                behavior = null;
            }
            if (behavior instanceof CoordinatorLayout.Behavior) {
                behavior2 = behavior;
            }
        }
        if (behavior2 instanceof MultiNestedBottomSheetBehavior) {
            ((MultiNestedBottomSheetBehavior) behavior2).setPeekHeight(i);
        } else {
            if (!(behavior2 instanceof BottomSheetBehavior)) {
                return;
            }
            ((BottomSheetBehavior) behavior2).setPeekHeight(i);
        }
    }

    private final int getSecondRowHeight(boolean z) {
        boolean z2;
        if (!z) {
            return UExKt.LIZIZ(145);
        }
        if (C20647415k5.LIZIZ.enableElderMode()) {
            return UExKt.LIZIZ(169);
        }
        float bigFontScale = PlatformAbility.LIZIZ.getShare().getBigFontScale();
        if (bigFontScale == 1.15f) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            if (this.sharePanelConfig.LJIL) {
                if (getEnableBigEmoji()) {
                    return UExKt.LIZIZ(137);
                }
                return UExKt.LIZIZ(120);
            }
            return UExKt.LIZIZ(164);
        }
        if (bigFontScale == 1.3f) {
            return UExKt.LIZIZ(167);
        }
        if (this.sharePanelConfig.LJIL) {
            if (getEnableBigEmoji()) {
                return UExKt.LIZIZ(137);
            }
            return UExKt.LIZIZ(117);
        }
        return UExKt.LIZIZ(145);
    }

    private final int getSecondRowHeightInThreeLine(boolean z) {
        if (!z) {
            return UExKt.LIZIZ(105);
        }
        if (C20647415k5.LIZIZ.enableElderMode()) {
            return UExKt.LIZIZ(118);
        }
        float bigFontScale = PlatformAbility.LIZIZ.getShare().getBigFontScale();
        if (bigFontScale == 1.15f) {
            return UExKt.LIZIZ(116);
        }
        if (bigFontScale == 1.3f) {
            return UExKt.LIZIZ(118);
        }
        return UExKt.LIZIZ(105);
    }

    private final int getThirdRowHeightInThreeLine(boolean z) {
        if (!z) {
            return UExKt.LIZIZ(113);
        }
        if (C20647415k5.LIZIZ.enableElderMode()) {
            return UExKt.LIZIZ(126);
        }
        float bigFontScale = PlatformAbility.LIZIZ.getShare().getBigFontScale();
        if (bigFontScale == 1.15f) {
            return UExKt.LIZIZ(124);
        }
        if (bigFontScale == 1.3f) {
            return UExKt.LIZIZ(126);
        }
        return UExKt.LIZIZ(113);
    }

    public final void functionListState(LinearLayoutManager linearLayoutManager, List<C1089970eMS> list, int i) {
        AbstractC1089880eMJ abstractC1089880eMJ;
        AbstractC1089880eMJ abstractC1089880eMJ2;
        InterfaceC1088000eJH interfaceC1088000eJH;
        if (linearLayoutManager == null) {
            return;
        }
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
        if (i != 0) {
            if (i != 1 || iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                C1089970eMS c1089970eMS = (C1089970eMS) CollectionsKt___CollectionsKt.getOrNull(list, iFindFirstVisibleItemPosition);
                if (c1089970eMS != null && (abstractC1089880eMJ2 = c1089970eMS.LIZ) != null && (interfaceC1088000eJH = abstractC1089880eMJ2.LJ) != null) {
                    interfaceC1088000eJH.LIZJ();
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        } else {
            if (iFindFirstVisibleItemPosition > iFindLastVisibleItemPosition) {
                return;
            }
            while (true) {
                C1089970eMS c1089970eMS2 = (C1089970eMS) CollectionsKt___CollectionsKt.getOrNull(list, iFindFirstVisibleItemPosition);
                if (c1089970eMS2 != null && (abstractC1089880eMJ = c1089970eMS2.LIZ) != null) {
                    abstractC1089880eMJ.LJIILIIL();
                }
                if (iFindFirstVisibleItemPosition != iFindLastVisibleItemPosition) {
                    iFindFirstVisibleItemPosition++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SharePanelDialog(Fragment fragment, C1089860eMH sharePanelConfig, Context inContext, int i) {
        super(inContext, i);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sharePanelConfig, "sharePanelConfig");
        Intrinsics.checkNotNullParameter(inContext, "inContext");
        this.fragment = fragment;
        this.sharePanelConfig = sharePanelConfig;
        this.inContext = inContext;
        this.firstLineFunctionList = new ArrayList();
        this.secondLineFunctionList = new ArrayList();
        this.enableBigEmoji$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(529));
        this.dialogInitHeightAndState = TuplesKt.to(-1, Integer.valueOf(DIALOG_HEIGHT_INIT_STATUS));
        this.supportVert$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 635));
        this.needAnim$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 634));
    }
}
