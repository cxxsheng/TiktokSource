package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.incentivechat;

import X.C1723450uqC;
import X.C1725180usz;
import X.C1725190ut0;
import X.C1736990vC2;
import X.C1737230vCQ;
import X.C1737480vCp;
import X.C1849320y7D;
import X.C1866710yZG;
import X.InterfaceC1725130usu;
import X.InterfaceC1725230ut4;
import X.InterfaceC1725340utF;
import X.InterfaceC1730220v17;
import X.InterfaceC1737520vCt;
import X.InterfaceC559030LpS;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.CommonResources;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.ResourceTriggerType;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.incentivechat.IncentiveAnimationHandler;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.commonresource.CommonResourceManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class IncentiveAnimationHandler implements InterfaceC1725130usu {
    public final SessionInfo LIZ;
    public final InterfaceC1730220v17 LIZIZ;
    public String LIZJ;
    public final Lazy LIZLLL;
    public final String LJ;
    public final String LJFF;

    @Override // X.InterfaceC1725130usu
    public final int LIZJ() {
        return ResourceTriggerType.INCENTIVECHAT.getValue();
    }

    public final String LJI() {
        return (String) this.LIZLLL.getValue();
    }

    public final String LJFF() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LIZIZ());
        if (this.LIZ.isGroupChat()) {
            str = this.LJFF;
        } else {
            str = this.LJ;
        }
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00c0, code lost:
    
        if (r5.LIZ == 2) goto L45;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1725130usu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.InterfaceC1725230ut4 LIZLLL(X.InterfaceC1711580uX3 r11) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.incentivechat.IncentiveAnimationHandler.LIZLLL(X.0uX3):X.0ut4");
    }

    public IncentiveAnimationHandler(SessionInfo sessionInfo, InterfaceC1730220v17 listener) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = sessionInfo;
        this.LIZIZ = listener;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 257));
        this.LJ = "incentive_chat_animate";
        this.LJFF = "incentive_chat_animate_group";
    }

    @Override // X.InterfaceC1725130usu
    public final void LJ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 source) {
        String str;
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(source, "source");
        C1725190ut0.LIZIZ(player, source);
        if (source instanceof C1725180usz) {
            this.LIZIZ.LIZIZ();
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.getConversationId());
            if (conversationLJII == null) {
                return;
            }
            String str2 = this.LIZJ;
            if (str2 == null) {
                str2 = ProfileManager.VERSION;
            }
            ConversationExtKt.LLLII(conversationLJII, "a:incentive_chat_animated_tag", str2, true);
            InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
            if (this.LIZ.isGroupChat()) {
                str = "group";
            } else {
                str = "private";
            }
            C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
            c1849320y7D.LJJIFFI("chat_type", str);
            C1866710yZG.LJFF("invite_chat_open_vision_show", c1849320y7D.builder());
        }
    }

    @Override // X.InterfaceC1725130usu
    public final boolean LIZIZ(final Function2 callback, InterfaceC1725230ut4 interfaceC1725230ut4) {
        Object next;
        Integer numLIZJ;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (interfaceC1725230ut4 instanceof C1725180usz) {
            C1725180usz c1725180usz = (C1725180usz) interfaceC1725230ut4;
            if (c1725180usz.LIZJ) {
                C1736990vC2 c1736990vC2 = CommonResourceManager.LIZ;
                CommonResourceManager.LIZIZ(c1725180usz.LIZIZ, CommonResourceManager.SceneFrom.SCENE_STRATEGY.getValue(), callback);
            } else {
                StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
                Iterator it = ((ArrayList) StrategyConfigManager.LJIIJJI()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((CommonResources) next).getName(), LJI())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                CommonResources commonResources = (CommonResources) next;
                if (commonResources != null) {
                    final String name = commonResources.getName();
                    String strLIZLLL = commonResources.LIZLLL();
                    if (name != null && strLIZLLL != null) {
                        C1737480vCp c1737480vCp = new C1737480vCp();
                        c1737480vCp.LIZIZ = strLIZLLL;
                        c1737480vCp.LIZJ = LJFF();
                        c1737480vCp.LIZLLL = name;
                        Integer numLIZJ2 = commonResources.LIZJ();
                        boolean z = true;
                        if ((numLIZJ2 == null || numLIZJ2.intValue() != 1) && ((numLIZJ = commonResources.LIZJ()) == null || numLIZJ.intValue() != 2)) {
                            z = false;
                        }
                        c1737480vCp.LJFF = z;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(LJFF());
                        sb.append('/');
                        sb.append(commonResources.LJ());
                        c1737480vCp.LJI = StringBuilderCache.release(sb);
                        c1737480vCp.LJII = new AbsDownloadListener() { // from class: X.05gZ
                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onCanceled(DownloadInfo downloadInfo) {
                                super.onCanceled(downloadInfo);
                                IMLog.LIZJ("zyh downloadGiftAnim onCanceled");
                                callback.invoke(Boolean.FALSE, "");
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onSuccessed(DownloadInfo entity) {
                                Intrinsics.checkNotNullParameter(entity, "entity");
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("zyh downloadGiftAnim onSuccessed ");
                                sb2.append(entity);
                                IMLog.i(StringBuilderCache.release(sb2));
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                super.onFailed(downloadInfo, baseException);
                                IMLog.LIZJ("zyh downloadGiftAnim onFailed");
                                callback.invoke(Boolean.FALSE, "");
                            }
                        };
                        c1737480vCp.LJIIIIZZ = new InterfaceC1737520vCt() { // from class: X.0v16
                            @Override // X.InterfaceC1737520vCt
                            public final void unZipFailed() {
                                IMLog.LIZJ("zyh unZipGiftAnim Failed");
                                callback.invoke(Boolean.FALSE, "");
                            }

                            @Override // X.InterfaceC1737520vCt
                            public final void unZipSucceed(String str) {
                                if (str != null) {
                                    IncentiveAnimationHandler incentiveAnimationHandler = this;
                                    String str2 = name;
                                    Function2<Boolean, String, Unit> function2 = callback;
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(incentiveAnimationHandler.LJFF());
                                    sb2.append('/');
                                    sb2.append(str2);
                                    C0HQ8.LJII(StringBuilderCache.release(sb2));
                                    function2.invoke(Boolean.TRUE, str);
                                }
                            }
                        };
                        EmojiServiceProxy.get().LJJIIJZLJL(c1737480vCp, "im_incentive_chat_special");
                        return false;
                    }
                }
            }
        }
        return false;
    }

    @Override // X.InterfaceC1725130usu
    public final void LIZ(InterfaceC1725340utF<?> player, InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (interfaceC1725230ut4 instanceof C1725180usz) {
            this.LIZIZ.LIZ();
        }
    }
}
