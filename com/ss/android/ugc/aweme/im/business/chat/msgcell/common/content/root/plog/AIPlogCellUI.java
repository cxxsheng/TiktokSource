package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog;

import X.AbstractC1745650vQ0;
import X.C05I4;
import X.C1708980uSr;
import X.C1710880uVv;
import X.C1725770utw;
import X.C1736770vBg;
import X.C1743720vMt;
import X.C1745320vPT;
import X.C1745590vPu;
import X.C1745670vQ2;
import X.C1849320y7D;
import X.C1854630yFm;
import X.C1866710yZG;
import X.C1CRP;
import X.C20433614qh;
import X.C2234501CQz;
import X.C2299971Etc;
import X.C403910Flq;
import X.C408150Fsg;
import X.C571770MNw;
import X.InterfaceC1702450uIK;
import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.larus.business.markdown.api.model.CustomMarkDownInfo;
import com.larus.business.markdown.api.model.MarkdownContent;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.abtest.PlogMobSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.container.ContentAndSireContainerUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogState;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.markdown.IMMarkDownMsgTextView;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.PlogStreamDotSpanProvider;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.ai.stream.StreamRepository;
import com.ss.android.ugc.aweme.im.business.chat.root.roomapi.ChatRoomApiUtil;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import com.ss.android.ugc.aweme.im.business.chatthemesettingpge.BubbleSkinHelper;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.extension.UnitExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.PlogMsgUtils;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AIPlogMsgContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemBaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemThinkContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemType;
import com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogStreamContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.setting.ImCellUseOpt2Settings;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.random.Random;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import t.TimonTransmit;

