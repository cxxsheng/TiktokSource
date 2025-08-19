package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render;

import X.AbstractC2324251Frg;
import X.AbstractC2324341Frp;
import X.AbstractC2325061Fsz;
import X.AbstractC2325341FtR;
import X.AbstractC2326051Fua;
import X.C14QC;
import X.C1708310uRm;
import X.C1919830zww;
import X.C19913012ov;
import X.C212602181t;
import X.C212603181u;
import X.C21292518Ee;
import X.C2301081EvP;
import X.C2322421Foj;
import X.C2324031FrK;
import X.C2324321Frn;
import X.C2324421Frx;
import X.C2324781FsX;
import X.C2324831Fsc;
import X.C2324911Fsk;
import X.C2324921Fsl;
import X.C2324991Fss;
import X.C2325001Fst;
import X.C2325021Fsv;
import X.C2325351FtS;
import X.C2325361FtT;
import X.C2325371FtU;
import X.C2325391FtW;
import X.C2325451Ftc;
import X.C2325651Ftw;
import X.C2325671Fty;
import X.C2325681Ftz;
import X.C2325751Fu6;
import X.C2325811FuC;
import X.C2325821FuD;
import X.C2325841FuF;
import X.C2325911FuM;
import X.C2325931FuO;
import X.C2326511FvK;
import X.C550160Lb9;
import X.InterfaceC1101290eei;
import X.InterfaceC2325011Fsu;
import X.InterfaceC2325031Fsw;
import X.InterfaceC2325401FtX;
import X.InterfaceC2325571Fto;
import X.InterfaceC2325641Ftv;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326041FuZ;
import Y.AConsumerS137S0100000_50;
import android.content.Context;
import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.widget.RemoteViews;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.middle.render.TextRender;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.ExtRequestInfo;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.net.search.SearchWordRequestData;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistorySendTextItem;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.ABUtils;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.util.DataUtil;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.ALambdaS99S1000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class RenderTaskAIManagerV2 implements InterfaceC2325641Ftv, InterfaceC2325571Fto {
    public final ShoppingGuideViewModel LIZ;
    public final Context LIZIZ;
    public final InterfaceC2325401FtX LIZJ;
    public final C2326511FvK LIZLLL;
    public final Function0<Unit> LJ;
    public final InterfaceC2325011Fsu LJFF;
    public final TextRender LJI;
    public final C2325351FtS LJII;
    public HistorySendTextItem LJIIIIZZ;
    public C2325391FtW LJIIIZ;
    public C2325371FtU LJIIJ;
    public final List<InterfaceC1101290eei> LJIIJJI;
    public final List<InterfaceC1101290eei> LJIIL;
    public final List<AbstractC2326051Fua> LJIILIIL;
    public final Map<String, C2325841FuF> LJIILJJIL;
    public C2325671Fty LJIILL;
    public C2325681Ftz LJIILLIIL;
    public boolean LJIIZILJ;
    public long LJIJ;
    public int LJIJI;
    public RenderStatus LJIJJ;

    @Override // X.InterfaceC2325571Fto
    public final void LJIILLIIL() {
        this.LJIIZILJ = false;
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJIIZILJ() {
        this.LJFF.remove();
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJIJJ() {
        this.LIZJ.LJII(false);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes42.dex */
    public static final class RenderStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RenderStatus[] $VALUES;
        public static final RenderStatus PROCESS;
        public static final RenderStatus SUCCESS;
        public static final RenderStatus UN_START;

        public static EnumEntries<RenderStatus> getEntries() {
            return $ENTRIES;
        }

        public static RenderStatus[] values() {
            return (RenderStatus[]) $VALUES.clone();
        }

        static {
            RenderStatus renderStatus = new RenderStatus("UN_START", 0);
            UN_START = renderStatus;
            RenderStatus renderStatus2 = new RenderStatus("PROCESS", 1);
            PROCESS = renderStatus2;
            RenderStatus renderStatus3 = new RenderStatus("SUCCESS", 2);
            SUCCESS = renderStatus3;
            RenderStatus[] renderStatusArr = {renderStatus, renderStatus2, renderStatus3};
            $VALUES = renderStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(renderStatusArr);
        }

        public static RenderStatus valueOf(String str) {
            return (RenderStatus) Enum.valueOf(RenderStatus.class, str);
        }

        public RenderStatus(String str, int i) {
        }
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJIJJLI() {
        this.LIZJ.LIZJ(ABUtils.LIZ(), false);
    }

    public final void LJJIJ() {
        this.LJIIZILJ = true;
        this.LJIJ = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIJZLJL() {
        C2325681Ftz c2325681Ftz = this.LJIILLIIL;
        if (c2325681Ftz != null) {
            QmiHandler.removeCallbacksAndMessages2(c2325681Ftz.LJFF, null);
        }
        this.LJIILLIIL = null;
        C2325671Fty c2325671Fty = this.LJIILL;
        if (c2325671Fty != null) {
            QmiHandler.removeCallbacksAndMessages2(c2325671Fty.LJFF, null);
        }
        this.LJIILL = null;
        Iterator it = ((LinkedHashMap) this.LJIILJJIL).entrySet().iterator();
        while (it.hasNext()) {
            C2325841FuF c2325841FuF = (C2325841FuF) ((Map.Entry) it.next()).getValue();
            Disposable disposable = c2325841FuF.LJFF;
            if (disposable != null) {
                disposable.dispose();
            }
            c2325841FuF.LJFF = null;
        }
        ((LinkedHashMap) this.LJIILJJIL).clear();
        Iterator it2 = ((ArrayList) this.LJIIJJI).iterator();
        while (it2.hasNext()) {
            this.LIZJ.LJIIJ(it2.next());
        }
        ((ArrayList) this.LJIIJJI).clear();
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJIJ(C2324321Frn card) {
        Intrinsics.checkNotNullParameter(card, "card");
        this.LJFF.LIZ(card);
    }

    @Override // X.InterfaceC2325641Ftv
    public final InterfaceC1101290eei LJIIL(Function1<? super InterfaceC1101290eei, Boolean> predicate) {
        Intrinsics.checkNotNullParameter(predicate, "predicate");
        return (InterfaceC1101290eei) CollectionsKt___CollectionsKt.lastOrNull((List) this.LIZJ.LIZLLL(new ALambdaS909S0100000_25(predicate, (Function1<? super RemoteViews, Unit>) 62)));
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJIILJJIL(InterfaceC1101290eei uiData) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        this.LIZJ.LJIIJ(uiData);
        ((ArrayList) this.LJIIL).remove(uiData);
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJJ(C19913012ov data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.LJIILIIL).add(new MessageNewBubbleRenderAITask(this, data));
    }

    public final void LJJIIZ(String str) {
        AbstractC2326051Fua abstractC2326051Fua = (AbstractC2326051Fua) CollectionsKt___CollectionsKt.getOrNull(this.LJIILIIL, this.LJIJI);
        if (abstractC2326051Fua instanceof MessageTextRenderAITask) {
            MessageTextRenderAITask messageTextRenderAITask = (MessageTextRenderAITask) abstractC2326051Fua;
            if (Intrinsics.areEqual(messageTextRenderAITask.LJI.LIZIZ, "local_text_-2147483648")) {
                C2325931FuO c2325931FuO = C2325931FuO.LIZJ;
                int i = messageTextRenderAITask.LJFF;
                c2325931FuO.getClass();
                if (C2325931FuO.LIZLLL < 0) {
                    C2325931FuO.LIZLLL = 1;
                    C2325931FuO.LJ = str;
                    C2325931FuO.LJFF = i;
                    return;
                }
                return;
            }
        }
        C2325931FuO.LIZJ.getClass();
        if (C2325931FuO.LIZLLL >= 0) {
            return;
        }
        C2325931FuO.LIZLLL = 0;
        C2325931FuO.LJ = str;
        C2325931FuO.LJFF = 0;
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJI(InterfaceC2326041FuZ historyDataSaver) throws JSONException {
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        LJJIIZ("net_end");
        this.LJIIZILJ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetEnd orderTaskListSize: ");
        sb.append(((ArrayList) this.LJIILIIL).size());
        sb.append(" isRendering: ");
        sb.append(this.LJIJJ);
        sb.append(" waitingReceiveData: ");
        sb.append(this.LJIIJ);
        C2324781FsX.LIZ("RenderTaskManager", StringBuilderCache.release(sb));
        RenderStatus renderStatus = this.LJIJJ;
        if (renderStatus == RenderStatus.SUCCESS) {
            LJJIIZI(historyDataSaver, (InterfaceC1101290eei) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIIL));
            return;
        }
        if (renderStatus == RenderStatus.UN_START) {
            this.LJ.invoke();
        }
        if (!((ArrayList) this.LJIILIIL).isEmpty()) {
            return;
        }
        C2325371FtU c2325371FtU = this.LJIIJ;
        if (c2325371FtU != null) {
            C2325391FtW c2325391FtW = this.LJIIIZ;
            HistorySendTextItem historySendTextItem = this.LJIIIIZZ;
            if (c2325391FtW != null && historySendTextItem != null) {
                C2325361FtT c2325361FtT = new C2325361FtT(historySendTextItem, c2325391FtW, this.LIZLLL.LIZIZ());
                ((ArrayList) this.LJIIJJI).add(c2325361FtT);
                this.LIZJ.LJIIIIZZ(c2325371FtU, c2325361FtT);
                this.LIZJ.LJIIJ(this.LJII);
            } else {
                this.LIZJ.LJIIJ(c2325371FtU, this.LJII);
            }
            this.LJIIJ = null;
            return;
        }
        this.LIZJ.LJIIJ(this.LJII);
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LIZIZ(InterfaceC1101290eei uiData, Object payloads) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.LIZJ.LIZIZ(uiData, payloads);
    }

    @Override // X.InterfaceC2325571Fto
    public final void LIZJ(C14QC data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        ((ArrayList) this.LJIILIIL).add(new MessageMoreCardRenderAITask(this.LIZ, this, this.LIZIZ, data, eventData));
    }

    @Override // X.InterfaceC2325571Fto
    public final void LIZLLL(C2325911FuM data, C2324921Fsl receiveEventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        ((ArrayList) this.LJIILIIL).add(new MessageTextRenderAITask(data, this.LJI, this, receiveEventData));
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJIIIIZZ(C2325911FuM data, C2324921Fsl receiveEventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        ((ArrayList) this.LJIILIIL).add(new MessageReplaceTextRenderAITask(data, this.LJI, this, receiveEventData));
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJIIIZ(C14QC data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        ((ArrayList) this.LJIILIIL).add(new MessageMoreCardReplaceRenderAITask(this.LIZ, this, this.LIZIZ, data, eventData));
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJIIJ(InterfaceC1101290eei oldUIData, AbstractC2324251Frg newUIData) {
        Intrinsics.checkNotNullParameter(oldUIData, "oldUIData");
        Intrinsics.checkNotNullParameter(newUIData, "newUIData");
        this.LIZJ.LJIIIIZZ(oldUIData, newUIData);
        C2322421Foj.LIZJ(oldUIData, newUIData, this.LJIIL);
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJJI(C1919830zww data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        ((ArrayList) this.LJIILIIL).add(new MessageFeedbackTagRenderAITask(this, data, eventData));
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJJIIJ(C2301081EvP data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        ((ArrayList) this.LJIILIIL).add(new MessageMoreDataRenderAITask(this, data, eventData));
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJFF(List<C2324321Frn> list, C2324921Fsl receiveEventData) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        for (C2324321Frn c2324321Frn : list) {
            ((ArrayList) this.LJIILIIL).add(new MessageCardRemoveRenderAITask(this, c2324321Frn));
        }
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJIILIIL(long j, String errorContent) {
        Intrinsics.checkNotNullParameter(errorContent, "errorContent");
        C2325371FtU c2325371FtU = this.LJIIJ;
        C2324831Fsc c2324831Fsc = new C2324831Fsc(TextRender.LIZJ(this.LJI, errorContent, null, false, 0, 62), j);
        c2324831Fsc.LJI = 1;
        if (c2325371FtU != null) {
            this.LIZJ.LJIIIIZZ(c2325371FtU, c2324831Fsc);
            this.LJIIJ = null;
        } else {
            this.LIZJ.LJI(new InterfaceC1101290eei[]{c2324831Fsc}, this.LJII);
        }
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJIILL(C212602181t data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        LJJIIZ("try_asking");
        this.LJIILLIIL = new C2325681Ftz(this, this.LJI, data, eventData.LIZ.LIZ, new ALambdaS881S0100000_50(this, 178));
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJIJI(C212603181u data, C2324921Fsl eventData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        LJJIIZ("try_asking");
        this.LJIILL = new C2325671Fty(this, this.LJI, data, eventData.LIZ.LIZ, new ALambdaS881S0100000_50(this, 177));
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJJII(AbstractC2325061Fsz uiData, InterfaceC1101290eei lastUIData) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        C2325371FtU c2325371FtU = this.LJIIJ;
        if (c2325371FtU != null) {
            this.LIZJ.LJIIIIZZ(c2325371FtU, uiData);
            this.LJIIJ = null;
        } else {
            this.LIZJ.LJIILIIL(new InterfaceC1101290eei[]{uiData}, lastUIData);
        }
        ((ArrayList) this.LJIIL).add(uiData);
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJ(List<C2324321Frn> list, C2324921Fsl receiveEventData) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        for (C2324321Frn c2324321Frn : list) {
            if (c2324321Frn.LIZIZ == 10000) {
                try {
                    objCreateFailure = (C2325811FuC) DataUtil.LIZIZ().fromJson(c2324321Frn.LIZ, C2325811FuC.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.mid.mes.ren.ren8", "repcar", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                C2325811FuC c2325811FuC = (C2325811FuC) objCreateFailure;
                if (c2325811FuC != null) {
                    String str = c2324321Frn.LIZLLL;
                    if (str == null) {
                        str = "";
                    }
                    LJIIIIZZ(new C2325911FuM(c2325811FuC, str, c2324321Frn.LJ), receiveEventData);
                }
            } else {
                ((ArrayList) this.LJIILIIL).add(new MessageCardReplaceRenderAITask(this.LIZ, this, this.LIZIZ, c2324321Frn, receiveEventData));
            }
        }
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJIIJJI(AbstractC2324341Frp uiData, InterfaceC1101290eei interfaceC1101290eei) {
        Intrinsics.checkNotNullParameter(uiData, "uiData");
        InterfaceC1101290eei interfaceC1101290eeiLJIIIZ = this.LIZJ.LJIIIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("appendSug lastUIData: ");
        sb.append(interfaceC1101290eei);
        sb.append(" listLastData: ");
        sb.append(interfaceC1101290eeiLJIIIZ);
        C2324781FsX.LIZ("RenderTaskManager", StringBuilderCache.release(sb));
        if (interfaceC1101290eei != null && Intrinsics.areEqual(interfaceC1101290eeiLJIIIZ, interfaceC1101290eei)) {
            this.LIZJ.LJIIJJI(uiData);
            ((ArrayList) this.LJIIJJI).add(uiData);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0eei] */
    @Override // X.InterfaceC2325571Fto
    public final void LJJIFFI(C2325391FtW sendData, InterfaceC2326041FuZ historyDataSaver) {
        Intrinsics.checkNotNullParameter(sendData, "sendData");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        RenderStatus renderStatus = this.LJIJJ;
        RenderStatus renderStatus2 = RenderStatus.PROCESS;
        if (renderStatus == renderStatus2 || this.LJIJI >= ((ArrayList) this.LJIILIIL).size()) {
            return;
        }
        this.LJIJJ = renderStatus2;
        ?? r0 = (InterfaceC1101290eei) CollectionsKt___CollectionsKt.lastOrNull((List) this.LJIIL);
        if (r0 != 0) {
            sendData = r0;
        }
        ((AbstractC2326051Fua) ((ArrayList) this.LJIILIIL).get(this.LJIJI)).LIZIZ(sendData, new ALambdaS881S0100000_50(this, 175), historyDataSaver);
    }

    @Override // X.InterfaceC2325571Fto
    public final void LJII(List<C2324321Frn> list, C2324921Fsl receiveEventData) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        for (C2324321Frn c2324321Frn : list) {
            int i = c2324321Frn.LIZIZ;
            if (i == 10000) {
                String strLIZLLL = C2324991Fss.LIZLLL(i);
                if (strLIZLLL == null) {
                    strLIZLLL = String.valueOf(c2324321Frn.LIZIZ);
                }
                LJJIIZ(strLIZLLL);
                try {
                    objCreateFailure = (C2325811FuC) DataUtil.LIZIZ().fromJson(c2324321Frn.LIZ, C2325811FuC.class);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aia.mid.mes.ren.ren8", "apcar", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                C2325821FuD c2325821FuD = null;
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                C2325811FuC c2325811FuC = (C2325811FuC) objCreateFailure;
                if (c2325811FuC != null) {
                    String str = c2324321Frn.LIZLLL;
                    if (str == null) {
                        str = "";
                    }
                    C2325911FuM c2325911FuM = new C2325911FuM(c2325811FuC, str, c2324321Frn.LJ);
                    LIZLLL(c2325911FuM, receiveEventData);
                    C2325451Ftc.LIZJ.getClass();
                    Iterator<C2325821FuD> it = C2325451Ftc.LJFF.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        C2325821FuD next = it.next();
                        if (Intrinsics.areEqual(next.LIZIZ, c2324321Frn)) {
                            c2325821FuD = next;
                            break;
                        }
                    }
                    C2325821FuD c2325821FuD2 = c2325821FuD;
                    if (c2325821FuD2 != null) {
                        c2325821FuD2.LIZIZ = c2325911FuM;
                    }
                }
            } else {
                String strLIZLLL2 = C2324991Fss.LIZLLL(i);
                if (strLIZLLL2 == null) {
                    strLIZLLL2 = String.valueOf(c2324321Frn.LIZIZ);
                }
                LJJIIZ(strLIZLLL2);
                ((ArrayList) this.LJIILIIL).add(new MessageCardRenderAITask(this.LIZ, this, this.LIZIZ, c2324321Frn, receiveEventData));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v22, types: [T, java.lang.Long] */
    public final void LJJIIZI(InterfaceC2326041FuZ interfaceC2326041FuZ, final InterfaceC1101290eei interfaceC1101290eei) throws JSONException {
        String strLIZ;
        String strLIZ2;
        final String strLIZ3;
        final SpannableStringBuilder spannableStringBuilderLIZJ;
        String strLIZ4;
        C2324921Fsl c2324921Fsl;
        int i;
        this.LJ.invoke();
        C2325931FuO c2325931FuO = C2325931FuO.LIZJ;
        c2325931FuO.getClass();
        if (!C2325931FuO.LJIIIIZZ && C2325931FuO.LJI > 0) {
            C2325931FuO.LJIIIIZZ = true;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("blocked", C2325931FuO.LIZLLL);
            jSONObject.put("intent_type", C2325931FuO.LJII);
            jSONObject.put("total_length", C2325931FuO.LJI);
            if (C2325931FuO.LIZLLL == 1) {
                i = C2325931FuO.LJI - C2325931FuO.LJFF;
            } else {
                i = 0;
            }
            jSONObject.put("blocked_length", i);
            String str = C2325931FuO.LJ;
            if (str == null) {
                str = "unknown";
            }
            jSONObject.put("blocked_card_name", str);
            jSONObject.put("EVENT_ORIGIN_FEATURE", "TEMAI");
            Iterator<String> itKeys = c2325931FuO.LIZ.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = c2325931FuO.LIZ.opt(next);
                if (objOpt != null) {
                    jSONObject.put(next, objOpt);
                }
            }
            jSONObject.put("log_id", c2325931FuO.LIZIZ);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("ec_perf_shopping_guide_text_print_block_rate", jSONObject, "com.ss.android.ugc.aweme.commerce.sdk.assistant.monitor.AssistantTextBlockMonitor", "com.ss.android.ugc.aweme.commerce.sdk.assistant.monitor.AssistantTextBlockMonitor", "tryReport", "()V", "0");
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (this.LJIJ > 0) {
            objectRef.element = Long.valueOf(SystemClock.elapsedRealtime() - this.LJIJ);
        }
        Iterator it = ((ArrayList) this.LJIIL).iterator();
        while (it.hasNext()) {
            InterfaceC1101290eei interfaceC1101290eei2 = (InterfaceC1101290eei) it.next();
            if ((interfaceC1101290eei2 instanceof AbstractC2324251Frg) && (c2324921Fsl = ((AbstractC2324251Frg) interfaceC1101290eei2).LJFF) != null) {
                c2324921Fsl.LIZIZ = true;
                c2324921Fsl.LIZLLL = (Long) objectRef.element;
                this.LIZJ.LIZIZ(interfaceC1101290eei2, interfaceC1101290eei2);
            }
        }
        interfaceC2326041FuZ.LJIL(new ALambdaS934S0100000_50(objectRef, 129));
        this.LIZJ.LJIIJ(this.LJII);
        final C2325671Fty c2325671Fty = this.LJIILL;
        SpannableStringBuilder spannableStringBuilderLIZJ2 = null;
        final String str2 = "<text font-color=\"#99161823\" font-size=\"14\" bold=\"false\">你还可以问我：</text>";
        if (c2325671Fty != null) {
            final ArrayList arrayList = new ArrayList();
            for (C1708310uRm c1708310uRm : c2325671Fty.LIZJ.LIZIZ) {
                arrayList.add(new C21292518Ee(c1708310uRm.LIZ, c1708310uRm.LIZIZ));
            }
            if (!arrayList.isEmpty()) {
                String str3 = c2325671Fty.LIZJ.LIZ;
                if (str3 == null || (strLIZ3 = C550160Lb9.LIZ(str3)) == null) {
                    strLIZ3 = "<text font-color=\"#99161823\" font-size=\"14\" bold=\"false\">你还可以问我：</text>";
                }
                String str4 = c2325671Fty.LIZJ.LIZJ;
                if (str4 != null && (strLIZ4 = C550160Lb9.LIZ(str4)) != null) {
                    spannableStringBuilderLIZJ = TextRender.LIZJ(c2325671Fty.LIZIZ, strLIZ4, null, false, 0, 62);
                } else {
                    spannableStringBuilderLIZJ = null;
                }
                c2325671Fty.LJFF.postDelayed(new Runnable() { // from class: X.1Ftn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C2324481Fs3 c2324481Fs3 = new C2324481Fs3(TextRender.LIZJ(c2325671Fty.LIZIZ, strLIZ3, null, false, 0, 62), arrayList, spannableStringBuilderLIZJ, c2325671Fty.LJ.invoke().longValue());
                        c2324481Fs3.LJIIJ = 1;
                        C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                        C212603181u c212603181u = c2325671Fty.LIZJ;
                        c2325451Ftc.getClass();
                        C2325451Ftc.LJIJJ(c2324481Fs3, c212603181u);
                        C2325671Fty c2325671Fty2 = c2325671Fty;
                        c2324481Fs3.LJIIIZ = c2325671Fty2.LIZLLL;
                        c2324481Fs3.LIZIZ = false;
                        c2324481Fs3.LIZLLL = 0;
                        c2325671Fty2.LIZ.LJIIJJI(c2324481Fs3, interfaceC1101290eei);
                        c2325671Fty.LIZ.LJIJJ();
                    }
                }, 1000L);
            }
        }
        final C2325681Ftz c2325681Ftz = this.LJIILLIIL;
        if (c2325681Ftz != null) {
            C2324781FsX.LIZ("MessageTryAskingRenderAITask", "run");
            final ArrayList arrayList2 = new ArrayList();
            for (C1708310uRm c1708310uRm2 : c2325681Ftz.LIZJ.LIZIZ) {
                arrayList2.add(new C21292518Ee(c1708310uRm2.LIZ, c1708310uRm2.LIZIZ));
            }
            if (!arrayList2.isEmpty()) {
                String str5 = c2325681Ftz.LIZJ.LIZ;
                if (str5 != null && (strLIZ2 = C550160Lb9.LIZ(str5)) != null) {
                    str2 = strLIZ2;
                }
                String str6 = c2325681Ftz.LIZJ.LIZJ;
                if (str6 != null && (strLIZ = C550160Lb9.LIZ(str6)) != null) {
                    spannableStringBuilderLIZJ2 = TextRender.LIZJ(c2325681Ftz.LIZIZ, strLIZ, null, false, 0, 62);
                }
                final SpannableStringBuilder spannableStringBuilder = spannableStringBuilderLIZJ2;
                c2325681Ftz.LJFF.postDelayed(new Runnable() { // from class: X.1Ftk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("real run lastUIData: ");
                        sb.append(interfaceC1101290eei);
                        C2324781FsX.LIZ("MessageTryAskingRenderAITask", StringBuilderCache.release(sb));
                        SpannableStringBuilder spannableStringBuilderLIZJ3 = TextRender.LIZJ(c2325681Ftz.LIZIZ, str2, null, false, 0, 62);
                        List<C21292518Ee> list = arrayList2;
                        SpannableStringBuilder spannableStringBuilder2 = spannableStringBuilder;
                        C2325681Ftz c2325681Ftz2 = c2325681Ftz;
                        C2324491Fs4 c2324491Fs4 = new C2324491Fs4(spannableStringBuilderLIZJ3, list, spannableStringBuilder2, c2325681Ftz2.LIZJ.LIZLLL, c2325681Ftz2.LJ.invoke().longValue());
                        c2324491Fs4.LJIIJJI = 1;
                        C2325451Ftc c2325451Ftc = C2325451Ftc.LIZJ;
                        C212602181t c212602181t = c2325681Ftz.LIZJ;
                        c2325451Ftc.getClass();
                        C2325451Ftc.LJIJJ(c2324491Fs4, c212602181t);
                        C2325681Ftz c2325681Ftz3 = c2325681Ftz;
                        c2324491Fs4.LJIIJ = c2325681Ftz3.LIZLLL;
                        c2324491Fs4.LIZIZ = false;
                        c2324491Fs4.LIZLLL = 0;
                        c2325681Ftz3.LIZ.LJIIJJI(c2324491Fs4, interfaceC1101290eei);
                        c2325681Ftz.LIZ.LJIJJ();
                    }
                }, 1000L);
            }
        }
        ((ArrayList) this.LJIILIIL).clear();
        ((ArrayList) this.LJIIL).clear();
        this.LJIJJ = RenderStatus.UN_START;
        this.LJIJI = 0;
        this.LJIIZILJ = false;
        this.LJIJ = 0L;
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJIL(List<C2324321Frn> list, C2324921Fsl receiveEventData, AbstractC2326051Fua target) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(receiveEventData, "receiveEventData");
        Intrinsics.checkNotNullParameter(target, "target");
        if (list.isEmpty() || (iIndexOf = ((ArrayList) this.LJIILIIL).indexOf(target)) < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new MessageCardReplaceRenderAITask(this.LIZ, this, this.LIZIZ, (C2324321Frn) it.next(), receiveEventData));
        }
        ((ArrayList) this.LJIILIIL).addAll(iIndexOf + 1, arrayList);
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LJJIII(InterfaceC1101290eei lastUIData, AbstractC2326051Fua curTask, InterfaceC2326041FuZ historyDataSaver) throws JSONException {
        Intrinsics.checkNotNullParameter(lastUIData, "lastUIData");
        Intrinsics.checkNotNullParameter(curTask, "curTask");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        this.LJIJI++;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderEnd orderTaskListSize: ");
        sb.append(((ArrayList) this.LJIILIIL).size());
        sb.append(" curIndex: ");
        sb.append(this.LJIJI);
        sb.append(" isNetWorking: ");
        sb.append(this.LJIIZILJ);
        C2324781FsX.LIZ("RenderTaskManager", StringBuilderCache.release(sb));
        if (curTask instanceof MessageTextRenderAITask) {
            C2325931FuO c2325931FuO = C2325931FuO.LIZJ;
            int i = ((BaseMessageTextRenderAITask) curTask).LJFF;
            c2325931FuO.getClass();
            C2325931FuO.LJI = i;
        }
        if (this.LJIJI >= ((ArrayList) this.LJIILIIL).size()) {
            this.LJIJJ = RenderStatus.SUCCESS;
            if (!this.LJIIZILJ) {
                LJJIIZI(historyDataSaver, lastUIData);
                return;
            }
            return;
        }
        ((AbstractC2326051Fua) ((ArrayList) this.LJIILIIL).get(this.LJIJI)).LIZIZ(lastUIData, new ALambdaS881S0100000_50(this, 176), historyDataSaver);
    }

    @Override // X.InterfaceC2325641Ftv
    public final void LIZ(String cardId, InterfaceC2326041FuZ historyDataSaver, boolean z) {
        C2325751Fu6 c2325751Fu6;
        String str;
        String str2;
        String str3;
        C2325001Fst c2325001FstLIZIZ;
        C2324911Fsk c2324911Fsk;
        Intrinsics.checkNotNullParameter(cardId, "cardId");
        Intrinsics.checkNotNullParameter(historyDataSaver, "historyDataSaver");
        Object obj = ((LinkedHashMap) this.LJIILJJIL).get(cardId);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryGetSearch: ");
        sb.append(obj);
        C2324781FsX.LIZ("RenderTaskManager", StringBuilderCache.release(sb));
        if (obj == null) {
            InterfaceC1101290eei interfaceC1101290eeiLJIIL = LJIIL(new ALambdaS99S1000000_50(cardId, 8));
            String str4 = null;
            if ((interfaceC1101290eeiLJIIL instanceof C2325751Fu6) && (c2325751Fu6 = (C2325751Fu6) interfaceC1101290eeiLJIIL) != null) {
                String string = c2325751Fu6.LJIIIZ.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                C2324921Fsl c2324921Fsl = c2325751Fu6.LJFF;
                String str5 = c2325751Fu6.LJIIIIZZ;
                if (c2324921Fsl != null) {
                    long j = this.LJIJ;
                    if (j > 0) {
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
                        int length = string.length();
                        C2325651Ftw c2325651Ftw = new C2325651Ftw();
                        c2325651Ftw.LJIIL = Integer.valueOf(length);
                        c2325651Ftw.LJIILIIL = Long.valueOf(jElapsedRealtime);
                        c2325651Ftw.LIZLLL = str5;
                        C2324911Fsk c2324911Fsk2 = c2324921Fsl.LIZ;
                        c2325651Ftw.LJFF = c2324911Fsk2.LJFF;
                        c2325651Ftw.LJ = c2324911Fsk2.LIZ;
                        c2325651Ftw.LJI = c2324911Fsk2.LJII;
                        c2325651Ftw.LJII = c2324911Fsk2.LJIIIIZZ;
                        c2325651Ftw.LJIIIIZZ = c2324911Fsk2.LJIIIZ;
                        c2325651Ftw.LJIIIZ = c2324911Fsk2.LJIIJ;
                        c2325651Ftw.LJIIJ = c2324911Fsk2.LJ;
                        c2325651Ftw.LJIIJJI = c2324911Fsk2.LIZLLL;
                        c2325651Ftw.LIZJ(this.LIZ, null, null);
                    }
                }
                if (!z) {
                    Map<String, C2325841FuF> map = this.LJIILJJIL;
                    C2325841FuF c2325841FuF = new C2325841FuF(this.LIZ, this.LJI, this.LIZJ, string);
                    String str6 = c2325841FuF.LIZLLL;
                    C2324921Fsl c2324921Fsl2 = c2325751Fu6.LJFF;
                    if (c2324921Fsl2 != null && (c2324911Fsk = c2324921Fsl2.LIZ) != null) {
                        str = c2324911Fsk.LIZ;
                    } else {
                        str = null;
                    }
                    final ALambdaS272S0300000_50 aLambdaS272S0300000_50 = new ALambdaS272S0300000_50(c2325841FuF, c2325751Fu6, historyDataSaver, 7);
                    InterfaceC2325031Fsw interfaceC2325031FswLIZ = C2325021Fsv.LIZ(c2325841FuF.LIZ);
                    if (interfaceC2325031FswLIZ != null && (c2325001FstLIZIZ = interfaceC2325031FswLIZ.LIZIZ()) != null) {
                        str2 = c2325001FstLIZIZ.LIZ;
                        str3 = c2325001FstLIZIZ.LIZJ;
                        str4 = c2325001FstLIZIZ.LIZLLL;
                    } else {
                        str2 = null;
                        str3 = null;
                    }
                    Disposable disposableSubscribe = ((InterfaceC2325711Fu2) c2325841FuF.LJ.getValue()).getSearchWord(new SearchWordRequestData(str6, str, str2, new ExtRequestInfo(str3, str4))).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS903S0100000_19(aLambdaS272S0300000_50, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 436), 29), new AConsumerS137S0100000_50((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.aiassistant.middle.message.render.MessageTextSearchRenderAITask$startSearchWordQuery$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            aLambdaS272S0300000_50.invoke(null);
                            return Unit.INSTANCE;
                        }
                    }, 29));
                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                    c2325841FuF.LJFF = disposableSubscribe;
                    map.put(cardId, c2325841FuF);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1FtS] */
    public RenderTaskAIManagerV2(ShoppingGuideViewModel shoppingGuideViewModel, Context context, C2324421Frx uiListOperator, C2326511FvK snowFlake, Function0 onChatReceiveAndRenderEnd, C2324031FrK topFlowOperate) {
        Intrinsics.checkNotNullParameter(uiListOperator, "uiListOperator");
        Intrinsics.checkNotNullParameter(snowFlake, "snowFlake");
        Intrinsics.checkNotNullParameter(onChatReceiveAndRenderEnd, "onChatReceiveAndRenderEnd");
        Intrinsics.checkNotNullParameter(topFlowOperate, "topFlowOperate");
        this.LIZ = shoppingGuideViewModel;
        this.LIZIZ = context;
        this.LIZJ = uiListOperator;
        this.LIZLLL = snowFlake;
        this.LJ = onChatReceiveAndRenderEnd;
        this.LJFF = topFlowOperate;
        this.LJI = new TextRender(shoppingGuideViewModel, context, new ALambdaS934S0100000_50(this, 130));
        final long jLIZIZ = snowFlake.LIZIZ();
        this.LJII = new AbstractC2325341FtR(jLIZIZ) { // from class: X.1FtS
        };
        this.LJIIJJI = new ArrayList();
        this.LJIIL = new ArrayList();
        this.LJIILIIL = new ArrayList();
        this.LJIILJJIL = new LinkedHashMap();
        this.LJIJJ = RenderStatus.UN_START;
    }
}
