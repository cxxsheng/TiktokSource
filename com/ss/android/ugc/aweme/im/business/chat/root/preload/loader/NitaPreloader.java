package com.ss.android.ugc.aweme.im.business.chat.root.preload.loader;

import X.AbstractC1712730uYu;
import X.C12ZZ;
import X.C1715460udJ;
import X.C470940ISb;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.exception.NitaViewNotFindException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.abtest.ImBigFontModeLockAndMemOpt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.preload.PreloadScene;
import com.ss.android.ugc.aweme.im.business.chat.root.monitor.imperf.ImPerfMonitor;
import com.ss.android.ugc.aweme.im.business.chat.root.preload.ImPreloadHelper;
import com.ss.android.ugc.aweme.im.sdk.abtest.ConvCellSmartPredictConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.ChatEarlyPreloadParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.AFLambdaS392S0000000_34;
import kotlin.jvm.internal.ALambdaS115S1200000_34;
import kotlin.jvm.internal.ALambdaS16S0101100_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class NitaPreloader extends AbstractC1712730uYu {
    public static WeakReference<Context> LIZJ;
    public static boolean LIZLLL;
    public static WeakReference<C12ZZ> LJFF;
    public static final NitaPreloader LIZIZ = new NitaPreloader();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(408));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(219));

    @Override // X.AbstractC1712730uYu
    public final void LIZJ() {
        super.LIZJ();
        LJIIJJI();
    }

    @Override // X.AbstractC1712730uYu
    public final boolean LJIIIIZZ() {
        return ConvCellSmartPredictConfig.LIZ();
    }

    static {
        LJIIL();
    }

    public static void LJIIJJI() {
        C12ZZ c12zz;
        Nita nita = Nita.INSTANCE;
        WeakReference<C12ZZ> weakReference = LJFF;
        if (weakReference != null) {
            c12zz = weakReference.get();
        } else {
            c12zz = null;
        }
        nita.getClass();
        Nita.LJ(c12zz, "chat_room_vh_layout");
        Nita.LJIIZILJ("chat_room_vh_layout");
        ((Map) LJ.getValue()).clear();
        WeakReference<C12ZZ> weakReference2 = LJFF;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        WeakReference<Context> weakReference3 = LIZJ;
        if (weakReference3 != null) {
            weakReference3.clear();
        }
        Nita.LJ(null, "chat_room_input");
        Nita.LJ(null, "chat_room_input_drawer");
        Nita.LJ(null, "chat_room_input_drawer_input_icon");
        Nita.LJIIZILJ("chat_room_input");
        Nita.LJIIZILJ("chat_room_input_drawer");
        Nita.LJIIZILJ("chat_room_input_drawer_input_icon");
        Nita.LJ(null, "chat_room_action_bar");
        Nita.LJIIZILJ("chat_room_action_bar");
        LIZLLL = false;
    }

    @JvmStatic
    public static final void LJIIL() {
        IMModuleTag iMModuleTag = IMModuleTag.PRELOAD;
        IMLog2.LJIIJ(iMModuleTag, "tryInitPreloadContext IMLargeFontModePreloadFixOpt isFix", null);
        WeakReference<Context> weakReference = LIZJ;
        if (weakReference != null && weakReference.get() != null) {
            IMLog2.LJIIJ(iMModuleTag, "tryInitPreloadContext preloadContextOpt get", null);
            return;
        }
        final AFLambdaS392S0000000_34 result = AFLambdaS392S0000000_34.get$arr$(198);
        Intrinsics.checkNotNullParameter(result, "result");
        IMLog2.LJIIJ(iMModuleTag, "getImPreloadContext isFix", null);
        boolean zLIZ = C470940ISb.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getImPreloadContext isInMainThread ");
        sb.append(zLIZ);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (zLIZ) {
            result.invoke(C1715460udJ.LIZIZ());
        } else {
            C470940ISb.LIZIZ(new Runnable() { // from class: X.0ua8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    IMLog2.LJIIJ(IMModuleTag.PRELOAD, "getImPreloadContext runInMainThread", null);
                    result.invoke(C1715460udJ.LIZIZ());
                }
            });
        }
    }

    @Override // X.AbstractC1712730uYu
    public final void LJI(int i, String cid) {
        Intrinsics.checkNotNullParameter(cid, "cid");
        super.LJI(i, cid);
        LJIIJJI();
    }

    @Override // X.AbstractC1712730uYu
    public final void LIZLLL(ChatEarlyPreloadParam p, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(p, "p");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIJ(p.getChatType(), p.getTargetMsgOrderIndex(), preloadScene);
    }

    @Override // X.AbstractC1712730uYu
    public final void LJFF(SessionInfo sessionInfo, PreloadScene preloadScene) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(preloadScene, "preloadScene");
        LJIIJ(sessionInfo.getChatType(), sessionInfo.getTargetMsgOrderIndex(), preloadScene);
    }

    @Override // X.AbstractC1712730uYu
    public final void LJ(SessionInfo sessionInfo, List<Message> list) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        String conversationId = sessionInfo.getConversationId();
        if (list != null && !list.isEmpty() && conversationId != null && conversationId.length() != 0) {
            C1715460udJ.LIZ(LIZJ, Integer.valueOf(sessionInfo.getChatType()), new ALambdaS115S1200000_34(conversationId, (String) list, (List<Message>) sessionInfo, (SessionInfo) 5));
        }
    }

    public static void LJIIJ(int i, long j, PreloadScene preloadScene) {
        if (LIZLLL && preloadScene == PreloadScene.SMART_PREDICT) {
            IMLog2.LJIIJ(ImPreloadHelper.LIZ, "nita has preload", null);
            return;
        }
        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start preload nita  preloadScene: ");
        sb.append(preloadScene);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        C1715460udJ.LIZ(LIZJ, Integer.valueOf(i), new ALambdaS16S0101100_34(i, j, preloadScene, 0));
    }

    public static Pair LJIIIZ(Activity activity, int i, ViewGroup parent, String nitaTag, String conversationId) throws Throwable {
        int i2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(nitaTag, "nitaTag");
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        try {
            if (ImPerfMonitor.LJIIIZ(conversationId)) {
                Nita.INSTANCE.getClass();
                if (Nita.LJIIJJI(i, activity, nitaTag)) {
                    if (ImBigFontModeLockAndMemOpt.LIZ()) {
                        IMModuleTag iMModuleTag = ImPreloadHelper.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("nita cache hit for ");
                        sb.append(nitaTag);
                        sb.append('}');
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    } else {
                        IMModuleTag iMModuleTag2 = ImPreloadHelper.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("nita cache hit for ");
                        sb2.append(nitaTag);
                        sb2.append(' ');
                        sb2.append(activity.getResources().getResourceName(i));
                        IMLog2.LJIIJ(iMModuleTag2, StringBuilderCache.release(sb2), null);
                    }
                    i2 = 1;
                } else {
                    if (ImBigFontModeLockAndMemOpt.LIZ()) {
                        IMModuleTag iMModuleTag3 = ImPreloadHelper.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("nita cache missed for ");
                        sb3.append(nitaTag);
                        sb3.append('}');
                        IMLog2.LJIIJ(iMModuleTag3, StringBuilderCache.release(sb3), null);
                    } else {
                        IMModuleTag iMModuleTag4 = ImPreloadHelper.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("nita cache missed for ");
                        sb4.append(nitaTag);
                        sb4.append(' ');
                        sb4.append(activity.getResources().getResourceName(i));
                        IMLog2.LJIIJ(iMModuleTag4, StringBuilderCache.release(sb4), null);
                    }
                    i2 = 0;
                }
            } else {
                i2 = -1;
            }
            return new Pair(((AbsGlobalNitaView) Nita.INSTANCE.getNitaView(nitaTag)).getReuseViewWithActvity(i, activity, false), Integer.valueOf(i2));
        } catch (NitaViewNotFindException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.pre1.loa.NitaPreloader", "gprev", "com/bytedance/nita/exception/NitaViewNotFindException", ProfileManager.VERSION);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), i, parent, false);
            IMModuleTag iMModuleTag5 = ImPreloadHelper.LIZ;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("nita cache missed2 for ");
            sb5.append(nitaTag);
            sb5.append(' ');
            sb5.append(activity.getResources().getResourceName(i));
            sb5.append("，e:");
            sb5.append(e.getMessage());
            IMLog2.LJIIJ(iMModuleTag5, StringBuilderCache.release(sb5), null);
            return new Pair(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, -1);
        }
    }
}
