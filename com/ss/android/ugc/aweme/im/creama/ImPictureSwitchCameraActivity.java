package com.ss.android.ugc.aweme.im.creama;

import X.C0K4V;
import X.C0LKR;
import X.C1068003zn;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1406350mak;
import X.C1723450uqC;
import X.C1728300uy1;
import X.C1745240vPL;
import X.C1745320vPT;
import X.C1745440vPf;
import X.C1754270vdu;
import X.C1754620veT;
import X.InterfaceC1404360mXX;
import X.InterfaceC1709990uUU;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS127S0200000_34;
import Y.AContinuationS266S0000000_12;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.apm.util.NetUtils;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedane.aweme.map.api.service.IMapStrategy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity;
import com.ss.android.ugc.aweme.im.creama.PineappleTaskParams;
import com.ss.android.ugc.aweme.im.creama.TopIMNavigationBarView;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocation;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMExchangeLocationSetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImChangePictureOptimzeVaild;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImChangePictureReplySetting;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImExchangeImageCameraAlbumTypeExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeRandomAlbumExperiment;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImStoryChangeShowExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.location.ExchangeLocationHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeMediaContent;
import com.ss.android.ugc.aweme.im.sdk.chat.reply.manager.PictureSwitchManager;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.camera.ExchangeLocationModel;
import com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback;
import com.ss.android.ugc.aweme.services.camera.MomentShootInfo;
import com.ss.android.ugc.aweme.services.camera.PublishMediaType;
import com.ss.android.ugc.aweme.services.closefriends.ICloseFriendsExternalService;
import com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment;
import com.ss.android.ugc.aweme.services.social.closefriends.ITopNavigationBarViewModel;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentPageStage;
import com.ss.android.ugc.aweme.services.social.closefriends.MomentStageChangeEvent;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.closefriends.camera.ui.imcamera.ImCameraFragment;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ImPictureSwitchCameraActivity extends AppCompatActivity {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f10577J = 0;
    public Integer A;
    public long B;
    public int C;
    public TopIMNavigationBarView D;
    public final Lazy E;
    public C1068003zn F;
    public IMomentCameraFragment G;
    public final ExchangeLocationHelper H;
    public final C1728300uy1 I;
    public C1745240vPL b;
    public String c;
    public String d;
    public long e;
    public boolean f;
    public String g;
    public String h;
    public PineappleTaskParams i;
    public boolean j;
    public boolean k;
    public PictureSwitchManager l;

    /* renamed from: m, reason: collision with root package name */
    public HashMap<String, String> f10578m;
    public C0K4V n;
    public int o;
    public String p;
    public MomentShootInfo q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public int f10579t;
    public int u;
    public boolean v;
    public final boolean x;
    public int y;
    public int z;
    public Map<Integer, View> a = new LinkedHashMap();
    public int w = 1;

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        PictureSwitchManager pictureSwitchManager = this.l;
        if (pictureSwitchManager != null) {
            pictureSwitchManager.LJ("onDestroy", false);
        }
    }

    public final void a4() {
        if (this.x && this.v) {
            int i = this.f10579t + 1;
            this.f10579t = i;
            if (i == this.u) {
                C1745440vPf.LIZJ();
                this.f10579t = 0;
                this.u = 0;
                this.v = false;
            }
        }
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        IMomentCameraFragment iMomentCameraFragment;
        if (2 != this.y && (iMomentCameraFragment = this.G) != null && iMomentCameraFragment.dealBackPressed()) {
            return;
        }
        super.onBackPressed();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0uy1] */
    public ImPictureSwitchCameraActivity() {
        String str = C1745440vPf.LIZ;
        this.x = true;
        this.y = 1;
        this.A = 0;
        this.E = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) new ALambdaS860S0100000_29(this, 377));
        this.H = new ExchangeLocationHelper();
        this.I = new InterfaceC1709990uUU() { // from class: X.0uy1
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message message) throws Exception {
                String pineappleControlId;
                boolean z;
                boolean z2;
                final ExchangeMediaContent exchangeMediaContent;
                final PictureSwitchManager pictureSwitchManager = this.LIZ.l;
                String pineappleControlId2 = null;
                if (pictureSwitchManager != null) {
                    pictureSwitchManager.c = message;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSendSuccess:");
                    if (pictureSwitchManager.c != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    sb.append(", ");
                    if (pictureSwitchManager.b != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb.append(z2);
                    IMLog.e("PictureSwitchManager", StringBuilderCache.release(sb));
                    ABImChangePictureOptimzeVaild.LIZ.getClass();
                    if (((Boolean) ABImChangePictureOptimzeVaild.LIZIZ.getValue()).booleanValue()) {
                        try {
                            final Message message2 = pictureSwitchManager.c;
                            if (message2 != null) {
                                BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message2, true);
                                if ((baseContentLJLIL instanceof ExchangeMediaContent) && (exchangeMediaContent = (ExchangeMediaContent) baseContentLJLIL) != null) {
                                    final View view = pictureSwitchManager.d;
                                    if (view != null) {
                                        Conversation conversationLJII = C1723450uqC.LIZ().LJII(message2.getConversationId());
                                        if (conversationLJII != null) {
                                            C1745320vPT.LIZ().LJFF(pictureSwitchManager.a, conversationLJII, new IRequestListener<Message>() { // from class: X.0usM
                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onFailure(IMError iMError) {
                                                    pictureSwitchManager.LJ("get quoteMsg failed", true);
                                                }

                                                @Override // com.bytedance.im.core.client.callback.IRequestListener
                                                public final void onSuccess(Message message3) {
                                                    Long lValueOf;
                                                    Message message4 = message3;
                                                    pictureSwitchManager.b = message4;
                                                    if (message4 != null) {
                                                        Map<Long, Long> map = C582130Mlc.i;
                                                        if (!map.containsKey(Long.valueOf(message4.getMsgId()))) {
                                                            map.put(Long.valueOf(message4.getMsgId()), Long.valueOf(message4.getCreatedAt()));
                                                        }
                                                    }
                                                    if (C20456814uR.LIZIZ(message2)) {
                                                        if (message4 != null) {
                                                            pictureSwitchManager.LIZLLL(view, message2, message4);
                                                            return;
                                                        } else {
                                                            pictureSwitchManager.LJ("result Msg == null", true);
                                                            return;
                                                        }
                                                    }
                                                    if (message4 != null && exchangeMediaContent.getQuoteMessageID() == message4.getMsgId()) {
                                                        pictureSwitchManager.LIZLLL(view, message2, message4);
                                                        return;
                                                    }
                                                    PictureSwitchManager pictureSwitchManager2 = pictureSwitchManager;
                                                    StringBuilder sb2 = StringBuilderCache.get();
                                                    sb2.append("not the sameQuote->sendContent.quoteMessageID");
                                                    sb2.append(exchangeMediaContent.getQuoteMessageID());
                                                    sb2.append("    result.msgId->");
                                                    if (message4 != null) {
                                                        lValueOf = Long.valueOf(message4.getMsgId());
                                                    } else {
                                                        lValueOf = null;
                                                    }
                                                    sb2.append(lValueOf);
                                                    pictureSwitchManager2.LJ(StringBuilderCache.release(sb2), true);
                                                }
                                            });
                                        } else {
                                            throw new Exception("conversation is null");
                                        }
                                    } else {
                                        throw new Exception("view_is_null");
                                    }
                                } else {
                                    throw new Exception("sendContent is null when tryDirectGoToDetail");
                                }
                            } else {
                                throw new Exception("sendMsg is null when tryDirectGoToDetail");
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.rep5.man.pic14", "trdir1gotdet", "java/lang/Exception", ProfileManager.VERSION);
                            pictureSwitchManager.LJ(e.getMessage(), true);
                        }
                    } else {
                        pictureSwitchManager.LJFF();
                    }
                }
                ImPictureSwitchCameraActivity imPictureSwitchCameraActivity = this.LIZ;
                if (imPictureSwitchCameraActivity.j) {
                    PineappleTaskParams pineappleTaskParams = imPictureSwitchCameraActivity.i;
                    if (message != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("注册活动消息， msg.uuid = ");
                        sb2.append(message.getUuid());
                        sb2.append(", controlId = ");
                        if (pineappleTaskParams != null) {
                            pineappleControlId2 = pineappleTaskParams.getPineappleControlId();
                        }
                        sb2.append(pineappleControlId2);
                        IMLog.i(StringBuilderCache.release(sb2));
                        if (pineappleTaskParams != null && (pineappleControlId = pineappleTaskParams.getPineappleControlId()) != null) {
                            if (!C1728330uy4.LIZLLL) {
                                Task.call(new Callable() { // from class: X.0uy2
                                    @Override // java.util.concurrent.Callable
                                    public final Object call() {
                                        String string;
                                        Object objPut;
                                        try {
                                            Keva kevaLIZIZ = C1728330uy4.LIZIZ();
                                            if (kevaLIZIZ != null) {
                                                string = kevaLIZIZ.getString("im_pfp_activity_data_key", "");
                                            } else {
                                                string = null;
                                            }
                                            C319200CWl c319200CWl = (C319200CWl) GsonUtil.LJ(C319200CWl.class, string);
                                            C1728330uy4.LIZJ(c319200CWl);
                                            if (c319200CWl != null) {
                                                Map<String, PineappleTaskParams> mapLIZIZ = c319200CWl.LIZIZ();
                                                if (mapLIZIZ != null) {
                                                    C1728330uy4.LIZ.putAll(mapLIZIZ);
                                                }
                                                Map<String, Boolean> mapLIZ = c319200CWl.LIZ();
                                                if (mapLIZ != null) {
                                                    ArrayList arrayList = new ArrayList(mapLIZ.size());
                                                    for (Map.Entry<String, Boolean> entry : mapLIZ.entrySet()) {
                                                        C20224513y4.LIZJ(C1728330uy4.LIZIZ, entry.getKey(), entry.getValue());
                                                        arrayList.add(Unit.INSTANCE);
                                                    }
                                                }
                                                Map<String, List<String>> mapLIZJ = c319200CWl.LIZJ();
                                                if (mapLIZJ != null) {
                                                    ArrayList arrayList2 = new ArrayList(mapLIZJ.size());
                                                    for (Map.Entry<String, List<String>> entry2 : mapLIZJ.entrySet()) {
                                                        ConcurrentHashMap<String, List<String>> concurrentHashMap = C1728330uy4.LIZJ;
                                                        if (concurrentHashMap.containsKey(entry2.getKey())) {
                                                            List<String> list = concurrentHashMap.get(entry2.getKey());
                                                            if (list != null) {
                                                                objPut = Boolean.valueOf(list.addAll(entry2.getValue()));
                                                            } else {
                                                                objPut = null;
                                                            }
                                                        } else {
                                                            objPut = concurrentHashMap.put(entry2.getKey(), entry2.getValue());
                                                        }
                                                        arrayList2.add(objPut);
                                                    }
                                                }
                                            }
                                            C1728330uy4.LIZLLL();
                                        } catch (Exception e2) {
                                            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.cre29.PFPActivityManager$checkAndInitData$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
                                            IMLog.i("initData error " + e2);
                                        }
                                        C1728330uy4.LIZLLL = true;
                                        return Unit.INSTANCE;
                                    }
                                }, ImThreadManager.LJFF());
                            }
                            if (Intrinsics.areEqual(C1728330uy4.LIZIZ.get(pineappleControlId), Boolean.TRUE)) {
                                IMLog.i("已完成了当天的活动，不在重复完成");
                            } else {
                                ConcurrentHashMap<String, PineappleTaskParams> concurrentHashMap = C1728330uy4.LIZ;
                                String uuid = message.getUuid();
                                pineappleTaskParams.setTimeStamp(Long.valueOf(System.currentTimeMillis()));
                                concurrentHashMap.put(uuid, pineappleTaskParams);
                                ConcurrentHashMap<String, List<String>> concurrentHashMap2 = C1728330uy4.LIZJ;
                                List<String> list = concurrentHashMap2.get(pineappleControlId);
                                if (list == null) {
                                    concurrentHashMap2.put(pineappleControlId, CollectionsKt__CollectionsKt.mutableListOf(message.getUuid()));
                                } else {
                                    String uuid2 = message.getUuid();
                                    Intrinsics.checkNotNullExpressionValue(uuid2, "getUuid(...)");
                                    list.add(uuid2);
                                }
                                C1728330uy4.LIZLLL();
                                C1728330uy4.LIZ(message);
                            }
                        }
                    }
                }
                this.LIZ.a4();
                C0K4W.LIZ(message, true, true);
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message message, IMError iMError) {
                this.LIZ.a4();
                PictureSwitchManager pictureSwitchManager = this.LIZ.l;
                if (pictureSwitchManager != null) {
                    IMLog.e("PictureSwitchManager", "onSendFailed");
                    pictureSwitchManager.LJ("onSendFailed", true);
                }
                IMLog2.LIZ(IMModuleTag.GROUP_PFP, "onSendFailed finish", null);
                this.LIZ.finish();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0vPK] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0vPM] */
    public final void Y3() {
        ImCameraFragment imCameraFragmentLJI;
        ICloseFriendsExternalService iCloseFriendsExternalServiceCloseFriendsExternalService;
        InterfaceC1404360mXX momentComponentService;
        IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
        if (iExternalService != null && (iCloseFriendsExternalServiceCloseFriendsExternalService = iExternalService.closeFriendsExternalService()) != null && (momentComponentService = iCloseFriendsExternalServiceCloseFriendsExternalService.getMomentComponentService()) != 0) {
            imCameraFragmentLJI = momentComponentService.LJI(this.y, new IMomentCameraFragment.OnStateChangeListener() { // from class: X.0vPM
                @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment.OnStateChangeListener
                public final void onBrushClick() {
                }

                @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment.OnStateChangeListener
                public final void onTextStickerMoveBegin() {
                }

                @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment.OnStateChangeListener
                public final void onTextStickerMoveEnd() {
                }

                @Override // com.ss.android.ugc.aweme.services.social.closefriends.IMomentCameraFragment.OnStateChangeListener
                public final void onStateChange(MomentStageChangeEvent state) {
                    TopIMNavigationBarView topIMNavigationBarView;
                    View view;
                    Intrinsics.checkNotNullParameter(state, "state");
                    C1068003zn c1068003zn = this.LIZ.F;
                    if (c1068003zn != null) {
                        if (C1745260vPN.LIZ[state.getTo().ordinal()] == 1 && (view = c1068003zn.a) != null) {
                            view.setVisibility(8);
                        }
                    }
                    int i = C1406340maj.LIZ[state.getTo().ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i == 3 && (topIMNavigationBarView = this.LIZ.D) != null) {
                                topIMNavigationBarView.setVisibility(8);
                                return;
                            }
                            return;
                        }
                        this.LIZ.c4(state.getTo());
                        TopIMNavigationBarView topIMNavigationBarView2 = this.LIZ.D;
                        if (topIMNavigationBarView2 != null) {
                            topIMNavigationBarView2.setVisibility(0);
                        }
                        TopIMNavigationBarView topIMNavigationBarView3 = this.LIZ.D;
                        if (topIMNavigationBarView3 != null) {
                            topIMNavigationBarView3.setFoundationViewVisible(true);
                        }
                        C1745240vPL c1745240vPL = this.LIZ.b;
                        if (c1745240vPL == null) {
                            return;
                        }
                        c1745240vPL.f = false;
                        c1745240vPL.g = "";
                        c1745240vPL.e = false;
                        return;
                    }
                    this.LIZ.c4(state.getTo());
                    TopIMNavigationBarView topIMNavigationBarView4 = this.LIZ.D;
                    if (topIMNavigationBarView4 != null) {
                        topIMNavigationBarView4.setVisibility(0);
                    }
                    TopIMNavigationBarView topIMNavigationBarView5 = this.LIZ.D;
                    if (topIMNavigationBarView5 == null) {
                        return;
                    }
                    topIMNavigationBarView5.setFoundationViewVisible(false);
                }
            }, new IMomentCameraImCallback() { // from class: X.0vPK
                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final boolean checkParamsValid(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final boolean enableVideo() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final boolean enablePassiveSendLocation() {
                    return ABIMExchangeLocationSetting.LIZ();
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final void destroyMap() {
                    ExchangeLocationHelper exchangeLocationHelper = this.LIZ.H;
                    IMapStrategy iMapStrategy = exchangeLocationHelper.LIZ;
                    if (iMapStrategy != null) {
                        iMapStrategy.onDestroy();
                    }
                    exchangeLocationHelper.LIZ = null;
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final boolean enableSendLocation() {
                    return ((Boolean) ABIMExchangeLocation.LIZ.getValue()).booleanValue();
                }

                /* JADX WARN: Removed duplicated region for block: B:14:0x0025  */
                /* JADX WARN: Removed duplicated region for block: B:19:0x0033  */
                /* JADX WARN: Removed duplicated region for block: B:20:0x0037  */
                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.String getShootTitle() {
                    /*
                        r6 = this;
                        com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity r0 = r6.LIZ
                        android.content.Context r5 = r0.getApplicationContext()
                        if (r5 == 0) goto L3b
                        com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity r1 = r6.LIZ
                        boolean r0 = r1.f
                        int r4 = r1.w
                        r3 = 3
                        r2 = 2
                        r1 = 1
                        if (r0 != 0) goto L29
                        boolean r0 = X.C582130Mlc.g
                        if (r0 != 0) goto L29
                        if (r4 == r1) goto L25
                        if (r4 == r2) goto L33
                        if (r4 != r3) goto L25
                        r0 = 2131835946(0x7f113c2a, float:1.9305045E38)
                    L20:
                        java.lang.String r0 = r5.getString(r0)
                        return r0
                    L25:
                        r0 = 2131835945(0x7f113c29, float:1.9305043E38)
                        goto L20
                    L29:
                        if (r4 == r1) goto L37
                        if (r4 == r2) goto L33
                        if (r4 != r3) goto L37
                        r0 = 2131835943(0x7f113c27, float:1.9305039E38)
                        goto L20
                    L33:
                        r0 = 2131835948(0x7f113c2c, float:1.9305049E38)
                        goto L20
                    L37:
                        r0 = 2131835942(0x7f113c26, float:1.9305037E38)
                        goto L20
                    L3b:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1745230vPK.getShootTitle():java.lang.String");
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final boolean isShowAlbum() {
                    Lazy lazy = ImStoryChangeShowExperiment.LIZ;
                    if (Intrinsics.areEqual(ImStoryChangeShowExperiment.LIZ.getValue(), "2") || ImStoryChangeRandomAlbumExperiment.LIZ() || (((Number) ImExchangeImageCameraAlbumTypeExp.LIZ.getValue()).intValue() != 0 && ImStoryChangeShowExperiment.LIZ(null, 3))) {
                        return true;
                    }
                    return false;
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final void onMomentInPublish() {
                    Boolean boolValueOf;
                    C1745240vPL c1745240vPL = this.LIZ.b;
                    if (c1745240vPL != null) {
                        c1745240vPL.e = false;
                    }
                    ImPictureSwitchCameraActivity imPictureSwitchCameraActivity = this.LIZ;
                    C1745240vPL c1745240vPL2 = imPictureSwitchCameraActivity.b;
                    String str = null;
                    if (c1745240vPL2 != null) {
                        boolValueOf = Boolean.valueOf(c1745240vPL2.f);
                    } else {
                        boolValueOf = null;
                    }
                    C1745240vPL c1745240vPL3 = this.LIZ.b;
                    if (c1745240vPL3 != null) {
                        str = c1745240vPL3.g;
                    }
                    imPictureSwitchCameraActivity.X3(boolValueOf, str);
                }

                /* JADX WARN: Removed duplicated region for block: B:11:0x001b  */
                /* JADX WARN: Removed duplicated region for block: B:39:0x0081  */
                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int getBottomViewBlockedHeight() {
                    /*
                        r7 = this;
                        com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity r3 = r7.LIZ
                        int r1 = r3.z
                        if (r1 > 0) goto L3c
                        X.03zn r0 = r3.F
                        if (r0 == 0) goto L86
                        int r6 = r0.getHeight()
                    Le:
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r0 = com.ss.android.ugc.aweme.utils.DisplayUtil.LIZ
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r4 = com.ss.android.ugc.aweme.utils.DisplayUtil.ScreenType.UNKNOWN
                        r5 = 1
                        if (r0 == r4) goto L3d
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r1 = com.ss.android.ugc.aweme.utils.DisplayUtil.LIZ
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r0 = com.ss.android.ugc.aweme.utils.DisplayUtil.ScreenType.FULL_SCREEN
                        if (r1 != r0) goto L81
                    L1b:
                        int r2 = com.ss.android.ugc.aweme.utils.DisplayUtil.LIZIZ(r3)
                    L1f:
                        int r0 = X.C2296051EnI.LIZ(r3)
                        int r2 = r2 - r0
                        r0 = 2
                        int[] r1 = new int[r0]
                        X.03zn r0 = r3.F
                        if (r0 == 0) goto L2e
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(r0, r1)
                    L2e:
                        if (r6 <= 0) goto L88
                        r1 = r1[r5]
                        if (r1 < 0) goto L88
                        int r0 = r1 + r6
                        if (r0 <= r2) goto L88
                        int r1 = r1 + r6
                        int r1 = r1 - r2
                        r3.z = r1
                    L3c:
                        return r1
                    L3d:
                        java.lang.String r0 = "window"
                        java.lang.Object r1 = r3.getSystemService(r0)
                        java.lang.String r0 = "null cannot be cast to non-null type android.view.WindowManager"
                        kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
                        android.view.WindowManager r1 = (android.view.WindowManager) r1
                        if (r1 == 0) goto L6c
                        android.view.Display r1 = r1.getDefaultDisplay()
                        android.graphics.Point r0 = new android.graphics.Point
                        r0.<init>()
                        r1.getRealSize(r0)
                        int r2 = r0.x
                        int r1 = r0.y
                        if (r2 >= r1) goto L7e
                        float r0 = (float) r2
                        float r1 = (float) r1
                    L60:
                        float r1 = r1 / r0
                        r0 = 1073490166(0x3ffc28f6, float:1.97)
                        int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
                        if (r0 < 0) goto L7b
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r0 = com.ss.android.ugc.aweme.utils.DisplayUtil.ScreenType.FULL_SCREEN
                    L6a:
                        com.ss.android.ugc.aweme.utils.DisplayUtil.LIZ = r0
                    L6c:
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r0 = com.ss.android.ugc.aweme.utils.DisplayUtil.LIZ
                        if (r0 != r4) goto L74
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r0 = com.ss.android.ugc.aweme.utils.DisplayUtil.ScreenType.NORMAL_SCREEN
                        com.ss.android.ugc.aweme.utils.DisplayUtil.LIZ = r0
                    L74:
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r1 = com.ss.android.ugc.aweme.utils.DisplayUtil.LIZ
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r0 = com.ss.android.ugc.aweme.utils.DisplayUtil.ScreenType.FULL_SCREEN
                        if (r1 != r0) goto L81
                        goto L1b
                    L7b:
                        com.ss.android.ugc.aweme.utils.DisplayUtil$ScreenType r0 = com.ss.android.ugc.aweme.utils.DisplayUtil.ScreenType.NORMAL_SCREEN
                        goto L6a
                    L7e:
                        float r0 = (float) r1
                        float r1 = (float) r2
                        goto L60
                    L81:
                        int r2 = com.ss.android.ugc.aweme.utils.DisplayUtil.LIZ(r3)
                        goto L1f
                    L86:
                        r6 = 0
                        goto Le
                    L88:
                        r1 = 0
                        return r1
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1745230vPK.getBottomViewBlockedHeight():int");
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final void randomAnim(boolean z) {
                    C1068003zn c1068003zn;
                    if (z && (c1068003zn = this.LIZ.F) != null) {
                        c1068003zn.setVisibility(8);
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final void randomClick(int i) {
                    C1745240vPL c1745240vPL = this.LIZ.b;
                    if (c1745240vPL != null) {
                        c1745240vPL.a = i;
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final View getBottomView(int i) {
                    ViewParent parent;
                    ViewGroup viewGroup;
                    C1068003zn c1068003zn = this.LIZ.F;
                    if (c1068003zn != null) {
                        parent = c1068003zn.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.LIZ.F);
                    }
                    return null;
                }

                /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final Object getValue(String key) {
                    Intrinsics.checkNotNullParameter(key, "key");
                    boolean z = true;
                    switch (key.hashCode()) {
                        case -1599269132:
                            if (key.equals("im_exchange_image_full")) {
                                if (((Number) ImExchangeImageCameraAlbumTypeExp.LIZ.getValue()).intValue() != 2 || !ImStoryChangeShowExperiment.LIZ(null, 3)) {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                            }
                            return null;
                        case -854390097:
                            if (key.equals("im_support_choose_send_more")) {
                                return Boolean.FALSE;
                            }
                            return null;
                        case -276628259:
                            if (key.equals("im_exchange_image_animation_optimize")) {
                                ABImChangePictureOptimzeVaild.LIZ.getClass();
                                return Boolean.valueOf(((Boolean) ABImChangePictureOptimzeVaild.LIZIZ.getValue()).booleanValue());
                            }
                            return null;
                        case 48585387:
                            if (key.equals("random_experiment_value")) {
                                if (!ImStoryChangeRandomAlbumExperiment.LIZ() && !ImExchangeImageCameraAlbumTypeExp.LIZ() && 2 != this.LIZ.y) {
                                    z = false;
                                }
                                return Boolean.valueOf(z);
                            }
                            return null;
                        default:
                            return null;
                    }
                }

                /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x003f  */
                /* JADX WARN: Removed duplicated region for block: B:29:0x0053  */
                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.String getPublishTitle(boolean r7, boolean r8) {
                    /*
                        r6 = this;
                        com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity r0 = r6.LIZ
                        android.content.Context r5 = r0.getApplicationContext()
                        if (r5 == 0) goto L61
                        com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity r0 = r6.LIZ
                        boolean r4 = r0.f
                        int r3 = r0.w
                        r2 = 1
                        r1 = 3
                        r0 = 2
                        if (r7 == 0) goto L43
                        if (r8 != 0) goto L1d
                        r0 = 2131835925(0x7f113c15, float:1.9305002E38)
                    L18:
                        java.lang.String r0 = r5.getString(r0)
                        return r0
                    L1d:
                        if (r4 != 0) goto L31
                        if (r3 == r2) goto L2d
                        if (r3 == r0) goto L29
                        if (r3 != r1) goto L2d
                        r0 = 2131835931(0x7f113c1b, float:1.9305014E38)
                        goto L18
                    L29:
                        r0 = 2131835932(0x7f113c1c, float:1.9305017E38)
                        goto L18
                    L2d:
                        r0 = 2131835930(0x7f113c1a, float:1.9305012E38)
                        goto L18
                    L31:
                        if (r3 == r2) goto L3f
                        if (r3 == r0) goto L3b
                        if (r3 != r1) goto L3f
                        r0 = 2131835927(0x7f113c17, float:1.9305006E38)
                        goto L18
                    L3b:
                        r0 = 2131835929(0x7f113c19, float:1.930501E38)
                        goto L18
                    L3f:
                        r0 = 2131835926(0x7f113c16, float:1.9305004E38)
                        goto L18
                    L43:
                        if (r4 != 0) goto L57
                        if (r3 == r2) goto L53
                        if (r3 == r0) goto L4f
                        if (r3 != r1) goto L53
                        r0 = 2131835938(0x7f113c22, float:1.9305029E38)
                        goto L18
                    L4f:
                        r0 = 2131835939(0x7f113c23, float:1.930503E38)
                        goto L18
                    L53:
                        r0 = 2131835937(0x7f113c21, float:1.9305027E38)
                        goto L18
                    L57:
                        if (r3 != r0) goto L5d
                        r0 = 2131835935(0x7f113c1f, float:1.9305023E38)
                        goto L18
                    L5d:
                        r0 = 2131835936(0x7f113c20, float:1.9305025E38)
                        goto L18
                    L61:
                        r0 = 0
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1745230vPK.getPublishTitle(boolean, boolean):java.lang.String");
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final void tryMob(String event, HashMap<String, String> map, boolean z) {
                    HashMap<String, String> map2 = map;
                    Intrinsics.checkNotNullParameter(event, "event");
                    String str = "";
                    if (Intrinsics.areEqual("im_click_upload_entrance", event)) {
                        ImPictureSwitchCameraActivity imPictureSwitchCameraActivity = this.LIZ;
                        boolean z2 = imPictureSwitchCameraActivity.f;
                        int i = imPictureSwitchCameraActivity.w;
                        String str2 = imPictureSwitchCameraActivity.h;
                        String str3 = imPictureSwitchCameraActivity.g;
                        String str4 = imPictureSwitchCameraActivity.d;
                        String str5 = imPictureSwitchCameraActivity.c;
                        if (map2 == null) {
                            map2 = new HashMap<>();
                        }
                        ImPictureSwitchCameraActivity imPictureSwitchCameraActivity2 = this.LIZ;
                        HashMap<String, String> map3 = imPictureSwitchCameraActivity2.f10578m;
                        long j = imPictureSwitchCameraActivity2.B;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("exchange_photo_type", C1745270vPO.LIZIZ(i, j, z2));
                        String strLIZ = C1745270vPO.LIZ(i);
                        if (StringUtilKt.isNotNullOrEmpty(strLIZ)) {
                            eventMapBuilderNewBuilder.appendParam("chat_type", strLIZ);
                        }
                        if (StringUtilKt.isNotNullOrEmpty(str3)) {
                            if (str3 == null) {
                                str3 = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("to_user_id", str3);
                        }
                        eventMapBuilderNewBuilder.appendParam("entrance", str2);
                        eventMapBuilderNewBuilder.appendParam("click_from", "panel");
                        if (str4 == null) {
                            str4 = "";
                        }
                        eventMapBuilderNewBuilder.appendParam("conversation_id", str4);
                        eventMapBuilderNewBuilder.appendParam("enter_from", str5);
                        eventMapBuilderNewBuilder.appendParam("shoot_way", "im_exchange_shoot");
                        eventMapBuilderNewBuilder.appendParam("enter_method", "shoot_icon");
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) map2);
                        if (map3 != null) {
                            ArrayList arrayList = new ArrayList(map3.size());
                            for (Map.Entry<String, String> entry : map3.entrySet()) {
                                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
                                arrayList.add(eventMapBuilderNewBuilder);
                            }
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_click_upload_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "mobAlbumOpen", "(ZILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;Ljava/util/HashMap;J)V", "0");
                        return;
                    }
                    boolean zAreEqual = Intrinsics.areEqual("im_record_video", event);
                    String str6 = UGCMonitor.TYPE_VIDEO;
                    if (zAreEqual) {
                        ImPictureSwitchCameraActivity imPictureSwitchCameraActivity3 = this.LIZ;
                        boolean z3 = imPictureSwitchCameraActivity3.f;
                        int i2 = imPictureSwitchCameraActivity3.w;
                        String str7 = imPictureSwitchCameraActivity3.h;
                        String str8 = imPictureSwitchCameraActivity3.g;
                        String str9 = imPictureSwitchCameraActivity3.d;
                        String str10 = imPictureSwitchCameraActivity3.c;
                        HashMap<String, String> map4 = imPictureSwitchCameraActivity3.f10578m;
                        long j2 = imPictureSwitchCameraActivity3.B;
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("exchange_photo_type", C1745270vPO.LIZIZ(i2, j2, z3));
                        String strLIZ2 = C1745270vPO.LIZ(i2);
                        if (StringUtilKt.isNotNullOrEmpty(strLIZ2)) {
                            eventMapBuilderNewBuilder2.appendParam("chat_type", strLIZ2);
                        }
                        if (StringUtilKt.isNotNullOrEmpty(str8)) {
                            if (str8 == null) {
                                str8 = "";
                            }
                            eventMapBuilderNewBuilder2.appendParam("to_user_id", str8);
                        }
                        eventMapBuilderNewBuilder2.appendParam("entrance", str7);
                        if (!z) {
                            str6 = UGCMonitor.TYPE_PHOTO;
                        }
                        eventMapBuilderNewBuilder2.appendParam("content_type", str6);
                        if (str9 != null) {
                            str = str9;
                        }
                        eventMapBuilderNewBuilder2.appendParam("conversation_id", str);
                        eventMapBuilderNewBuilder2.appendParam("enter_from", str10);
                        eventMapBuilderNewBuilder2.appendParam("shoot_way", "im_exchange_shoot");
                        if (map4 != null) {
                            ArrayList arrayList2 = new ArrayList(map4.size());
                            for (Map.Entry<String, String> entry2 : map4.entrySet()) {
                                eventMapBuilderNewBuilder2.appendParam(entry2.getKey(), entry2.getValue());
                                arrayList2.add(eventMapBuilderNewBuilder2);
                            }
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_record_video", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "mobRecordVideo", "(ZILjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;J)V", "0");
                        return;
                    }
                    if (Intrinsics.areEqual("random_album_tooltip", event)) {
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("random_album_tooltip", (Map<String, String>) MapsKt__MapsKt.emptyMap(), "com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity", "com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity$initFragments$2", "tryMob", "(Ljava/lang/String;Ljava/util/HashMap;Z)V", "0");
                        return;
                    }
                    String str11 = "exchange";
                    if (Intrinsics.areEqual("random_album_icon_show", event)) {
                        ImPictureSwitchCameraActivity imPictureSwitchCameraActivity4 = this.LIZ;
                        int i3 = imPictureSwitchCameraActivity4.w;
                        String str12 = imPictureSwitchCameraActivity4.g;
                        String str13 = imPictureSwitchCameraActivity4.d;
                        String str14 = imPictureSwitchCameraActivity4.c;
                        EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                        String strLIZ3 = C1745270vPO.LIZ(i3);
                        if (StringUtilKt.isNotNullOrEmpty(strLIZ3)) {
                            eventMapBuilderNewBuilder3.appendParam("chat_type", strLIZ3);
                        }
                        if (StringUtilKt.isNotNullOrEmpty(str12)) {
                            if (str12 == null) {
                                str12 = "";
                            }
                            eventMapBuilderNewBuilder3.appendParam("to_user_id", str12);
                        }
                        if (Intrinsics.areEqual((Object) null, Boolean.TRUE)) {
                            eventMapBuilderNewBuilder3.appendParam("exchange_photo_type", "reply");
                        } else if (Intrinsics.areEqual((Object) null, Boolean.FALSE)) {
                            eventMapBuilderNewBuilder3.appendParam("exchange_photo_type", "exchange");
                        }
                        if (str13 == null) {
                            str13 = "";
                        }
                        eventMapBuilderNewBuilder3.appendParam("conversation_id", str13);
                        eventMapBuilderNewBuilder3.appendParam("enter_from", str14);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("random_album_icon_show", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "mobRandomAlbumShow", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;)V", "0");
                        return;
                    }
                    if (Intrinsics.areEqual("download", event)) {
                        boolean z4 = this.LIZ.f;
                        EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder4.appendParam("enter_from", "im_exchange_post_page");
                        if (!z) {
                            str6 = UGCMonitor.TYPE_PHOTO;
                        }
                        eventMapBuilderNewBuilder4.appendParam("content_type", str6);
                        eventMapBuilderNewBuilder4.appendParam("pic_frame", "square");
                        eventMapBuilderNewBuilder4.appendParam("shoot_way", "im_exchange_shoot");
                        eventMapBuilderNewBuilder4.appendParam("download_type", "self");
                        eventMapBuilderNewBuilder4.appendParam("download_method", "click_download_icon");
                        if (z4) {
                            str11 = "reply";
                        }
                        eventMapBuilderNewBuilder4.appendParam("exchange_type", str11);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("download", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "mobDownload", "(ZZ)V", "0");
                        return;
                    }
                    if (Intrinsics.areEqual("im_click_exchange_location", event)) {
                        ImPictureSwitchCameraActivity imPictureSwitchCameraActivity5 = this.LIZ;
                        int i4 = imPictureSwitchCameraActivity5.w;
                        String str15 = imPictureSwitchCameraActivity5.h;
                        String str16 = imPictureSwitchCameraActivity5.g;
                        String str17 = imPictureSwitchCameraActivity5.d;
                        String str18 = imPictureSwitchCameraActivity5.c;
                        long j3 = imPictureSwitchCameraActivity5.B;
                        EventMapBuilder eventMapBuilderNewBuilder5 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder5.appendParam("exchange_photo_type", C1745270vPO.LIZIZ(i4, j3, false));
                        String strLIZ4 = C1745270vPO.LIZ(i4);
                        if (StringUtilKt.isNotNullOrEmpty(strLIZ4)) {
                            eventMapBuilderNewBuilder5.appendParam("chat_type", strLIZ4);
                        }
                        if (StringUtilKt.isNotNullOrEmpty(str16)) {
                            if (str16 == null) {
                                str16 = "";
                            }
                            eventMapBuilderNewBuilder5.appendParam("to_user_id", str16);
                        }
                        eventMapBuilderNewBuilder5.appendParam("entrance", str15);
                        if (str17 == null) {
                            str17 = "";
                        }
                        eventMapBuilderNewBuilder5.appendParam("conversation_id", str17);
                        eventMapBuilderNewBuilder5.appendParam("shoot_way", "im_exchange_shoot");
                        eventMapBuilderNewBuilder5.appendParam("enter_from", str18);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("im_click_exchange_location", eventMapBuilderNewBuilder5.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "mobClickExchangeLocation", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", "0");
                    }
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final void tryGetLocationData(Activity activity, ViewGroup viewGroup, Function1<? super ExchangeLocationModel, Unit> locationCallBack, Function0<Unit> guideDismissCallback) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    Intrinsics.checkNotNullParameter(locationCallBack, "locationCallBack");
                    Intrinsics.checkNotNullParameter(guideDismissCallback, "guideDismissCallback");
                    this.LIZ.H.LIZ(activity, viewGroup, locationCallBack, guideDismissCallback);
                }

                @Override // com.ss.android.ugc.aweme.services.camera.IMomentCameraImCallback
                public final void send(String str, MomentShootInfo momentShootInfo, boolean z, int i, boolean z2) {
                    boolean z3;
                    ImPictureSwitchCameraActivity imPictureSwitchCameraActivity = this.LIZ;
                    imPictureSwitchCameraActivity.o = i;
                    imPictureSwitchCameraActivity.s = z2;
                    PublishMediaType sourceType = null;
                    List<IMContact> list = null;
                    if (z2) {
                        C1745240vPL c1745240vPL = imPictureSwitchCameraActivity.b;
                        if (c1745240vPL != null) {
                            list = c1745240vPL.c;
                        }
                        if (imPictureSwitchCameraActivity.x) {
                            imPictureSwitchCameraActivity.p = str;
                            imPictureSwitchCameraActivity.o = i;
                            imPictureSwitchCameraActivity.q = momentShootInfo;
                            imPictureSwitchCameraActivity.r = z;
                        }
                        if (list != null && list.size() > 0) {
                            ImPictureSwitchCameraActivity imPictureSwitchCameraActivity2 = this.LIZ;
                            imPictureSwitchCameraActivity2.getClass();
                            if (!NetUtils.isNetworkAvailable(imPictureSwitchCameraActivity2.getApplicationContext())) {
                                DmtToast.makeNeutralToast(imPictureSwitchCameraActivity2.getApplicationContext(), R.string.__res_0x7f114b7c).show();
                                return;
                            }
                            Task taskCall = Task.call(new ACallableS127S0200000_34(imPictureSwitchCameraActivity2, list, 27), ThreadPoolHelper.getIOExecutor());
                            Intrinsics.checkNotNullExpressionValue(taskCall, "call(...)");
                            Intrinsics.checkNotNullExpressionValue(taskCall.continueWith(new AContinuationS266S0000000_12(0), Task.UI_THREAD_EXECUTOR), "continueWith(...)");
                            int i2 = imPictureSwitchCameraActivity2.w;
                            String str2 = imPictureSwitchCameraActivity2.g;
                            if (str2 == null) {
                                str2 = "";
                            }
                            int size = list.size();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            String strLIZ = C1745270vPO.LIZ(i2);
                            if (StringUtilKt.isNotNullOrEmpty(strLIZ)) {
                                eventMapBuilderNewBuilder.appendParam("chat_type", strLIZ);
                            }
                            eventMapBuilderNewBuilder.appendParam("to_user_id", str2);
                            eventMapBuilderNewBuilder.appendParam("event_type", "send_multi");
                            eventMapBuilderNewBuilder.appendParam("choose_user_cnt", size);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("im_exchange_shoot_event", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "com.ss.android.ugc.aweme.im.sdk.chat.pic4pic.PFPLogger", "mobChooseMoreEvent", "(ILjava/lang/String;ZI)V", "0");
                            return;
                        }
                        return;
                    }
                    imPictureSwitchCameraActivity.p = str;
                    imPictureSwitchCameraActivity.q = momentShootInfo;
                    imPictureSwitchCameraActivity.r = z;
                    C1745240vPL c1745240vPL2 = imPictureSwitchCameraActivity.b;
                    if (c1745240vPL2 == null) {
                        return;
                    }
                    if (momentShootInfo != null) {
                        sourceType = momentShootInfo.getSourceType();
                    }
                    if (sourceType == PublishMediaType.CONTENT_TYPE_NORMAL) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1745240vPL2.b = z3;
                }
            });
        } else {
            imCameraFragmentLJI = null;
        }
        this.G = imCameraFragmentLJI;
        if (imCameraFragmentLJI != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.n_o_res_0x7f0a5fb4, imCameraFragmentLJI, "CLOSE_FRIENDS_CAMERA");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.cre29.imp16", "com_ss_android_ugc_aweme_im_creama_ImPictureSwitchCameraActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.cre29.imp16", "com_ss_android_ugc_aweme_im_creama_ImPictureSwitchCameraActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Z3() {
        TopIMNavigationBarView topIMNavigationBarView = (TopIMNavigationBarView) findViewById(R.id._4s9_res_0x7f0ac7af);
        this.D = topIMNavigationBarView;
        if (topIMNavigationBarView != null) {
            topIMNavigationBarView.setVisibility(0);
        }
        TopIMNavigationBarView topIMNavigationBarView2 = this.D;
        if (topIMNavigationBarView2 != null) {
            topIMNavigationBarView2.setLeftClickListener(new ACListenerS40S0100000_2(this, 2552));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel = (ITopNavigationBarViewModel) this.E.getValue();
        if (iTopNavigationBarViewModel != null) {
            iTopNavigationBarViewModel.setBtnFlashViewId(Integer.valueOf(R.id.nqs));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel2 = (ITopNavigationBarViewModel) this.E.getValue();
        if (iTopNavigationBarViewModel2 != null) {
            iTopNavigationBarViewModel2.setBtnBeautyViewId(Integer.valueOf(R.id.nqp));
        }
        ITopNavigationBarViewModel iTopNavigationBarViewModel3 = (ITopNavigationBarViewModel) this.E.getValue();
        if (iTopNavigationBarViewModel3 != null) {
            iTopNavigationBarViewModel3.setBtnSwitchViewId(Integer.valueOf(R.id.nq3));
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void c4(MomentPageStage momentPageStage) {
        TopIMNavigationBarView topIMNavigationBarView;
        int i = C1406350mak.LIZ[momentPageStage.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (topIMNavigationBarView = this.D) != null) {
                    topIMNavigationBarView.setVisibility(8);
                    return;
                }
                return;
            }
            TopIMNavigationBarView topIMNavigationBarView2 = this.D;
            if (topIMNavigationBarView2 == null) {
                return;
            }
            topIMNavigationBarView2.setLeftIcon(R.drawable.im_ic_camera_close);
            return;
        }
        if (2 == this.y) {
            TopIMNavigationBarView topIMNavigationBarView3 = this.D;
            if (topIMNavigationBarView3 == null) {
                return;
            }
            topIMNavigationBarView3.setLeftIcon(R.drawable.im_ic_camera_close);
            return;
        }
        TopIMNavigationBarView topIMNavigationBarView4 = this.D;
        if (topIMNavigationBarView4 == null) {
            return;
        }
        topIMNavigationBarView4.setLeftIcon(R.drawable.im_ic_titlebar_back_white);
    }

    /* JADX WARN: Removed duplicated region for block: B:134:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x035c  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0378  */
    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r18) {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.creama.ImPictureSwitchCameraActivity.onCreate(android.os.Bundle):void");
    }

    public final void W3(String str, Function1<? super Boolean, Unit> function1) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (((Boolean) ABImChangePictureReplySetting.LIZIZ.getValue()).booleanValue() && conversationLJII != null && conversationLJII.isSingleChat() && this.e != 0) {
            function1.invoke(Boolean.TRUE);
        } else {
            function1.invoke(Boolean.FALSE);
        }
    }

    public final void d4(String str, final Function1<? super String, Unit> function1) {
        if (Intrinsics.areEqual(String.valueOf(C1754620veT.LJ(str)), this.g) && this.e != 0) {
            C1745320vPT.LIZ().LJFF(this.e, C1723450uqC.LIZ().LJII(str), new IRequestListener<Message>() { // from class: X.0FVr
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    function1.invoke(null);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message) {
                    String str2;
                    Map<String, String> ext;
                    Message message2 = message;
                    if (message2 != null && (ext = message2.getExt()) != null) {
                        str2 = ext.get("a:pfp_send_to_new_moment_user");
                    } else {
                        str2 = null;
                    }
                    if (Intrinsics.areEqual(str2, ProfileManager.VERSION)) {
                        function1.invoke("2");
                    } else {
                        function1.invoke(null);
                    }
                }
            });
        } else {
            function1.invoke(null);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), ImPictureSwitchCameraActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public final void X3(Boolean bool, String str) {
        C1745240vPL c1745240vPL = this.b;
        boolean z = true;
        if (c1745240vPL != null && c1745240vPL.e) {
            return;
        }
        if (str != null && str.length() != 0) {
            z = false;
        }
        if (z) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_PFP, "isSelectedChattingConversationId finish", null);
            finish();
            return;
        }
        if (Intrinsics.areEqual(bool, Boolean.FALSE)) {
            IMLog2.LJIIJ(IMModuleTag.GROUP_PFP, "isSelectedChattingIMContact finish", null);
            finish();
            return;
        }
        Intent intent = new Intent();
        intent.putExtra("conversation_id", str);
        setResult(1001, intent);
        if (this.l == null) {
            if (this.k) {
                Context applicationContext = getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                String str2 = this.c;
                long jLJ = C1754620veT.LJ(str);
                IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
                C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeFriend.getIntValue());
                c0lkr.LIZIZ = String.valueOf(jLJ);
                c0lkr.LIZLLL = str;
                c0lkr.LJI = str2;
                c0lkr.LJII = "pic4pic";
                iChatRoomServiceLIZIZ.LJJLIIIJJI(applicationContext, c0lkr.LIZ(), null);
            }
            PictureSwitchManager.Companion.LIZ();
            IMLog2.LIZ(IMModuleTag.GROUP_PFP, "isSelectedChattingIMContact closeCurrentPage", null);
            finish();
        }
    }
}
