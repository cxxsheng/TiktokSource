package com.bytedance.livesdk.preview;

import X.AnonymousClass0690;
import X.AnonymousClass0699;
import X.C1627510sLS;
import X.C468020IGv;
import X.C668110Q2k;
import X.C916950ZrO;
import X.C916970ZrQ;
import X.C922050Zzc;
import X.C924740a3x;
import X.C924750a3y;
import X.C924760a3z;
import X.C924770a40;
import X.C924780a41;
import X.C924790a42;
import X.C924800a43;
import X.C924820a45;
import X.C924840a47;
import X.C924860a49;
import X.C925740a5Z;
import X.C925750a5a;
import X.C925790a5e;
import X.C925820a5h;
import X.C925830a5i;
import X.C925840a5j;
import X.C926040a63;
import X.InterfaceC1162204Zt;
import X.InterfaceC1564405xf;
import X.InterfaceC916120Zq3;
import X.InterfaceC916960ZrP;
import X.InterfaceC920150ZwY;
import X.InterfaceC921980ZzV;
import X.InterfaceC925580a5J;
import X.InterfaceC925690a5U;
import Y.AConsumerS109S0100000_22;
import Y.AFunctionS455S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.asynclayoutinflater.view.AsyncLayoutInflater;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.tetris.layer.core.descriptor.LayerDescriptorList;
import com.bytedance.android.live.core.tetris.layer.initialization.LayerIndex;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.arch.CommonRoomContext;
import com.bytedance.android.livesdkapi.depend.log.LiveFeedMainMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.feed.arch.IComponentsAlign;
import com.bytedance.android.livesdkapi.feed.arch.PreViewRoomControllerLifeCycle;
import com.bytedance.android.livesdkapi.room.state.IRoomState;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.base.VHWidgetManager;
import com.bytedance.livesdk.preview.enter.EnterRoomManager;
import com.bytedance.livesdk.preview.event.VHDispatcher;
import com.bytedance.livesdk.preview.event.VHEvent;
import com.bytedance.livesdk.preview.merge.AbsMergeWidget;
import com.bytedance.livesdk.preview.merge.PreviewViewHolderStatus;
import com.bytedance.livesdk.preview.msg.LivePreviewMessageManagerWrapper;
import com.bytedance.livesdk.preview.preview.api.PreviewMergeFetchApi;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS166S0101000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS992S0100000_3;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public abstract class AbsPreviewDelegateViewHolder {
    public final Fragment LIZ;
    public final View LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Fragment LJ;
    public final FragmentManager LJFF;
    public final C925750a5a LJI;
    public final VHWidgetManager LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public Room LJIIJJI;
    public Long LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public final List<InterfaceC925690a5U> LJIILL;
    public final AnonymousClass0699 LJIILLIIL;
    public final VHPreviewContext LJIIZILJ;
    public final C925790a5e LJIJ;
    public C922050Zzc LJIJI;
    public boolean LJIJJ;
    public final DataCenter LJIJJLI;
    public C1627510sLS LJIL;
    public InterfaceC1564405xf LJJ;
    public Disposable LJJI;
    public Disposable LJJIFFI;
    public final IComponentsAlign LJJII;
    public Disposable LJJIII;
    public Disposable LJJIIJ;

    public IRoomEventHub LIZLLL() {
        return null;
    }

    public abstract Class<? extends VHPreviewContext> LJ();

    public abstract void LJI();

    public abstract C926040a63 LJII();

    public boolean LJIIJ() {
        return false;
    }

    public void LJIIL() {
    }

    public void LJIJI(Fragment lifeCycle, VHPreviewContext previewCtx) {
        Intrinsics.checkNotNullParameter(lifeCycle, "lifeCycle");
        Intrinsics.checkNotNullParameter(previewCtx, "previewCtx");
    }

    public void LJIJJ() {
    }

    public abstract void LJJ(Function1<? super Class<? extends C1627510sLS>, Unit> function1);

    public abstract void LJJI(Function3<? super FrameLayout, ? super Map<LayerIndex, Integer>, ? super LayerDescriptorList, Unit> function3);

    public abstract void LJJIFFI(Function1<? super Class<? extends VHWidget>, Unit> function1);

    public C922050Zzc LJFF() {
        return new C922050Zzc();
    }

    public final int LJJIJ() {
        return this.LJ.hashCode();
    }

    public final void LIZIZ() {
        LJIIIZ(C924790a42.LIZ, new ALambdaS853S0100000_22(this, 463));
    }

    public final void LJJIIJ() {
        LJIIIZ(C925820a5h.LIZ, new ALambdaS853S0100000_22(this, 467));
    }

    public final void LJJII() {
        if (this.LIZJ) {
            return;
        }
        InterfaceC920150ZwY interfaceC920150ZwY = this.LJIIZILJ.Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.release();
        }
        InterfaceC920150ZwY interfaceC920150ZwY2 = this.LJIIZILJ.Z;
        if (interfaceC920150ZwY2 != null) {
            interfaceC920150ZwY2.LIZ();
        }
        this.LJIIZILJ.Z = null;
    }

    public final void LJJIIJZLJL() {
        InterfaceC920150ZwY interfaceC920150ZwY;
        if (!this.LIZJ && (interfaceC920150ZwY = this.LJIIZILJ.Z) != null) {
            interfaceC920150ZwY.startMessage();
        }
        LJIIIZ(C925830a5i.LIZ, new ALambdaS853S0100000_22(this, 468));
        this.LJIJJ = true;
    }

    public final void LJJIIZ() {
        InterfaceC920150ZwY interfaceC920150ZwY;
        if (!this.LIZJ && (interfaceC920150ZwY = this.LJIIZILJ.Z) != null) {
            interfaceC920150ZwY.stopMessage(false);
        }
        LJIIIZ(C925840a5j.LIZ, new ALambdaS853S0100000_22(this, 469));
        this.LJIJJ = false;
    }

    public final void LJIJJLI() {
        this.LJIIZILJ.gl1(PreviewViewHolderStatus.ON_SELECT);
        if (this.LJIILLIIL.LIZIZ) {
            Iterator it = ((ArrayList) this.LJIILL).iterator();
            while (it.hasNext()) {
                ((InterfaceC925690a5U) it.next()).LJIIIIZZ();
            }
        }
        LJIIIZ(VHEvent.OnViewHolderSelect.LIZ, new ALambdaS853S0100000_22(this, 465));
    }

    public final void LJIL() {
        InterfaceC920150ZwY interfaceC920150ZwY;
        if (!this.LIZJ && (interfaceC920150ZwY = this.LJIIZILJ.Z) != null) {
            interfaceC920150ZwY.stopMessage(true);
        }
        this.LJIIZILJ.gl1(PreviewViewHolderStatus.UN_SELECT);
        LJIIIZ(VHEvent.OnViewHolderUnSelect.LIZ, new ALambdaS853S0100000_22(this, 466));
        C922050Zzc c922050Zzc = this.LJIJI;
        if (c922050Zzc != null) {
            c922050Zzc.LIZIZ = false;
        }
    }

    public final void LJJIIZI() {
        this.LJIIZILJ.gl1(PreviewViewHolderStatus.UN_BIND);
        this.LJIIJJI = null;
        this.LJIILJJIL = false;
        Disposable disposable = this.LJJI;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJJI = null;
        Disposable disposable2 = this.LJJIIJ;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.LJJIIJ = null;
        LJIIIZ(C924820a45.LIZ, new ALambdaS853S0100000_22(this, 470));
        if (this.LJIILLIIL.LIZIZ) {
            Iterator it = ((ArrayList) this.LJIILL).iterator();
            while (it.hasNext()) {
                ((InterfaceC925690a5U) it.next()).unBind();
            }
        }
        this.LJIIJ = false;
        ((C916950ZrO) this.LJII.f7899m.getValue()).LIZ = null;
        LJJII();
    }

    public final void LJIILJJIL() {
        ((C916950ZrO) this.LJII.f7899m.getValue()).LIZ = null;
        Iterator<AbsMergeWidget> it = this.LJII.c.LIZ.iterator();
        while (it.hasNext()) {
            this.LJII.HV(it.next());
        }
        LJIIIZ(C924800a43.LIZ, new ALambdaS853S0100000_22(this, 464));
        if (C668110Q2k.LIZ.getValue().booleanValue() && this.LJ.getHost() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = this.LJ.getChildFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.remove(this.LJII);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        if (this.LIZ.getActivity() != null) {
            FragmentTransaction fragmentTransactionBeginTransaction2 = this.LJFF.beginTransaction();
            fragmentTransactionBeginTransaction2.remove(this.LJ);
            fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
            String str = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("remove mLifecycleFragment hashcode=");
            sb.append(this.LJ.hashCode());
            LJJIII(str, StringBuilderCache.release(sb));
        }
        Disposable disposable = this.LJJIII;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LJJIII = null;
        InterfaceC1564405xf interfaceC1564405xf = this.LJJ;
        if (interfaceC1564405xf != null) {
            interfaceC1564405xf.release();
        }
        Disposable disposable2 = this.LJJIFFI;
        if (disposable2 != null) {
            disposable2.dispose();
        }
    }

    public final void LJIIJJI() {
        String string;
        Long l = this.LJIIZILJ.b;
        C1627510sLS c1627510sLSCreateInteractionContext = null;
        if (l != null) {
            string = l.toString();
        } else {
            string = null;
        }
        String str = this.LJIIZILJ.H;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VH-");
        sb.append(hashCode());
        LiveFeedMainMonitor.printFeedLog("feed", "initialize", string, str, StringBuilderCache.release(sb), "");
        this.LJIIIIZZ = LJIIJ();
        this.LJIIIZ = false;
        Lazy<LivePreviewVHMonitor> lazy = LivePreviewVHMonitor.LIZJ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveViewHolderSubView load async:");
        sb2.append(this.LJIIIIZZ);
        LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb2));
        this.LJII.q = LJII();
        LJJ(new ALambdaS906S0100000_22(this, 267));
        if (this.LJIILLIIL.LIZIZ) {
            IComponentsAlign iComponentsAlign = this.LJJII;
            if (iComponentsAlign != null) {
                c1627510sLSCreateInteractionContext = iComponentsAlign.createInteractionContext(this.LJIJJLI, this.LJ);
            }
            this.LJIL = c1627510sLSCreateInteractionContext;
            Iterator it = ((ArrayList) this.LJIILL).iterator();
            while (it.hasNext()) {
                ((InterfaceC925690a5U) it.next()).LIZIZ(this.LJ);
            }
            LJJI(new ALambdaS992S0100000_3(this, 4));
        }
        LJJIFFI(new ALambdaS906S0100000_22(this, 268));
        if (this.LJIILLIIL.LIZIZ) {
            this.LJJIFFI = this.LJIIZILJ.el1().onEvent().onErrorResumeNext(new ObservableSource() { // from class: X.0a4B
                @Override // io.reactivex.ObservableSource
                public final void subscribe(Observer<? super VHEvent> it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    it2.onNext(new VHEvent() { // from class: X.0a4A
                    });
                }
            }).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 263), 118), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 264), 118));
        }
        this.LJIIIZ = true;
        Integer numValueOf = Integer.valueOf(this.LJII.f);
        if (numValueOf != null && numValueOf.intValue() == 0 && this.LJIIIZ) {
            if (this.LJIIIIZZ) {
                LJIJJ();
            }
            Lazy<LivePreviewVHMonitor> lazy2 = LivePreviewVHMonitor.LIZJ;
            LJIIL();
        }
        LJIJI(this.LJ, this.LJIIZILJ);
    }

    public final void LJIIZILJ(int i) {
        LJIIIZ(new C924770a40(i), new ALambdaS166S0101000_22(this, i, 9));
    }

    public final void LJIILL(int i) {
        InterfaceC920150ZwY interfaceC920150ZwY;
        if (!this.LIZJ && (interfaceC920150ZwY = this.LJIIZILJ.Z) != null) {
            interfaceC920150ZwY.stopMessage(false);
        }
        LJIIIZ(new C924750a3y(i), new ALambdaS166S0101000_22(this, i, 7));
    }

    public final void LJIILLIIL(int i) {
        this.LJIIZILJ.gl1(PreviewViewHolderStatus.ON_PAUSE);
        LJIIIZ(new C924760a3z(i), new ALambdaS166S0101000_22(this, i, 8));
    }

    public final void LJIIIIZZ(VHEvent vHEvent) {
        if (vHEvent instanceof C924740a3x) {
            this.LJIIZILJ.el1().LIZ(new C924860a49(vHEvent));
            this.LJIIZILJ.el1().LIZ(vHEvent);
            this.LJIIZILJ.el1().LIZ(new C924840a47(vHEvent));
        } else if (vHEvent instanceof VHEvent.OnViewHolderSelect) {
            this.LJIIZILJ.el1().LIZ(new VHEvent(vHEvent) { // from class: X.0a48
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    Intrinsics.checkNotNullParameter(vHEvent, "event");
                }
            });
            this.LJIIZILJ.el1().LIZ(vHEvent);
        } else if (vHEvent instanceof C924820a45) {
            this.LJIIZILJ.el1().LIZ(vHEvent);
            this.LJIIZILJ.el1().LIZ(new VHEvent(vHEvent) { // from class: X.0a46
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                    Intrinsics.checkNotNullParameter(vHEvent, "event");
                }
            });
        } else {
            this.LJIIZILJ.el1().LIZ(vHEvent);
        }
    }

    public final void LJIJ(int i) {
        this.LJIIZILJ.gl1(PreviewViewHolderStatus.ON_SELECT);
        if (this.LJIILJJIL) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHolderResumeP");
            sb.append(this.LJIILJJIL);
            LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb));
            this.LJIILJJIL = false;
            LJIIIIZZ(new C924740a3x(this.LJIIJJI));
            LJIIIIZZ(VHEvent.OnViewHolderSelect.LIZ);
        }
        LJIIIZ(new C924780a41(i), new ALambdaS166S0101000_22(this, i, 10));
    }

    public final void LIZJ(Room room) {
        Long lValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchMergeRoomInfo, roomid = ");
        if (room != null) {
            lValueOf = Long.valueOf(room.getId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb));
        if (this.LJIIZILJ.getViewHolderStatus() != PreviewViewHolderStatus.INIT && this.LJIIZILJ.getViewHolderStatus() != PreviewViewHolderStatus.UN_BIND) {
            if (room == null) {
                return;
            }
            int i = C468020IGv.LIZ;
            PreviewMergeFetchApi.LIZ.getClass();
            PreviewMergeFetchApi previewMergeFetchApi = C925740a5Z.LIZIZ;
            long id = room.getId();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LJIIZILJ.j);
            sb2.append("-live_cell");
            this.LJJI = previewMergeFetchApi.fetchRoomInfo(id, StringBuilderCache.release(sb2), this.LJIIZILJ.A, i).subscribeOn(Schedulers.io()).map(new AFunctionS455S0100000_22(new ALambdaS906S0100000_22(this, 265), 6)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 266), 118), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, room, 56), 118));
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("fetchMergeRoomInfo, status error  ");
        sb3.append(this.LJIIZILJ.getViewHolderStatus());
        LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb3));
    }

    public final void LJIILIIL(Room room) {
        Long lValueOf;
        int iHashCode;
        String mergeTag;
        AbsMergeWidget absMergeWidget;
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewHolder onBind， ViewHolder hashcode=");
        sb.append(hashCode());
        LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb));
        this.LJIIJJI = room;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        this.LJIIL = lValueOf;
        C925790a5e c925790a5e = this.LJIJ;
        if (room != null) {
            iHashCode = room.hashCode();
        } else {
            iHashCode = 0;
        }
        C922050Zzc previewUnRecyclableData = LJFF();
        c925790a5e.getClass();
        Intrinsics.checkNotNullParameter(previewUnRecyclableData, "previewUnRecyclableData");
        if (c925790a5e.a.get(iHashCode) != null) {
            previewUnRecyclableData = c925790a5e.a.get(iHashCode);
        } else {
            c925790a5e.a.put(iHashCode, previewUnRecyclableData);
        }
        this.LJIJI = previewUnRecyclableData;
        this.LJIIZILJ.Z = LIZ(this.LIZ.getContext(), this.LJIIJJI);
        VHPreviewContext vHPreviewContext = this.LJIIZILJ;
        this.LJJIIJ = ((InterfaceC1162204Zt) vHPreviewContext.S.LIZ(vHPreviewContext, VHPreviewContext.H1[4])).onValueChanged().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 269), 118));
        InterfaceC920150ZwY interfaceC920150ZwY = this.LJIIZILJ.Z;
        if (interfaceC920150ZwY != null) {
            interfaceC920150ZwY.onBind();
        }
        DataCenter dataCenter = this.LJIJJLI;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_room", this.LJIIJJI);
        }
        this.LJIIZILJ.gl1(PreviewViewHolderStatus.ON_BIND);
        AnonymousClass0699 anonymousClass0699 = this.LJIILLIIL;
        if (anonymousClass0699.LIZ) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            C922050Zzc c922050Zzc = this.LJIJI;
            if (c922050Zzc != null) {
                j = c922050Zzc.LJIILL;
            } else {
                j = 0;
            }
            if (jCurrentTimeMillis - j <= new SettingKey<Long>() { // from class: X.04TQ
            }.getValue().longValue()) {
                LJJIII("PreviewMergeInteract", "fetchMergeRoomInfo, fetchInterval not ready");
                this.LJIIJ = true;
            } else {
                this.LJIILIIL = 1;
                LIZJ(this.LJIIJJI);
            }
        } else if (anonymousClass0699.LIZIZ) {
            this.LJIIJ = true;
        }
        C916950ZrO c916950ZrO = (C916950ZrO) this.LJII.f7899m.getValue();
        if (c916950ZrO.LIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showingDialog 在ViewHolder被复用的时候不为空  正在展示的为");
            Object obj = c916950ZrO.LIZIZ;
            if ((obj instanceof VHWidget) && (absMergeWidget = (AbsMergeWidget) obj) != null) {
                mergeTag = absMergeWidget.getMergeTag();
            } else {
                mergeTag = null;
            }
            sb2.append(mergeTag);
            C916970ZrQ.LIZ(StringBuilderCache.release(sb2));
            try {
                InterfaceC916960ZrP interfaceC916960ZrP = c916950ZrO.LIZIZ;
                if (interfaceC916960ZrP != null) {
                    interfaceC916960ZrP.c0();
                }
                c916950ZrO.LIZIZ = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.li.pre2.ba.pre151", "obi", "java/lang/Exception", ProfileManager.VERSION);
                C916970ZrQ.LIZ("showingDialog?.hideDialogAction() 兜底调用失败");
            }
        }
        this.LJII.uV(room);
        VHWidgetManager vHWidgetManager = this.LJII;
        C922050Zzc c922050Zzc2 = this.LJIJI;
        Iterator<AbsMergeWidget> it = vHWidgetManager.c.LIZ.iterator();
        while (it.hasNext()) {
            it.next().setUnRecyclableData(c922050Zzc2);
        }
        LJIIIZ(new C924740a3x(room), new ALambdaS547S0200000_22(this, room, 112));
    }

    /* renamed from: com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder$4, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass4 extends FunctionReferenceImpl implements Function2<String, HashMap<String, String>, Unit> {
        public AnonymousClass4(Object obj) {
            super(2, obj, AbsPreviewDelegateViewHolder.class, "mobFunction", "mobFunction(Ljava/lang/String;Ljava/util/HashMap;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(String str, HashMap<String, String> map) {
            invoke2(str, map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p0, HashMap<String, String> p1) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) this.receiver;
            absPreviewDelegateViewHolder.getClass();
            ((InterfaceC916120Zq3) ServiceManager.LJIIJ(InterfaceC916120Zq3.class)).LJJJJLL(p0, p1, absPreviewDelegateViewHolder.LJIIZILJ.j, absPreviewDelegateViewHolder.LJIIJJI);
        }
    }

    public final void LJJIII(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(" nickname:");
        sb.append(this.LJIIZILJ.H);
        sb.append(" roomId:");
        sb.append(this.LJIIZILJ.b);
        sb.append(' ');
        sb.append(hashCode());
        ALogger.i(str, StringBuilderCache.release(sb));
    }

    public final LivePreviewMessageManagerWrapper LIZ(Context context, Room room) {
        Long l;
        Long l2;
        if (this.LIZJ || room == null || context == null) {
            return null;
        }
        HashMap<String, String> map = new HashMap<>();
        EpisodeExtraInfo episodeExtraInfo = room.episodeExtra;
        if (episodeExtraInfo != null && (l = episodeExtraInfo.groupId) != null && l.longValue() > 0) {
            EpisodeExtraInfo episodeExtraInfo2 = room.episodeExtra;
            if (episodeExtraInfo2 != null) {
                l2 = episodeExtraInfo2.groupId;
            } else {
                l2 = null;
            }
            map.put("group_id", String.valueOf(l2));
        }
        Lazy lazy = ServiceCache.LIZ;
        ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).pakeageMessageCreate(map, this.LJIIZILJ);
        LivePreviewMessageManagerWrapper livePreviewMessageManagerWrapper = new LivePreviewMessageManagerWrapper(room, new ALambdaS853S0100000_22(this, 462));
        long roomId = room.getRoomId();
        if (!livePreviewMessageManagerWrapper.a.invoke().booleanValue()) {
            return null;
        }
        livePreviewMessageManagerWrapper.d = ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).createPreviewMessageManager(context, roomId, map);
        return livePreviewMessageManagerWrapper;
    }

    public final void LJIIIZ(VHEvent vHEvent, Function0<Unit> function0) {
        boolean z = vHEvent instanceof C924740a3x;
        if (z) {
            this.LJIIZILJ.getVhEvent().LIZ(new C924860a49(vHEvent));
        }
        this.LJIIZILJ.getVhEvent().LIZ(vHEvent);
        if (z) {
            this.LJIIZILJ.getVhEvent().LIZ(new C924840a47(vHEvent));
        }
        if (this.LJIIJ) {
            LJIIIIZZ(vHEvent);
        }
        function0.invoke();
        ((VHDispatcher) this.LJIIZILJ.g.getValue()).onEvent(vHEvent);
    }

    public final void LJJIJIIJI(String fieldName, Room roomA, Room roomB) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        String name;
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(roomA, "roomA");
        Intrinsics.checkNotNullParameter(roomB, "roomB");
        Iterator it = ArrayIteratorKt.iterator(roomA.getClass().getDeclaredFields());
        while (true) {
            if (it.hasNext()) {
                Field field = (Field) it.next();
                field.setAccessible(true);
                SerializedName serializedName = (SerializedName) field.getAnnotation(SerializedName.class);
                if (serializedName != null && Intrinsics.areEqual(serializedName.value(), fieldName)) {
                    name = field.getName();
                    break;
                }
            } else {
                name = null;
                break;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRoomData 开始重新赋值: ");
        sb.append(fieldName);
        LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb));
        if (name != null) {
            Field declaredField = roomA.getClass().getDeclaredField(name);
            declaredField.setAccessible(true);
            declaredField.set(roomB, declaredField.get(roomA));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateRoomData 未识别的字段: ");
            sb2.append(fieldName);
            LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb2));
        }
    }

    public AbsPreviewDelegateViewHolder(View rootView, Fragment hostFragment, boolean z) {
        AsyncLayoutInflater asyncLayoutInflater;
        LayoutInflater layoutInflaterFrom;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtNl1;
        Observable<Boolean> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(hostFragment, "hostFragment");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = hostFragment;
        this.LIZIZ = rootView;
        this.LIZJ = z;
        this.LIZLLL = "AbsPreviewDelegate";
        Fragment fragment = new Fragment();
        this.LJ = fragment;
        FragmentManager childFragmentManager = hostFragment.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        this.LJFF = childFragmentManager;
        C925750a5a c925750a5a = new C925750a5a(fragment);
        this.LJI = c925750a5a;
        this.LJIIIIZZ = LJIIJ();
        ArrayList arrayList = new ArrayList();
        this.LJIILL = arrayList;
        Lazy lazy = ServiceCache.LIZ;
        AnonymousClass0699 viewHolderHostAb = ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).getViewHolderHostAb();
        this.LJIILLIIL = viewHolderHostAb;
        this.LJIJ = (C925790a5e) ViewModelProviders.of(hostFragment).get(C925790a5e.class);
        if (viewHolderHostAb.LIZIZ) {
            final IComponentsAlign componentsAlign = ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).getComponentsAlign(new AnonymousClass0690(viewHolderHostAb.LIZIZ, viewHolderHostAb.LIZ));
            this.LJJII = componentsAlign;
            final AnonymousClass0690 anonymousClass0690 = new AnonymousClass0690(viewHolderHostAb.LIZIZ, viewHolderHostAb.LIZ);
            arrayList.add(new InterfaceC925690a5U(componentsAlign, anonymousClass0690) { // from class: X.0696
                public final AnonymousClass0690 LIZ;
                public final IComponentsAlign LIZIZ;
                public InterfaceC2344361Gj1 LIZJ;
                public AnonymousClass0697 LIZLLL;

                @Override // X.InterfaceC925690a5U
                public final void LIZIZ(Fragment fragment2) {
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                }

                @Override // X.InterfaceC925690a5U
                public final void LJIIIIZZ() {
                }

                @Override // X.InterfaceC925690a5U
                public final void unBind() {
                }

                {
                    Intrinsics.checkNotNullParameter(anonymousClass0690, "config");
                    this.LIZ = anonymousClass0690;
                    this.LIZIZ = componentsAlign;
                }

                @Override // X.InterfaceC925690a5U
                public final void LIZ(Room room, Integer num) {
                    if (room != null) {
                        long roomId = room.getRoomId();
                        if (this.LIZLLL != null) {
                            IComponentsAlign iComponentsAlign = this.LIZIZ;
                            if (AnonymousClass0697.LIZ() && iComponentsAlign != null) {
                                iComponentsAlign.callController(PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_SELECT, null, roomId, num);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC925690a5U
                public final void LIZJ(Room room, Integer num) {
                    if (room != null) {
                        long roomId = room.getRoomId();
                        if (this.LIZLLL != null) {
                            IComponentsAlign iComponentsAlign = this.LIZIZ;
                            if (AnonymousClass0697.LIZ() && iComponentsAlign != null) {
                                iComponentsAlign.callController(PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_UN_SELECT, null, roomId, num);
                            }
                        }
                    }
                }

                @Override // X.InterfaceC925690a5U
                public final void LJ(Long l, Integer num) {
                    IComponentsAlign iComponentsAlign;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (this.LIZLLL != null && (iComponentsAlign = this.LIZIZ) != null) {
                            iComponentsAlign.callController(PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_START_VIEW, null, jLongValue, num);
                        }
                    }
                }

                @Override // X.InterfaceC925690a5U
                public final void LJI(Long l, Integer num) {
                    IComponentsAlign iComponentsAlign;
                    if (l != null) {
                        long jLongValue = l.longValue();
                        if (this.LIZLLL != null && (iComponentsAlign = this.LIZIZ) != null) {
                            iComponentsAlign.callController(PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_ON_PAUSE, null, jLongValue, num);
                        }
                    }
                }

                public final void LJIIJ(C1627510sLS c1627510sLS, Fragment fragment2, DataCenter dataCenter) {
                    IComponentsAlign iComponentsAlign;
                    InterfaceC2344361Gj1 interfaceC2344361Gj1CreateRoomViewHandler;
                    if (!this.LIZ.LIZIZ) {
                        return;
                    }
                    if (this.LIZJ == null) {
                        IComponentsAlign iComponentsAlign2 = this.LIZIZ;
                        if (iComponentsAlign2 != null) {
                            interfaceC2344361Gj1CreateRoomViewHandler = iComponentsAlign2.createRoomViewHandler(c1627510sLS, fragment2, dataCenter);
                        } else {
                            interfaceC2344361Gj1CreateRoomViewHandler = null;
                        }
                        this.LIZJ = interfaceC2344361Gj1CreateRoomViewHandler;
                    }
                    InterfaceC2344361Gj1 interfaceC2344361Gj1 = this.LIZJ;
                    if (interfaceC2344361Gj1 != null && dataCenter != null && (iComponentsAlign = this.LIZIZ) != null) {
                        iComponentsAlign.updateRoomControllerHandler(c1627510sLS, dataCenter, fragment2, interfaceC2344361Gj1);
                    }
                }

                @Override // X.InterfaceC925690a5U
                public final void LIZLLL(Long l, Integer num, DataCenter dataCenter) {
                    if (l != null) {
                        long jLongValue = l.longValue();
                        AnonymousClass0697 anonymousClass0697 = this.LIZLLL;
                        if (anonymousClass0697 != null) {
                            IComponentsAlign iComponentsAlign = this.LIZIZ;
                            if (AnonymousClass0697.LIZ()) {
                                if (dataCenter != null) {
                                    dataCenter.removeObserver(anonymousClass0697.LIZ);
                                }
                                if (iComponentsAlign != null) {
                                    iComponentsAlign.callController(PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_UN_BIND, null, jLongValue, num);
                                    iComponentsAlign.callController(PreViewRoomControllerLifeCycle.CLEAR_ROOM_CONTROLLER, null, jLongValue, num);
                                }
                            }
                        }
                    }
                    if (this.LIZLLL != null) {
                        IComponentsAlign iComponentsAlign2 = this.LIZIZ;
                        if (AnonymousClass0697.LIZ()) {
                            if (iComponentsAlign2 != null) {
                                iComponentsAlign2.disRoomContext();
                            }
                            C1EWF.LIZIZ(4, "VHWidgetLoadHelper", "======disRoomContext=====");
                        }
                    }
                    this.LIZJ = null;
                    this.LIZLLL = null;
                }

                @Override // X.InterfaceC925690a5U
                public final void LJIIIZ(Fragment fragment2, Room room, Integer num, DataCenter dataCenter, C1627510sLS c1627510sLS) {
                    if (room != null) {
                        long roomId = room.getRoomId();
                        if (this.LIZLLL != null) {
                            IComponentsAlign iComponentsAlign = this.LIZIZ;
                            InterfaceC2344361Gj1 interfaceC2344361Gj1 = this.LIZJ;
                            if (AnonymousClass0697.LIZ() && iComponentsAlign != null) {
                                iComponentsAlign.callController(PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_ON_BIND_END, interfaceC2344361Gj1, roomId, num);
                            }
                        }
                        LJIIJ(c1627510sLS, fragment2, dataCenter);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r9v1, types: [X.0694, androidx.lifecycle.Observer] */
                @Override // X.InterfaceC925690a5U
                public final void LJII(Context context, final DataCenter dataCenter, VHPreviewContext previewContext, final Room room, VHWidgetManager vHWidgetManager, int i) {
                    int iHashCode;
                    Long lValueOf;
                    Boolean boolValueOf;
                    Long lValueOf2;
                    IMessageManager iMessageManagerLJIIL;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(previewContext, "previewContext");
                    if (this.LIZLLL == null) {
                        this.LIZLLL = new AnonymousClass0697();
                    }
                    final AnonymousClass0697 anonymousClass0697 = this.LIZLLL;
                    IMessageManager iMessageManagerLJIIL2 = null;
                    if (anonymousClass0697 != null) {
                        final IComponentsAlign iComponentsAlign = this.LIZIZ;
                        final Integer numValueOf = Integer.valueOf(i);
                        if (AnonymousClass0697.LIZ() && dataCenter != 0) {
                            dataCenter.lambda$put$1("data_room", room);
                            if (room != null) {
                                lValueOf = Long.valueOf(room.getId());
                            } else {
                                lValueOf = null;
                            }
                            dataCenter.lambda$put$1("data_room_id", lValueOf);
                            Boolean bool = Boolean.TRUE;
                            dataCenter.lambda$put$1("data_is_portrait", bool);
                            dataCenter.lambda$put$1("data_is_anchor", Boolean.FALSE);
                            dataCenter.lambda$put$1("data_current_is_preview", bool);
                            if (room != null) {
                                boolValueOf = Boolean.valueOf(room.isGameCPRoom());
                            } else {
                                boolValueOf = null;
                            }
                            dataCenter.lambda$put$1("data_current_is_game", boolValueOf);
                            dataCenter.lambda$put$1("data_current_unique_id_preview", numValueOf);
                            Bundle bundle = new Bundle();
                            C1290530jZw.LIZ(bundle, "enter_method", "live_cell");
                            C1290530jZw.LIZ(bundle, "action_type", "click");
                            if (room != null) {
                                lValueOf2 = Long.valueOf(room.getId());
                            } else {
                                lValueOf2 = null;
                            }
                            C1290530jZw.LIZ(bundle, "video_id", lValueOf2);
                            Lazy lazy2 = ServiceCache.LIZ;
                            ((InterfaceC925580a5J) ServiceCache.LIZIZ(InterfaceC925580a5J.class)).addAdParamsInBundle(bundle, previewContext);
                            C1290530jZw.LIZ(bundle, "request_id", previewContext.o);
                            C1290530jZw.LIZ(bundle, "enter_from_merge", previewContext.j);
                            dataCenter.lambda$put$1("data_preview_outer_merge_data", bundle);
                            InterfaceC920150ZwY interfaceC920150ZwY = previewContext.Z;
                            if (interfaceC920150ZwY != null) {
                                iMessageManagerLJIIL = interfaceC920150ZwY.LJIIL();
                            } else {
                                iMessageManagerLJIIL = null;
                            }
                            dataCenter.lambda$put$1("data_message_manager", iMessageManagerLJIIL);
                            if (iComponentsAlign != null) {
                                iComponentsAlign.injectPreviewBusinessDataCenter(dataCenter, room);
                            }
                            if (vHWidgetManager != null) {
                                vHWidgetManager.setDataCenter(dataCenter);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("widget manger set all-DataCenter, hashcode = ");
                                sb.append(dataCenter.hashCode());
                                sb.append(", roomId= ");
                                sb.append(dataCenter.get("data_room_id", (String) 0L));
                                sb.append(" isGameRoom== ");
                                sb.append(dataCenter.get("data_current_is_game", (String) Boolean.FALSE));
                                C1EWF.LIZIZ(4, "VHWidgetLoadHelper", StringBuilderCache.release(sb));
                                ?? r9 = new com.ss.android.ugc.aweme.compat.nullable.Observer() { // from class: X.0694
                                    /* JADX WARN: Multi-variable type inference failed */
                                    @Override // androidx.lifecycle.Observer
                                    public final void onChanged(Object obj) {
                                        String key;
                                        Room room2;
                                        Room room3;
                                        Room room4;
                                        KVData kVData = (KVData) obj;
                                        if (kVData != null && (key = kVData.getKey()) != null) {
                                            int iHashCode2 = key.hashCode();
                                            if (iHashCode2 != -435307162) {
                                                if (iHashCode2 != 428857016) {
                                                    if (iHashCode2 == 1995521258 && key.equals("cmd_specific_behavior_loaded") && (room4 = room) != null) {
                                                        long roomId = room4.getRoomId();
                                                        DataCenter dataCenter2 = dataCenter;
                                                        AnonymousClass0697 anonymousClass06972 = anonymousClass0697;
                                                        IComponentsAlign iComponentsAlign2 = iComponentsAlign;
                                                        Integer num = numValueOf;
                                                        Object obj2 = dataCenter2.get("cmd_specific_behavior_loaded", (String) null);
                                                        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                                                        ToolbarBehaviorData toolbarBehaviorData = (ToolbarBehaviorData) obj2;
                                                        IComponentsAlign.ToolbarBehavior toolbarBehavior = new IComponentsAlign.ToolbarBehavior(toolbarBehaviorData.LIZ, toolbarBehaviorData.LIZIZ, toolbarBehaviorData.LIZJ);
                                                        anonymousClass06972.getClass();
                                                        if (AnonymousClass0697.LIZ() && iComponentsAlign2 != null) {
                                                            iComponentsAlign2.callController(PreViewRoomControllerLifeCycle.PREVIEW_SPECIFIC_BEHAVIOR_LOAD, toolbarBehavior, roomId, num);
                                                            return;
                                                        }
                                                        return;
                                                    }
                                                    return;
                                                }
                                                if (!key.equals("cmd_specific_widget_loaded") || (room3 = room) == null) {
                                                    return;
                                                }
                                                long roomId2 = room3.getRoomId();
                                                DataCenter dataCenter3 = dataCenter;
                                                AnonymousClass0697 anonymousClass06973 = anonymousClass0697;
                                                IComponentsAlign iComponentsAlign3 = iComponentsAlign;
                                                Integer num2 = numValueOf;
                                                Object widgetName = dataCenter3.get("cmd_specific_widget_loaded", "");
                                                Intrinsics.checkNotNull(widgetName);
                                                anonymousClass06973.getClass();
                                                Intrinsics.checkNotNullParameter(widgetName, "widgetName");
                                                if (!AnonymousClass0697.LIZ() || iComponentsAlign3 == 0) {
                                                    return;
                                                }
                                                iComponentsAlign3.callController(PreViewRoomControllerLifeCycle.PREVIEW_SPECIFIC_WIDGET_LOADED, widgetName, roomId2, num2);
                                                return;
                                            }
                                            if (!key.equals("cmd_specific_behavior_un_loaded") || (room2 = room) == null) {
                                                return;
                                            }
                                            long roomId3 = room2.getRoomId();
                                            DataCenter dataCenter4 = dataCenter;
                                            AnonymousClass0697 anonymousClass06974 = anonymousClass0697;
                                            IComponentsAlign iComponentsAlign4 = iComponentsAlign;
                                            Integer num3 = numValueOf;
                                            Object obj3 = dataCenter4.get("cmd_specific_behavior_un_loaded", (String) null);
                                            Intrinsics.checkNotNullExpressionValue(obj3, "get(...)");
                                            ToolbarBehaviorData toolbarBehaviorData2 = (ToolbarBehaviorData) obj3;
                                            IComponentsAlign.ToolbarBehavior toolbarBehavior2 = new IComponentsAlign.ToolbarBehavior(toolbarBehaviorData2.LIZ, toolbarBehaviorData2.LIZIZ, toolbarBehaviorData2.LIZJ);
                                            anonymousClass06974.getClass();
                                            if (!AnonymousClass0697.LIZ() || iComponentsAlign4 == null) {
                                                return;
                                            }
                                            iComponentsAlign4.callController(PreViewRoomControllerLifeCycle.PREVIEW_SPECIFIC_BEHAVIOR_UN_LOAD, toolbarBehavior2, roomId3, num3);
                                        }
                                    }
                                };
                                anonymousClass0697.LIZ = r9;
                                dataCenter.observeForever("cmd_specific_widget_loaded", r9);
                                dataCenter.observeForever("cmd_specific_behavior_un_loaded", anonymousClass0697.LIZ);
                                dataCenter.observeForever("cmd_specific_behavior_loaded", anonymousClass0697.LIZ);
                            }
                        }
                    }
                    if (this.LIZLLL != null) {
                        Integer numValueOf2 = Integer.valueOf(i);
                        IComponentsAlign iComponentsAlign2 = this.LIZIZ;
                        if (AnonymousClass0697.LIZ() && room != null) {
                            long roomId = room.getRoomId();
                            if (iComponentsAlign2 != null) {
                                InterfaceC920150ZwY interfaceC920150ZwY2 = previewContext.Z;
                                if (interfaceC920150ZwY2 != null) {
                                    iMessageManagerLJIIL2 = interfaceC920150ZwY2.LJIIL();
                                }
                                iComponentsAlign2.createRoomContext(dataCenter, roomId, numValueOf2, iMessageManagerLJIIL2);
                            }
                            CommonRoomContext commonRoomContext = new CommonRoomContext();
                            commonRoomContext.getRoom().setValue(room);
                            commonRoomContext.isBackendToInterface().setValue(Boolean.TRUE);
                            commonRoomContext.getInteractionDataPrepared().setValue(room);
                            if (iComponentsAlign2 != null) {
                                iComponentsAlign2.initCommonRoomContext(dataCenter, commonRoomContext);
                                iComponentsAlign2.injectPreviewBusinessContext(context, dataCenter, roomId, room);
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("======bindRoomContext, roomId: ");
                            sb2.append(roomId);
                            sb2.append(", dataCenter=");
                            if (dataCenter != 0) {
                                iHashCode = dataCenter.hashCode();
                            } else {
                                iHashCode = 0;
                            }
                            sb2.append(iHashCode);
                            sb2.append(" isGameRoom=");
                            sb2.append(room.isGameCPRoom());
                            sb2.append("=====");
                            C1EWF.LIZIZ(4, "VHWidgetLoadHelper", StringBuilderCache.release(sb2));
                        }
                    }
                }

                @Override // X.InterfaceC925690a5U
                public final void LJFF(VHPreviewContext previewContext, Fragment fragment2, C1627510sLS c1627510sLS, DataCenter dataCenter, Room room, Integer num, Context context, IRoomEventHub iRoomEventHub, IMessageManager iMessageManager) {
                    IRoomState iRoomStateCreateRoomStats;
                    C1617280s4x c1617280s4xLIZ;
                    Intrinsics.checkNotNullParameter(previewContext, "previewContext");
                    Intrinsics.checkNotNullParameter(fragment2, "fragment");
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (room != null) {
                        long roomId = room.getRoomId();
                        if (this.LIZLLL != null) {
                            IComponentsAlign iComponentsAlign = this.LIZIZ;
                            if (AnonymousClass0697.LIZ() && iComponentsAlign != null) {
                                iComponentsAlign.injectPreviewRoomControllerProvider(dataCenter, room);
                            }
                        }
                        InterfaceC19703311wC interfaceC19703311wCCreateLiveRoomMessageHandler = null;
                        if (this.LIZLLL != null) {
                            IComponentsAlign iComponentsAlign2 = this.LIZIZ;
                            if (iComponentsAlign2 != null) {
                                c1617280s4xLIZ = iComponentsAlign2.LIZ(dataCenter, previewContext);
                            } else {
                                c1617280s4xLIZ = null;
                            }
                            if (AnonymousClass0697.LIZ() && iComponentsAlign2 != null) {
                                iComponentsAlign2.callController(PreViewRoomControllerLifeCycle.PREVIEW_INJECT_HANDLE_FUN, c1617280s4xLIZ, roomId, num);
                            }
                        }
                        LJIIJ(c1627510sLS, fragment2, dataCenter);
                        InterfaceC2344361Gj1 interfaceC2344361Gj1 = this.LIZJ;
                        IComponentsAlign iComponentsAlign3 = this.LIZIZ;
                        if (iComponentsAlign3 != null) {
                            iRoomStateCreateRoomStats = iComponentsAlign3.createRoomStats(room, dataCenter);
                        } else {
                            iRoomStateCreateRoomStats = null;
                        }
                        IComponentsAlign iComponentsAlign4 = this.LIZIZ;
                        if (iComponentsAlign4 != null) {
                            interfaceC19703311wCCreateLiveRoomMessageHandler = iComponentsAlign4.createLiveRoomMessageHandler(iMessageManager);
                        }
                        IComponentsAlign.BindStartExtra bindStartExtra = new IComponentsAlign.BindStartExtra(context, iRoomEventHub, interfaceC2344361Gj1, iRoomStateCreateRoomStats, interfaceC19703311wCCreateLiveRoomMessageHandler);
                        if (this.LIZLLL != null) {
                            IComponentsAlign iComponentsAlign5 = this.LIZIZ;
                            if (AnonymousClass0697.LIZ() && iComponentsAlign5 != null) {
                                iComponentsAlign5.callController(PreViewRoomControllerLifeCycle.PREVIEW_VIEW_HOLDER_ON_BIND_START, bindStartExtra, roomId, num);
                            }
                        }
                    }
                }
            });
        }
        FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
        LJI();
        fragmentTransactionBeginTransaction.add(fragment, "RecommendDelegate");
        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
        Disposable disposableSubscribe = null;
        this.LJIIZILJ = (VHPreviewContext) c925750a5a.LIZIZ(LJ(), null);
        if (viewHolderHostAb.LIZIZ) {
            DataCenter dataCenterCreate = DataCenter.create(ViewModelProviders.of(fragment), fragment);
            if (dataCenterCreate != null) {
                dataCenterCreate.lambda$put$1("data_current_unique_id_preview", Integer.valueOf(LJJIJ()));
            } else {
                dataCenterCreate = null;
            }
            this.LJIJJLI = dataCenterCreate;
        }
        VHWidgetManager vHWidgetManager = new VHWidgetManager(0);
        vHWidgetManager.g = rootView;
        Context context = fragment.getContext();
        vHWidgetManager.h = context;
        if (context != null) {
            asyncLayoutInflater = new AsyncLayoutInflater(context);
        } else {
            asyncLayoutInflater = null;
        }
        vHWidgetManager.j = asyncLayoutInflater;
        Context context2 = vHWidgetManager.h;
        if (context2 != null) {
            layoutInflaterFrom = LayoutInflater.from(context2);
        } else {
            layoutInflaterFrom = null;
        }
        vHWidgetManager.k = layoutInflaterFrom;
        FragmentTransaction fragmentTransactionBeginTransaction2 = fragment.getChildFragmentManager().beginTransaction();
        fragmentTransactionBeginTransaction2.add(vHWidgetManager, (String) vHWidgetManager.d.getValue());
        fragmentTransactionBeginTransaction2.commitNowAllowingStateLoss();
        vHWidgetManager.n = c925750a5a;
        Iterator<AbsMergeWidget> it = vHWidgetManager.c.LIZ.iterator();
        while (it.hasNext()) {
            AbsMergeWidget next = it.next();
            if (next instanceof VHWidget) {
                VHWidget vHWidget = (VHWidget) next;
                vHWidget.getClass();
                vHWidget.c = c925750a5a;
            }
        }
        if (this.LJIILLIIL.LIZIZ) {
            vHWidgetManager.setDataCenter(this.LJIJJLI);
        }
        VHPreviewContext vhPreviewContext = this.LJIIZILJ;
        Intrinsics.checkNotNullParameter(vhPreviewContext, "vhPreviewContext");
        vHWidgetManager.p = vhPreviewContext;
        Iterator<AbsMergeWidget> it2 = vHWidgetManager.c.LIZ.iterator();
        while (it2.hasNext()) {
            AbsMergeWidget next2 = it2.next();
            next2.setMergeContext(vhPreviewContext);
            if (next2 instanceof VHWidget) {
                ((VHWidget) next2).d = vhPreviewContext;
            }
        }
        vHWidgetManager.r = new AbsPreviewDelegateViewHolder$2$1(this);
        this.LJII = vHWidgetManager;
        this.LJIIZILJ.s = new AnonymousClass3(this);
        this.LJIIZILJ.f7901t = new AnonymousClass4(this);
        VHPreviewContext vHPreviewContext = this.LJIIZILJ;
        if (vHPreviewContext != null && (interfaceC1162204ZtNl1 = vHPreviewContext.nl1()) != null && (observableOnValueChanged = interfaceC1162204ZtNl1.onValueChanged()) != null) {
            disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 262), 118));
        }
        this.LJJIII = disposableSubscribe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ViewHolder init， ViewHolder hashcode=");
        sb.append(hashCode());
        LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb));
    }

    /* renamed from: com.bytedance.livesdk.preview.AbsPreviewDelegateViewHolder$3, reason: invalid class name */
    public final /* synthetic */ class AnonymousClass3 extends FunctionReferenceImpl implements Function5<String, Bundle, String, Bundle, Map<String, ? extends String>, Unit> {
        public AnonymousClass3(Object obj) {
            super(5, obj, AbsPreviewDelegateViewHolder.class, "mergeEnterRoomWithAction", "mergeEnterRoomWithAction(Ljava/lang/String;Landroid/os/Bundle;Ljava/lang/String;Landroid/os/Bundle;Ljava/util/Map;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(String str, Bundle bundle, String str2, Bundle bundle2, Map<String, ? extends String> map) {
            invoke2(str, bundle, str2, bundle2, (Map<String, String>) map);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(final String p0, final Bundle p1, final String p2, final Bundle bundle, final Map<String, String> map) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            Intrinsics.checkNotNullParameter(p1, "p1");
            Intrinsics.checkNotNullParameter(p2, "p2");
            AbsPreviewDelegateViewHolder absPreviewDelegateViewHolder = (AbsPreviewDelegateViewHolder) this.receiver;
            absPreviewDelegateViewHolder.getClass();
            p0.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mergeEnterRoomWithAction mergeEener ");
            sb.append(p0);
            sb.append("  ");
            sb.append(p2);
            absPreviewDelegateViewHolder.LJJIII("PreviewMergeInteract", StringBuilderCache.release(sb));
            EnterRoomManager enterRoomManager = absPreviewDelegateViewHolder.LJIIZILJ.q;
            enterRoomManager.getClass();
            EnterRoomManager.ExecuteManager executeManager = new EnterRoomManager.ExecuteManager(enterRoomManager);
            executeManager.LIZIZ(new InterfaceC921980ZzV() { // from class: X.0Zq4
                @Override // X.InterfaceC921980ZzV
                public final String tag() {
                    return "merge_enter";
                }

                @Override // X.InterfaceC921980ZzV
                public final void LIZ(Bundle params) {
                    Intrinsics.checkNotNullParameter(params, "params");
                    ((InterfaceC916120Zq3) ServiceManager.LJIIJ(InterfaceC916120Zq3.class)).LLJJIJIIJIL(params, bundle);
                    InterfaceC916120Zq3 interfaceC916120Zq3 = (InterfaceC916120Zq3) ServiceManager.LJIIJ(InterfaceC916120Zq3.class);
                    Map<String, String> map2 = map;
                    if (map2 == null) {
                        map2 = new HashMap<>();
                    }
                    interfaceC916120Zq3.LLFFF(params, map2);
                    Bundle bundle2 = new Bundle();
                    String str = p0;
                    Bundle bundle3 = p1;
                    String str2 = p2;
                    bundle2.putBundle(str, bundle3);
                    bundle2.putString("click_method", str2);
                    if (bundle3.containsKey("MERGE_ENTER_DONT_HIDE_INTERACT")) {
                        bundle2.putBoolean("MERGE_ENTER_DONT_HIDE_INTERACT", bundle3.getBoolean("MERGE_ENTER_DONT_HIDE_INTERACT"));
                    }
                    params.putBundle("MERGE_WIDGET_ENTER_BUNDLE", bundle2);
                    params.putString("MERGE_WIDGET_ENTER_BUNDLE_BUSINESSKEY", p0);
                    InterfaceC916120Zq3 interfaceC916120Zq32 = (InterfaceC916120Zq3) ServiceManager.LJIIJ(InterfaceC916120Zq3.class);
                    Bundle bundle4 = new Bundle();
                    bundle4.putString("click_method", p2);
                    interfaceC916120Zq32.LLJJIJIIJIL(params, bundle4);
                }
            });
            executeManager.LIZ(null);
        }
    }
}