/* loaded from: classes29.dex */
public class AIPlogCellUI extends AbsCellUI<AIPlogState> implements InterfaceC1702450uIK {
    public ViewGroup contentContainer;
    public Message curMessage;
    public String curMsgId;
    public Disposable disposable;
    public boolean hasLogged;
    public int maxWidth;
    public List<PlogElement> renderPlogElement;
    public boolean skipUpdate;
    public String taskId;
    public Integer textColor;
    public C1745590vPu thinkPlogBlock;
    public final Set<ViewGroup> bubbleContainerSet = new LinkedHashSet();
    public final Lazy roomStateServiceLogic$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 407));
    public final Lazy spanProvider$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 489));
    public boolean uiStreamFinished = true;
    public String omitText = CommonExtKt.LJIIJJI(R.string.__res_0x7f114baf);
    public String toUpdateText = CommonExtKt.LJIIJJI(R.string.__res_0x7f114653);
    public boolean isChatRoomStateNormal = true;
    public final List<AbstractC1745650vQ0<?>> cellList = new ArrayList();
    public final Lazy defaultPlogElement$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 488));
    public final Lazy updatePlogElement$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 490));

    public void onAnswerStart() {
    }

    public void onStreamInterrupt() {
    }

    public void onStreamStart() {
    }

    public final Message getCurMessage() {
        return this.curMessage;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        ImCellUseOpt2Settings.LIZ();
        return R.id.c_b_res_0x7f0a1945;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710670uVa
    public ViewGroup.LayoutParams getLayoutParams() {
        return new FrameLayout.LayoutParams(-2, -2);
    }

    private final List<PlogElement> getDefaultPlogElement() {
        return (List) this.defaultPlogElement$delegate.getValue();
    }

    private final List<PlogElement> getUpdatePlogElement() {
        return (List) this.updatePlogElement$delegate.getValue();
    }

    private final void showInitElement() {
        contentRender((List) PlogMsgUtils.LIZ.getValue(), this.curMessage, false);
    }

    private final void showToUpdate() {
        contentRender(getUpdatePlogElement(), this.curMessage, true);
    }

    public final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return (ChatRoomStateServiceLogic) this.roomStateServiceLogic$delegate.getValue();
    }

    public final PlogStreamDotSpanProvider getSpanProvider() {
        return (PlogStreamDotSpanProvider) this.spanProvider$delegate.getValue();
    }

    @Override // X.InterfaceC1702450uIK
    public C571770MNw provideBackgroundConfig() {
        return new C571770MNw(R.id.tqf, false, false, 6);
    }

    private final boolean isMessageExpired() {
        long createdAt;
        long serverTimeMillis = TimeUtils.getServerTimeMillis();
        Message message = this.curMessage;
        if (message != null) {
            createdAt = message.getCreatedAt();
        } else {
            createdAt = 0;
        }
        if (serverTimeMillis - createdAt > 60000) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Iterator<T> it = this.cellList.iterator();
        while (it.hasNext()) {
            ((AbstractC1745650vQ0) it.next()).LIZJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void unBind() {
        super.unBind();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
        getSpanProvider().LIZ();
        this.disposable = null;
    }

    private final void mobAIChatConsumptionTime() {
        String string;
        Map<String, Long> map = StreamRepository.LJI;
        Long lLIZJ = C1708980uSr.LIZJ(this.curMessage);
        String string2 = null;
        if (lLIZJ != null) {
            string = lLIZJ.toString();
        } else {
            string = null;
        }
        Long l = (Long) ((LinkedHashMap) map).get(string);
        if (l != null) {
            C1854630yFm.LIZLLL(String.valueOf(System.currentTimeMillis() - l.longValue()));
            Long lLIZJ2 = C1708980uSr.LIZJ(this.curMessage);
            if (lLIZJ2 != null) {
                string2 = lLIZJ2.toString();
            }
            TypeIntrinsics.asMutableMap(map).remove(string2);
        }
    }

    public SessionInfo getSessionInfo() {
        String strCellName;
        AbsCellLogic absCellLogic;
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (absCellLogic = (AbsCellLogic) cellInteractLIZ.LJIJI(AIPlogCellLogic.class)) != null) {
            strCellName = absCellLogic.cellName();
        } else {
            strCellName = null;
        }
        CellInteract cellInteractLIZ2 = getMHolderContext().LIZ();
        if (cellInteractLIZ2 == null) {
            return null;
        }
        return cellInteractLIZ2.LJ(strCellName);
    }

    public final void tryInterruptStream() {
        PlogItemBaseContent realContent;
        PlogStreamContent plogStreamContent;
        int length;
        Message message;
        String conversationId;
        Message message2;
        Long lLIZJ;
        String streamString;
        PlogElement plogElement;
        this.skipUpdate = true;
        List<PlogElement> list = this.renderPlogElement;
        String conversationId2 = null;
        if (list != null && (plogElement = (PlogElement) CollectionsKt___CollectionsKt.last((List) list)) != null) {
            realContent = plogElement.getRealContent();
        } else {
            realContent = null;
        }
        if (realContent instanceof PlogStreamContent) {
            plogStreamContent = (PlogStreamContent) realContent;
        } else {
            plogStreamContent = null;
        }
        int size = 0;
        if (plogStreamContent != null && (streamString = plogStreamContent.getStreamString()) != null) {
            length = streamString.length();
        } else {
            length = 0;
        }
        List<String> list2 = StreamRepository.LIZLLL;
        Message message3 = this.curMessage;
        if (message3 != null) {
            conversationId2 = message3.getConversationId();
        }
        StreamRepository.LIZIZ(length, conversationId2, this.renderPlogElement);
        Message message4 = this.curMessage;
        if ((message4 == null || C1708980uSr.LJFF(message4) == null) && (message = this.curMessage) != null) {
            List<PlogElement> list3 = this.renderPlogElement;
            if (list3 != null) {
                size = list3.size();
            }
            C1708980uSr.LJIIL(size, length, message);
            StreamRepository.LJIIIIZZ.add(message);
        }
        Message message5 = this.curMessage;
        if (message5 != null && (conversationId = message5.getConversationId()) != null && (message2 = this.curMessage) != null && (lLIZJ = C1708980uSr.LIZJ(message2)) != null) {
            ChatRoomApiUtil.LIZ.requestStreamInterrupt(new C408150Fsg(C1708980uSr.LJIIIIZZ(this.curMessage), conversationId, Long.valueOf(lLIZJ.longValue()))).onErrorResumeNext(Observable.empty()).subscribeOn(Schedulers.io()).subscribe();
            onStreamInterrupt();
        }
    }

    public final void setCurMessage(Message message) {
        this.curMessage = message;
    }

    private final void resizeCellList(List<? extends AbstractC1745650vQ0<?>> list) {
        Iterator<T> it = list.iterator();
        int i = 0;
        while (it.hasNext()) {
            int i2 = i + 1;
            AbstractC1745650vQ0 abstractC1745650vQ0 = (AbstractC1745650vQ0) it.next();
            View viewLIZLLL = abstractC1745650vQ0.LIZJ;
            if (viewLIZLLL == null) {
                viewLIZLLL = abstractC1745650vQ0.LIZLLL();
            }
            if (i == 0) {
                UnitExtensionKt.setMargins(viewLIZLLL, 0, 0, 0, 0);
            } else {
                UnitExtensionKt.setMargins(viewLIZLLL, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            }
            i = i2;
        }
    }

    public final void checkIsAnswerStart(C1725770utw c1725770utw) {
        String type;
        Map<String, String> localExt;
        Map<String, String> localExt2;
        List<PlogElement> list = c1725770utw.LIZLLL;
        if (list == null) {
            return;
        }
        PlogElement plogElement = (PlogElement) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        String str = null;
        if (plogElement != null) {
            type = plogElement.getType();
        } else {
            type = null;
        }
        if (Intrinsics.areEqual(type, PlogItemType.INSTANCE.getTHINK()) && list.size() > 1) {
            Message message = this.curMessage;
            if (message != null && (localExt2 = message.getLocalExt()) != null) {
                str = localExt2.get("answer_start");
            }
            if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                Message message2 = this.curMessage;
                if (message2 != null && (localExt = message2.getLocalExt()) != null) {
                    localExt.put("answer_start", ProfileManager.VERSION);
                }
                C1736770vBg.LJJII(this.curMessage);
                onAnswerStart();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        super.onViewCreated(parent);
        Context context = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getItemView(), R.id.acq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.thinkPlogBlock = new C1745590vPu(context, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        SessionInfo sessionInfo = getSessionInfo();
        if (sessionInfo != null && sessionInfo.isInPadMode()) {
            this.maxWidth = C1743720vMt.LIZIZ(getMHolderContext().getContext());
        } else {
            this.maxWidth = C1743720vMt.LIZ(0, getMHolderContext().getContext(), true);
        }
    }

    private final void updateContentBg(AIPlogState aIPlogState) {
        Object parent;
        ViewParent parent2;
        final ViewGroup viewGroup;
        ViewParent parent3;
        final ViewGroup viewGroup2;
        Object objCreateFailure;
        final Integer numValueOf;
        ViewGroup viewGroup3;
        View view;
        View containerView;
        ContentAndSireContainerUI contentAndSireContainerUI = (ContentAndSireContainerUI) getMHolderContext().LJFF(ContentAndSireContainerUI.class);
        Message msg = null;
        if (contentAndSireContainerUI != null && (containerView = contentAndSireContainerUI.getContainerView()) != null) {
            parent = containerView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ConstraintLayout) && (view = (View) parent) != null) {
            parent2 = view.getParent();
        } else {
            parent2 = null;
        }
        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tqf);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                parent3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getParent();
            } else {
                parent3 = null;
            }
            if ((parent3 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent3) != null) {
                this.bubbleContainerSet.add(viewGroup2);
                for (ViewGroup viewGroup4 : this.bubbleContainerSet) {
                    BubbleSkinHelper.LIZ.getClass();
                    BubbleSkinHelper.LJII(viewGroup4);
                }
                if (!Intrinsics.areEqual(viewGroup2, viewGroup)) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.tqf);
                    while (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && !Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewGroup)) {
                        Object parent4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getParent();
                        if (parent4 instanceof View) {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = (View) parent4;
                        } else {
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                        }
                        if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                            viewGroup3.setClipChildren(false);
                        }
                    }
                }
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.tqf);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        numValueOf = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getHeight());
                    } else {
                        numValueOf = null;
                    }
                    BubbleSkinHelper bubbleSkinHelper = BubbleSkinHelper.LIZ;
                    Integer numValueOf2 = Integer.valueOf(R.id.tqf);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e4w);
                    AIPlogState mState = getMState();
                    if (mState != null) {
                        msg = mState.getMsg();
                    }
                    RecyclerView recyclerView = getMHolderContext().getRecyclerView();
                    View itemView = getItemView();
                    bubbleSkinHelper.getClass();
                    BubbleSkinHelper.LJIIJJI(viewGroup2, R.id.tqf, numValueOf2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, msg, recyclerView, itemView, false, null, false);
                    objCreateFailure = Boolean.valueOf(TimonTransmit.android_view_View_post(viewGroup2, new Runnable() { // from class: X.0MaR
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ int b = R.id.tqf;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Integer numValueOf3;
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                            ViewGroup viewGroup5 = viewGroup2;
                            Message msg2 = null;
                            if ((viewGroup5 instanceof ViewGroup) && viewGroup5 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, this.b)) != null) {
                                numValueOf3 = Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getHeight());
                            } else {
                                numValueOf3 = null;
                            }
                            if (!Intrinsics.areEqual(numValueOf3, numValueOf)) {
                                BubbleSkinHelper bubbleSkinHelper2 = BubbleSkinHelper.LIZ;
                                ViewGroup viewGroup6 = viewGroup2;
                                int i = this.b;
                                Integer numValueOf4 = Integer.valueOf(i);
                                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.e4w);
                                AIPlogState mState2 = this.getMState();
                                if (mState2 != null) {
                                    msg2 = mState2.getMsg();
                                }
                                RecyclerView recyclerView2 = this.getMHolderContext().getRecyclerView();
                                View itemView2 = this.getItemView();
                                C571770MNw c571770MNwProvideBackgroundConfig = this.provideBackgroundConfig();
                                bubbleSkinHelper2.getClass();
                                BubbleSkinHelper.LJIIJJI(viewGroup6, i, numValueOf4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, msg2, recyclerView2, itemView2, false, c571770MNwProvideBackgroundConfig, false);
                            }
                        }
                    }));
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.plog.AIPlogCellUI", "updateContentBg", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("render bubble error ");
                    sb.append(thM1869exceptionOrNullimpl);
                    IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        if (C1710880uVv.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d1980, itemView, false, -1);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d1980, itemView, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tqf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.contentContainer = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    private final void fetchNewMsg(Conversation conversation, final Message message) {
        long jLongValue;
        Long longOrNull;
        long serverTimeMillis = TimeUtils.getServerTimeMillis();
        String str = message.getLocalExt().get("pull_msg_time");
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        if (serverTimeMillis - jLongValue > 30000) {
            message.getLocalExt().put("pull_msg_time", String.valueOf(serverTimeMillis));
            C1736770vBg.LJJII(message);
            MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
            long msgId = message.getMsgId();
            IRequestListener<Message> iRequestListener = new IRequestListener<Message>() { // from class: X.0K4c
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    Message message3 = message2;
                    if (message3 != null && message3.getMsgId() == message.getMsgId()) {
                        UpdateMessageParam.LJIIIIZZ.getClass();
                        C1736770vBg.LJJIFFI(message3, UpdateMessageParam.LJIIJ);
                    }
                }
            };
            messageOperatorImplLIZ.getClass();
            C20433614qh.LJIIZILJ().pullMsgByServerId(msgId, conversation, iRequestListener);
        }
    }

    public final boolean tryShowDisturbedLocal(Message message, AIPlogState aIPlogState) {
        int iIntValue;
        String streamString;
        PlogStreamContent plogStreamContent;
        PlogStreamContent plogStreamContent2;
        String str;
        Integer intOrNull;
        AIPlogMsgContent content;
        Integer numLJFF = C1708980uSr.LJFF(message);
        if (numLJFF != null) {
            int iIntValue2 = numLJFF.intValue();
            if (iIntValue2 == 0) {
                List<String> list = StreamRepository.LIZLLL;
                StreamRepository.LJIIIIZZ.add(message);
                getSpanProvider().LIZ();
                contentRender(getDefaultPlogElement(), this.curMessage, true);
                return true;
            }
            List<PlogElement> plogElements = this.renderPlogElement;
            PlogStreamContent plogStreamContentCloneByText = null;
            if ((plogElements != null || ((content = aIPlogState.getContent()) != null && (plogElements = content.getPlogElements()) != null)) && iIntValue2 > 0 && iIntValue2 <= plogElements.size()) {
                ArrayList arrayList = new ArrayList();
                List<String> list2 = StreamRepository.LIZLLL;
                StreamRepository.LJIIIIZZ.add(message);
                if (iIntValue2 > 1) {
                    try {
                        arrayList.addAll(plogElements.subList(0, iIntValue2 - 1));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.com.con4.roo.plog.AIPlogCellUI", "tryShowDisturbedLocal", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                PlogElement plogElement = (PlogElement) CollectionsKt___CollectionsKt.getOrNull(plogElements, iIntValue2 - 1);
                if (plogElement != null) {
                    if (plogElement.isStreamElement()) {
                        if (message == null || (str = message.getLocalExt().get("stream_disturbed_text_index")) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null) {
                            iIntValue = -1;
                        } else {
                            iIntValue = intOrNull.intValue();
                        }
                        PlogItemBaseContent realContent = plogElement.getRealContent();
                        if (!(realContent instanceof PlogStreamContent) || (plogStreamContent2 = (PlogStreamContent) realContent) == null || (streamString = plogStreamContent2.getStreamString()) == null) {
                            streamString = "";
                        }
                        if (iIntValue >= 0 && iIntValue <= streamString.length()) {
                            StringBuilder sb = StringBuilderCache.get();
                            String strSubstring = streamString.substring(0, iIntValue);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb.append(strSubstring);
                            sb.append(this.omitText);
                            String strRelease = StringBuilderCache.release(sb);
                            PlogItemBaseContent realContent2 = plogElement.getRealContent();
                            if ((realContent2 instanceof PlogStreamContent) && (plogStreamContent = (PlogStreamContent) realContent2) != null) {
                                plogStreamContentCloneByText = plogStreamContent.cloneByText(strRelease);
                            }
                            PlogElement plogElement2 = new PlogElement();
                            plogElement2.setType(plogElement.getType());
                            plogElement2.setRealContent(plogStreamContentCloneByText);
                            plogElement2.setContent(GsonUtil.LJIIJJI(plogStreamContentCloneByText));
                            arrayList.add(plogElement2);
                        } else {
                            arrayList.add(plogElement);
                        }
                    } else {
                        arrayList.add(plogElement);
                    }
                }
                getSpanProvider().LIZ();
                contentRender(arrayList, message, true);
                return true;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((AIPlogState) c05i4, i, (List<? extends Object>) list);
    }

    private final void renderAnswer(List<PlogElement> list, Message message, boolean z) {
        ViewGroup viewGroup = null;
        if (list.isEmpty()) {
            ViewGroup viewGroup2 = this.contentContainer;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                viewGroup2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
            this.cellList.clear();
            ViewGroup viewGroup3 = this.contentContainer;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
            } else {
                viewGroup = viewGroup3;
            }
            viewGroup.setVisibility(8);
            return;
        }
        ViewGroup viewGroup4 = this.contentContainer;
        if (viewGroup4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
            viewGroup4 = null;
        }
        int i = 0;
        viewGroup4.setVisibility(0);
        List<AbstractC1745650vQ0<?>> listFetchCellList = fetchCellList(list, message, z);
        if (this.cellList.size() > listFetchCellList.size()) {
            ViewGroup viewGroup5 = this.contentContainer;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                viewGroup5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup5);
            Iterator<T> it = listFetchCellList.iterator();
            while (it.hasNext()) {
                AbstractC1745650vQ0 abstractC1745650vQ0 = (AbstractC1745650vQ0) it.next();
                ViewGroup viewGroup6 = this.contentContainer;
                if (viewGroup6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                    viewGroup6 = null;
                }
                View viewLIZLLL = abstractC1745650vQ0.LIZJ;
                if (viewLIZLLL == null) {
                    viewLIZLLL = abstractC1745650vQ0.LIZLLL();
                }
                viewGroup6.addView(viewLIZLLL);
            }
        } else {
            Iterator<T> it2 = listFetchCellList.iterator();
            while (it2.hasNext()) {
                int i2 = i + 1;
                AbstractC1745650vQ0 abstractC1745650vQ02 = (AbstractC1745650vQ0) it2.next();
                if (i >= this.cellList.size()) {
                    ViewGroup viewGroup7 = this.contentContainer;
                    if (viewGroup7 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                        viewGroup7 = null;
                    }
                    View viewLIZLLL2 = abstractC1745650vQ02.LIZJ;
                    if (viewLIZLLL2 == null) {
                        viewLIZLLL2 = abstractC1745650vQ02.LIZLLL();
                    }
                    viewGroup7.addView(viewLIZLLL2);
                } else {
                    Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.cellList, i);
                    if (orNull != null && !Intrinsics.areEqual(orNull, abstractC1745650vQ02)) {
                        ViewGroup viewGroup8 = this.contentContainer;
                        if (viewGroup8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                            viewGroup8 = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeViewAt(viewGroup8, i);
                        ViewGroup viewGroup9 = this.contentContainer;
                        if (viewGroup9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("contentContainer");
                            viewGroup9 = null;
                        }
                        View viewLIZLLL3 = abstractC1745650vQ02.LIZJ;
                        if (viewLIZLLL3 == null) {
                            viewLIZLLL3 = abstractC1745650vQ02.LIZLLL();
                        }
                        viewGroup9.addView(viewLIZLLL3, i);
                    }
                }
                i = i2;
            }
        }
        resizeCellList(listFetchCellList);
        this.cellList.clear();
        this.cellList.addAll(listFetchCellList);
    }

    public final void contentRender(List<PlogElement> list, Message message, boolean z) {
        Object next;
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.renderPlogElement = list;
        boolean z2 = false;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                PlogElement plogElement = (PlogElement) obj;
                plogElement.setIndex(i);
                arrayList.add(plogElement);
                i = i2;
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next2 = it.next();
                if (((PlogElement) next2).isValid()) {
                    arrayList2.add(next2);
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (Intrinsics.areEqual(((PlogElement) next).getType(), PlogItemType.INSTANCE.getTHINK())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                PlogElement plogElement2 = (PlogElement) next;
                ArrayList arrayList3 = new ArrayList();
                Iterator it3 = arrayList2.iterator();
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    if (!Intrinsics.areEqual(((PlogElement) next3).getType(), PlogItemType.INSTANCE.getTHINK())) {
                        arrayList3.add(next3);
                    }
                }
                renderThinking(plogElement2, message, arrayList3.isEmpty(), z);
                renderAnswer(arrayList3, message, z);
                if (z && !this.hasLogged) {
                    Lazy lazy = PlogMsgUtils.LIZ;
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    int size = arrayList2.size();
                    if (Random.Default.nextDouble() < ((C403910Flq) PlogMobSettings.LIZIZ.getValue()).LIZ()) {
                        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                        c1849320y7D.LJJIFFI(Scene.SCENE_SERVICE, "message");
                        c1849320y7D.LJIJJLI(jCurrentTimeMillis2, "duration");
                        c1849320y7D.LJIL(size, "plog_size");
                        C1866710yZG.LJFF("plog_msg_render", c1849320y7D.builder());
                        z2 = true;
                    }
                    this.hasLogged = z2;
                }
                IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("render cost time: ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                return;
            }
        }
        if (z) {
            showToUpdate();
        } else {
            showInitElement();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0179, code lost:
    
        if (r10 == false) goto L78;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onBindState(final com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogState r12, int r13, java.util.List<? extends java.lang.Object> r14) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI.onBindState(com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogState, int, java.util.List):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0388  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x066d A[PHI: r9
      0x066d: PHI (r9v14 java.lang.String) = (r9v3 java.lang.String), (r9v15 java.lang.String) binds: [B:301:0x066b, B:299:0x0668] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:304:0x0671 A[PHI: r9
      0x0671: PHI (r9v13 java.lang.String) = (r9v3 java.lang.String), (r9v14 java.lang.String) binds: [B:301:0x066b, B:303:0x066f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0674 A[PHI: r8 r9
      0x0674: PHI (r8v28 java.lang.String) = (r8v37 java.lang.String), (r8v38 java.lang.String) binds: [B:305:0x0672, B:303:0x066f] A[DONT_GENERATE, DONT_INLINE]
      0x0674: PHI (r9v4 java.lang.String) = (r9v13 java.lang.String), (r9v14 java.lang.String) binds: [B:305:0x0672, B:303:0x066f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0678 A[PHI: r8 r9
      0x0678: PHI (r8v36 java.lang.String) = (r8v28 java.lang.String), (r8v37 java.lang.String) binds: [B:307:0x0676, B:305:0x0672] A[DONT_GENERATE, DONT_INLINE]
      0x0678: PHI (r9v12 java.lang.String) = (r9v4 java.lang.String), (r9v13 java.lang.String) binds: [B:307:0x0676, B:305:0x0672] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:310:0x067b A[PHI: r7 r8 r9
      0x067b: PHI (r7v23 java.lang.String) = (r7v7 java.lang.String), (r7v24 java.lang.String) binds: [B:307:0x0676, B:309:0x0679] A[DONT_GENERATE, DONT_INLINE]
      0x067b: PHI (r8v35 java.lang.String) = (r8v28 java.lang.String), (r8v36 java.lang.String) binds: [B:307:0x0676, B:309:0x0679] A[DONT_GENERATE, DONT_INLINE]
      0x067b: PHI (r9v11 java.lang.String) = (r9v4 java.lang.String), (r9v12 java.lang.String) binds: [B:307:0x0676, B:309:0x0679] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:312:0x067f A[PHI: r7 r8 r9
      0x067f: PHI (r7v8 java.lang.String) = (r7v23 java.lang.String), (r7v24 java.lang.String) binds: [B:311:0x067d, B:309:0x0679] A[DONT_GENERATE, DONT_INLINE]
      0x067f: PHI (r8v29 java.lang.String) = (r8v35 java.lang.String), (r8v36 java.lang.String) binds: [B:311:0x067d, B:309:0x0679] A[DONT_GENERATE, DONT_INLINE]
      0x067f: PHI (r9v5 java.lang.String) = (r9v11 java.lang.String), (r9v12 java.lang.String) binds: [B:311:0x067d, B:309:0x0679] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:357:0x07a3  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x07a9  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<X.AbstractC1745650vQ0<?>> fetchCellList(java.util.List<com.ss.android.ugc.aweme.im.sdk.chat.model.PlogElement> r45, com.bytedance.im.core.model.Message r46, boolean r47) {
        /*
            Method dump skipped, instructions count: 2023
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.plog.AIPlogCellUI.fetchCellList(java.util.List, com.bytedance.im.core.model.Message, boolean):java.util.List");
    }

    private final void renderThinking(PlogElement plogElement, Message message, boolean z, boolean z2) {
        boolean zLJIIJ;
        C1CRP richTextSpanInterceptNoTextView;
        boolean z3;
        String str;
        Map<String, String> localExt;
        IMMarkDownMsgTextView iMMarkDownMsgTextView;
        if (plogElement != null) {
            int index = plogElement.getIndex();
            if (message != null) {
                zLJIIJ = C1708980uSr.LJIIJ(message);
            } else {
                zLJIIJ = false;
            }
            C1745670vQ2 c1745670vQ2 = new C1745670vQ2(message, index, zLJIIJ, z, z2, this.maxWidth, getMHolderContext());
            C1745590vPu c1745590vPu = this.thinkPlogBlock;
            if (c1745590vPu != null) {
                PlogItemBaseContent realContent = plogElement.getRealContent();
                Intrinsics.checkNotNull(realContent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.plog.PlogItemThinkContent");
                PlogItemThinkContent data = (PlogItemThinkContent) realContent;
                Intrinsics.checkNotNullParameter(data, "data");
                c1745590vPu.LIZ(data, c1745670vQ2);
                int iDp2px = c1745670vQ2.LJFF - UnitUtils.dp2px(c1745590vPu.LIZ, 12.0d);
                if (iDp2px > 0 && (iMMarkDownMsgTextView = c1745590vPu.LJIIIIZZ) != null) {
                    iMMarkDownMsgTextView.setMaxWidthPx(iDp2px);
                }
                View view = c1745590vPu.LJII;
                if (view != null) {
                    view.setVisibility(0);
                }
                IMMarkDownMsgTextView iMMarkDownMsgTextView2 = c1745590vPu.LJIIIIZZ;
                if (iMMarkDownMsgTextView2 != null) {
                    iMMarkDownMsgTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c1745590vPu.LIZ, R.color.__res_0x7f060fa1));
                }
                String str2 = null;
                if (data.getMode() == 0) {
                    IMMarkDownMsgTextView iMMarkDownMsgTextView3 = c1745590vPu.LJIIIIZZ;
                    if (iMMarkDownMsgTextView3 != null) {
                        iMMarkDownMsgTextView3.setText(data.getText());
                    }
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    IMMarkDownMsgTextView iMMarkDownMsgTextView4 = c1745590vPu.LJIIIIZZ;
                    if (iMMarkDownMsgTextView4 != null) {
                        richTextSpanInterceptNoTextView = iMMarkDownMsgTextView4.getRichTextSpanInterceptNoTextView();
                    } else {
                        richTextSpanInterceptNoTextView = null;
                    }
                    String text = data.getText();
                    if (text == null) {
                        text = "";
                    }
                    if (!c1745670vQ2.LJ && c1745670vQ2.LIZLLL) {
                        z3 = false;
                    } else {
                        z3 = true;
                    }
                    MarkdownContent markdownContentLIZ = C2299971Etc.LIZ(richTextSpanInterceptNoTextView, text, z3, new CustomMarkDownInfo(0, null, null, null, false, false, null, 0.0f, 0, 0, 0, null, 0.0f, Float.valueOf(1.0f), 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, -8193, null), null);
                    if (richTextSpanInterceptNoTextView != null) {
                        richTextSpanInterceptNoTextView.setMarkdown(markdownContentLIZ);
                    }
                    IMModuleTag iMModuleTag = IMModuleTag.FORMAT_PLOG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TextPlogCell bindData cost ");
                    sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                    IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
                }
                Message message2 = c1745670vQ2.LIZ;
                if (message2 != null && (localExt = message2.getLocalExt()) != null) {
                    str2 = localExt.get(c1745590vPu.LJI);
                }
                c1745590vPu.LJIILL = !Intrinsics.areEqual(str2, ProfileManager.VERSION);
                c1745590vPu.LJFF();
                if (c1745670vQ2.LIZLLL) {
                    if (c1745670vQ2.LJ) {
                        TextView textView = c1745590vPu.LJIIJJI;
                        if (textView != null) {
                            textView.setText(c1745590vPu.LIZ.getString(R.string.__res_0x7f1132f8));
                        }
                    } else {
                        TextView textView2 = c1745590vPu.LJIIJJI;
                        if (textView2 != null) {
                            textView2.setText(c1745590vPu.LIZ.getString(R.string.__res_0x7f1132f9));
                        }
                    }
                } else {
                    TextView textView3 = c1745590vPu.LJIIJJI;
                    if (textView3 != null) {
                        textView3.setText(c1745590vPu.LIZ.getString(R.string.__res_0x7f1132f7));
                    }
                }
                ViewGroup viewGroup = c1745590vPu.LJIIL;
                if (viewGroup != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, new ACListenerS26S0200000_13(c1745590vPu, c1745670vQ2, 35));
                }
                if (c1745670vQ2.LIZLLL && !c1745670vQ2.LJ) {
                    if (PlatformAbility.LIZIZ.getApplication().isNightMode()) {
                        str = "ai_response_loading_night.json";
                    } else {
                        str = "ai_response_loading.json";
                    }
                    ViewGroup viewGroup2 = c1745590vPu.LJIILJJIL;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                    }
                    LottieAnimationView lottieAnimationView = c1745590vPu.LJIILIIL;
                    if (lottieAnimationView != null && lottieAnimationView.isAnimating()) {
                        return;
                    }
                    LottieAnimationView lottieAnimationView2 = c1745590vPu.LJIILIIL;
                    if (lottieAnimationView2 != null) {
                        lottieAnimationView2.setAnimation(str);
                    }
                    LottieAnimationView lottieAnimationView3 = c1745590vPu.LJIILIIL;
                    if (lottieAnimationView3 == null) {
                        return;
                    }
                    lottieAnimationView3.playAnimation();
                    return;
                }
                ViewGroup viewGroup3 = c1745590vPu.LJIILJJIL;
                if (viewGroup3 != null) {
                    viewGroup3.setVisibility(8);
                }
                LottieAnimationView lottieAnimationView4 = c1745590vPu.LJIILIIL;
                if (lottieAnimationView4 == null) {
                    return;
                }
                lottieAnimationView4.cancelAnimation();
                return;
            }
            return;
        }
        C1745590vPu c1745590vPu2 = this.thinkPlogBlock;
        if (c1745590vPu2 == null) {
            return;
        }
        c1745590vPu2.LJFF.setVisibility(8);
        LottieAnimationView lottieAnimationView5 = c1745590vPu2.LJIILIIL;
        if (lottieAnimationView5 == null) {
            return;
        }
        lottieAnimationView5.cancelAnimation();
    }
}
