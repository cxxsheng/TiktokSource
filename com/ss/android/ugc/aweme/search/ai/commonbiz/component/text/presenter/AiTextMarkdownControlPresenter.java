package com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter;

import X.C0LRQ;
import X.C0LUS;
import X.C1184790gpO;
import X.C1200500hEj;
import X.C1205890hNQ;
import X.C1208270hRG;
import X.C1208360hRP;
import X.C1208570hRk;
import X.C1209290hSu;
import X.C1209310hSw;
import X.C1209320hSx;
import X.C1209330hSy;
import X.C1209580hTN;
import X.C1209730hTc;
import X.C8398039t;
import X.InterfaceC1208540hRh;
import X.InterfaceC1208750hS2;
import X.InterfaceC1209350hT0;
import X.InterfaceC1209360hT1;
import X.InterfaceC1992507kW;
import Y.AObserverS256S0100000_26;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.larus.business.markdown.api.view.text.IMarkdownTextView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.ai.basecore.component.LoadingIndicatorSpan;
import com.ss.android.ugc.aweme.search.ai.card.text.model.CachedStreamContent;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextRenderState;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.viewmodel.AiTextTypeWriterState;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.stream.AiStreamTypingStateValue;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.TrendingWordsClick;
import com.ss.android.ugc.aweme.search.ai.specificbiz.mob.TrendingWordsShow;
import com.ss.android.ugc.aweme.search.ai.typewriter.ITypeWriterService;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS963S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import org.commonmark.node.Node;

/* loaded from: classes20.dex */
public final class AiTextMarkdownControlPresenter<S> extends BaseAiTextPresenter<S> implements C0LRQ {
    public final Lazy h;
    public AiTextTypingPresenter i;
    public final AObserverS256S0100000_26 j;
    public List<? extends Node> k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11998m;
    public String n;
    public String o;
    public final Lazy p;
    public final C1209320hSx q;
    public final AObserverS256S0100000_26 r;
    public final Function5<IMarkdownTextView, Float, Float, Float, Float, Unit> s;

    /* renamed from: t, reason: collision with root package name */
    public final Function2<IMarkdownTextView, Boolean, Unit> f11999t;
    public final Lazy u;
    public int v;

    @Override // X.C0LRQ
    public final void LLJJIJIIJIL() {
        C1184790gpO<AiTextTypeWriterState> c1184790gpO;
        C1208270hRG c1208270hRGW = W();
        if (c1208270hRGW != null && (c1184790gpO = c1208270hRGW.d) != null) {
            c1184790gpO.setValue(AiTextTypeWriterState.START);
        }
    }

    public final ViewGroup c0() {
        Object value = this.h.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ViewGroup) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CachedStreamContent a0() {
        InterfaceC1209350hT0 interfaceC1209350hT0;
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        if (c1209290hSu != null && (interfaceC1209350hT0 = c1209290hSu.i) != null) {
            return interfaceC1209350hT0.LIZJ();
        }
        return null;
    }

    public final String b0() {
        try {
            return SequencesKt___SequencesKt.joinToString$default(ViewGroupKt.getChildren(c0()), "\n\n", null, null, 0, null, new ALambdaS910S0100000_26((AiTextMarkdownControlPresenter) this, 263), 30, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.com3.tex.pre.AiTextMarkdownControlPresenter", "getCopyContent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void d0() {
        String strLJIIIIZZ;
        CachedStreamContent cachedStreamContentA0 = a0();
        if (cachedStreamContentA0 == null) {
            return;
        }
        if (cachedStreamContentA0.LJII == 0 || CachedStreamContent.LJFF(cachedStreamContentA0).length() == 0 ? (strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1177e9)) == null : (strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1177ea)) == null) {
            strLJIIIIZZ = "";
        }
        cachedStreamContentA0.LJIIIIZZ(strLJIIIIZZ);
        String strLJ = cachedStreamContentA0.LJ();
        String str = null;
        k0(null, strLJ, null, true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkdownControlP handleInterruptedContent ");
        sb.append((Object) strLJ.subSequence(0, Math.min(strLJ.length(), 10)));
        sb.append("...");
        sb.append(cachedStreamContentA0.LJII);
        sb.append(' ');
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        if (c1209290hSu != null) {
            str = c1209290hSu.a;
        }
        sb.append(str);
        C1200500hEj.LJII("AiTextComponent", StringBuilderCache.release(sb));
    }

    public final void f0() {
        boolean z;
        String strLJIIIIZZ;
        CachedStreamContent cachedStreamContentA0 = a0();
        if (cachedStreamContentA0 != null) {
            if (CachedStreamContent.LJFF(cachedStreamContentA0).length() == 0) {
                z = true;
            } else {
                z = false;
            }
            String strRelease = "";
            if (z) {
                String strLJIIIIZZ2 = SearchTool.LJIIIIZZ(R.string.__res_0x7f1177e9);
                if (strLJIIIIZZ2 != null) {
                    strRelease = strLJIIIIZZ2;
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("\n\n");
                if (!NetworkUtils.isNetworkAvailable(getQContext().context()) ? (strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f1177fc)) != null : (strLJIIIIZZ = SearchTool.LJIIIIZZ(R.string.__res_0x7f11780b)) != null) {
                    strRelease = strLJIIIIZZ;
                }
                sb.append(strRelease);
                strRelease = StringBuilderCache.release(sb);
            }
            cachedStreamContentA0.LJIIIIZZ(strRelease);
            k0(null, cachedStreamContentA0.LJ(), null, true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0LRQ
    public final void LJZI() {
        InterfaceC1209350hT0 interfaceC1209350hT0;
        C1184790gpO<AiTextTypeWriterState> c1184790gpO;
        InterfaceC1209350hT0 interfaceC1209350hT02;
        InterfaceC1209350hT0 interfaceC1209350hT03;
        InterfaceC1208540hRh interfaceC1208540hRhLJ;
        AiStatusRecordInfo aiStatusRecordInfoLIZ;
        InterfaceC1209350hT0 interfaceC1209350hT04;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkdownControlP: onWriteEnd ");
        sb.append(V());
        C1200500hEj.LJII("AiTextComponent", StringBuilderCache.release(sb));
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        if (c1209290hSu != null && (interfaceC1209350hT03 = c1209290hSu.i) != null && (interfaceC1208540hRhLJ = interfaceC1209350hT03.LJ()) != null) {
            C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
            AiCardRenderInfo aiCardRenderInfo = null;
            if (c1209290hSu2 != null && (interfaceC1209350hT04 = c1209290hSu2.i) != null) {
                aiStatusRecordInfoLIZ = interfaceC1209350hT04.LIZ();
            } else {
                aiStatusRecordInfoLIZ = null;
            }
            String strB0 = b0();
            int i = this.v;
            C1209290hSu c1209290hSu3 = (C1209290hSu) this.b;
            if (c1209290hSu3 != null) {
                aiCardRenderInfo = c1209290hSu3.n;
            }
            interfaceC1208540hRhLJ.LJI(aiStatusRecordInfoLIZ, strB0, i, aiCardRenderInfo);
        }
        C1209290hSu c1209290hSu4 = (C1209290hSu) this.b;
        if (c1209290hSu4 == null || (interfaceC1209350hT02 = c1209290hSu4.i) == null || !Intrinsics.areEqual(interfaceC1209350hT02.LJFF(), Boolean.TRUE)) {
            C1209290hSu c1209290hSu5 = (C1209290hSu) this.b;
            if (c1209290hSu5 != null && (interfaceC1209350hT0 = c1209290hSu5.i) != null) {
                interfaceC1209350hT0.LJI();
            }
            C1208270hRG c1208270hRGW = W();
            if (c1208270hRGW != null) {
                c1208270hRGW.b.setValue(AiTextRenderState.END);
            }
        }
        C1208270hRG c1208270hRGW2 = W();
        if (c1208270hRGW2 != null && (c1184790gpO = c1208270hRGW2.d) != null) {
            c1184790gpO.setValue(AiTextTypeWriterState.END);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter, com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Boolean boolLJFF;
        Integer numValueOf;
        AiTextRenderState value;
        String str;
        C1184790gpO<AiStreamTypingStateValue> c1184790gpO;
        C1184790gpO<C1209730hTc> c1184790gpO2;
        C1184790gpO<List<C1205890hNQ>> c1184790gpO3;
        C1184790gpO<AiTextRenderState> c1184790gpO4;
        InterfaceC1209350hT0 interfaceC1209350hT0;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkdownControlP onUnBind isEnd=");
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        if (c1209290hSu != null && (interfaceC1209350hT0 = c1209290hSu.i) != null) {
            boolLJFF = interfaceC1209350hT0.LJFF();
        } else {
            boolLJFF = null;
        }
        sb.append(boolLJFF);
        sb.append(", interrupt=");
        CachedStreamContent cachedStreamContentA0 = a0();
        if (cachedStreamContentA0 != null) {
            numValueOf = Integer.valueOf(cachedStreamContentA0.LJII);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", state=");
        C1208270hRG c1208270hRGW = W();
        if (c1208270hRGW != null && (c1184790gpO4 = c1208270hRGW.b) != null) {
            value = c1184790gpO4.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(' ');
        sb.append(V());
        C1200500hEj.LJII("AiTextComponent", StringBuilderCache.release(sb));
        C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
        if (c1209290hSu2 != null) {
            str = c1209290hSu2.a;
        } else {
            str = null;
        }
        this.n = str;
        AiTextTypingPresenter aiTextTypingPresenter = this.i;
        if (aiTextTypingPresenter != null) {
            aiTextTypingPresenter.LIZLLL = "";
            Job job = aiTextTypingPresenter.LJFF;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            aiTextTypingPresenter.LJFF = null;
        }
        C1208270hRG c1208270hRGW2 = W();
        if (c1208270hRGW2 != null && (c1184790gpO3 = c1208270hRGW2.a) != null) {
            c1184790gpO3.removeObserver(this.q);
        }
        C1208270hRG c1208270hRGW3 = W();
        if (c1208270hRGW3 != null && (c1184790gpO2 = c1208270hRGW3.e) != null) {
            c1184790gpO2.removeObserver(this.r);
        }
        C1208270hRG c1208270hRGW4 = W();
        if (c1208270hRGW4 != null && (c1184790gpO = c1208270hRGW4.c) != null) {
            c1184790gpO.removeObserver(this.j);
        }
        CachedStreamContent cachedStreamContentA02 = a0();
        if (cachedStreamContentA02 != null) {
            cachedStreamContentA02.LJIIJJI = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter, com.ss.android.ugc.aweme.search.component.framework.presenter.BaseAiComponentPresenter
    public final /* bridge */ /* synthetic */ void U(C1209290hSu c1209290hSu) {
        U(c1209290hSu);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static IMarkdownTextView Z(View view) {
        if (view instanceof IMarkdownTextView) {
            return (IMarkdownTextView) view;
        }
        if (view instanceof ViewGroup) {
            Iterator<View> it = ViewGroupKt.getChildren((ViewGroup) view).iterator();
            while (it.hasNext()) {
                IMarkdownTextView iMarkdownTextViewZ = Z(it.next());
                if (iMarkdownTextViewZ != null) {
                    return iMarkdownTextViewZ;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AiTextMarkdownControlPresenter(InterfaceC1208750hS2<S, C1209290hSu> modelProvider) {
        super(modelProvider);
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiTextMarkdownControlPresenter) this, 497));
        this.j = new AObserverS256S0100000_26(this, 39);
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiTextMarkdownControlPresenter) this, 498));
        this.q = new C1209320hSx(this);
        this.r = new AObserverS256S0100000_26(this, 38);
        this.s = new Function5<IMarkdownTextView, Float, Float, Float, Float, Unit>(this) { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter$longClickAction$1
            public final /* synthetic */ AiTextMarkdownControlPresenter<S> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(5);
                this.this$0 = this;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlin.jvm.functions.Function5
            public /* bridge */ /* synthetic */ Unit invoke(IMarkdownTextView iMarkdownTextView, Float f, Float f2, Float f3, Float f4) {
                InterfaceC1209360hT1 interfaceC1209360hT1;
                String str;
                Map<String, ? extends Object> map;
                C1184790gpO<C1208570hRk> c1184790gpO;
                IMarkdownTextView view = iMarkdownTextView;
                float fFloatValue = f.floatValue();
                float fFloatValue2 = f2.floatValue();
                float fFloatValue3 = f3.floatValue();
                float fFloatValue4 = f4.floatValue();
                Intrinsics.checkNotNullParameter(view, "view");
                C1208270hRG c1208270hRGW = this.this$0.W();
                if (c1208270hRGW != null && (c1184790gpO = c1208270hRGW.g) != null) {
                    c1184790gpO.setValue(new C1208570hRk(view, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4));
                }
                T t2 = this.this$0.b;
                C1209290hSu c1209290hSu = (C1209290hSu) t2;
                if (c1209290hSu != null && (interfaceC1209360hT1 = c1209290hSu.k) != null) {
                    C1209290hSu c1209290hSu2 = (C1209290hSu) t2;
                    String str2 = null;
                    if (c1209290hSu2 != null) {
                        str = c1209290hSu2.b;
                    } else {
                        str = null;
                    }
                    C1209290hSu c1209290hSu3 = (C1209290hSu) t2;
                    if (c1209290hSu3 != null) {
                        map = c1209290hSu3.e;
                    } else {
                        map = null;
                    }
                    C1209290hSu c1209290hSu4 = (C1209290hSu) t2;
                    if (c1209290hSu4 != null) {
                        str2 = c1209290hSu4.g;
                    }
                    interfaceC1209360hT1.LIZ(view, str, fFloatValue, fFloatValue2, fFloatValue3, fFloatValue4, map, str2);
                }
                return Unit.INSTANCE;
            }
        };
        this.f11999t = new ALambdaS963S0100000_26(this, 26);
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26((AiTextMarkdownControlPresenter) this, 499));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter
    public final void Y(AiTextRenderState state) {
        String str;
        InterfaceC1209350hT0 interfaceC1209350hT0;
        InterfaceC1208540hRh interfaceC1208540hRhLJ;
        AiStatusRecordInfo aiStatusRecordInfoLIZ;
        InterfaceC1209350hT0 interfaceC1209350hT02;
        InterfaceC1209350hT0 interfaceC1209350hT03;
        AiTextRenderState value;
        int iIntValue;
        int iIntValue2;
        Integer currentPosition;
        C1184790gpO<AiTextRenderState> c1184790gpO;
        C1208270hRG c1208270hRGW;
        C1184790gpO<C1209580hTN> c1184790gpO2;
        Intrinsics.checkNotNullParameter(state, "state");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiTextMarkdownControlPresenter: onRenderStateChanged ");
        sb.append(state);
        sb.append(", searchId=");
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        AiCardRenderInfo aiCardRenderInfo = null;
        Integer currentPosition2 = null;
        if (c1209290hSu != null) {
            str = c1209290hSu.b;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", cardId=");
        sb.append(V());
        C1200500hEj.LJII("AiTextCard", StringBuilderCache.release(sb));
        int i = C1208360hRP.LIZ[state.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (c1208270hRGW = W()) != null && (c1184790gpO2 = c1208270hRGW.f) != null) {
                    c1184790gpO2.setValue(new C1209580hTN(b0()));
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MarkdownControlP handleInterrupt state=");
            C1208270hRG c1208270hRGW2 = W();
            if (c1208270hRGW2 != null && (c1184790gpO = c1208270hRGW2.b) != null) {
                value = c1184790gpO.getValue();
            } else {
                value = null;
            }
            sb2.append(value);
            sb2.append(' ');
            sb2.append(V());
            C1200500hEj.LJII("AiTextComponent", StringBuilderCache.release(sb2));
            C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
            if (c1209290hSu2 == null) {
                return;
            }
            c1209290hSu2.i.LJI();
            CachedStreamContent cachedStreamContentA0 = a0();
            if (cachedStreamContentA0 != null) {
                AiTextTypingPresenter aiTextTypingPresenter = this.i;
                if (aiTextTypingPresenter != null && (currentPosition = C1209330hSy.LIZIZ().getCurrentPosition(aiTextTypingPresenter.LIZ())) != null) {
                    iIntValue = currentPosition.intValue();
                } else {
                    iIntValue = -1;
                }
                Integer numValueOf = Integer.valueOf(iIntValue);
                if (numValueOf != null) {
                    iIntValue2 = numValueOf.intValue();
                } else {
                    iIntValue2 = cachedStreamContentA0.LJI;
                }
                int i2 = cachedStreamContentA0.LJII;
                if (i2 < 0 ? iIntValue2 != cachedStreamContentA0.LJI : iIntValue2 != i2) {
                    cachedStreamContentA0.LJIIJ = true;
                }
                cachedStreamContentA0.LJII = iIntValue2;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("MarkdownControlP handleInterrupt index=");
            AiTextTypingPresenter aiTextTypingPresenter2 = this.i;
            if (aiTextTypingPresenter2 != null) {
                currentPosition2 = C1209330hSy.LIZIZ().getCurrentPosition(aiTextTypingPresenter2.LIZ());
            }
            sb3.append(currentPosition2);
            sb3.append(' ');
            sb3.append(V());
            C1200500hEj.LJII("AiTextComponent", StringBuilderCache.release(sb3));
            AiTextTypingPresenter aiTextTypingPresenter3 = this.i;
            if (aiTextTypingPresenter3 != null) {
                Lazy<ITypeWriterService> lazy = AiTextTypingPresenter.LJII;
                C1209330hSy.LIZIZ().stop(aiTextTypingPresenter3.LIZ());
            }
            d0();
            AiTextTypingPresenter aiTextTypingPresenter4 = this.i;
            if (aiTextTypingPresenter4 == null) {
                return;
            }
            C1209330hSy.LIZIZ().LLL(aiTextTypingPresenter4.LIZ());
            return;
        }
        f0();
        C1209290hSu c1209290hSu3 = (C1209290hSu) this.b;
        if (c1209290hSu3 != null && (interfaceC1209350hT03 = c1209290hSu3.i) != null) {
            interfaceC1209350hT03.LJI();
        }
        AiTextTypingPresenter aiTextTypingPresenter5 = this.i;
        if (aiTextTypingPresenter5 != null) {
            C1209330hSy.LIZIZ().LLL(aiTextTypingPresenter5.LIZ());
        }
        C1209290hSu c1209290hSu4 = (C1209290hSu) this.b;
        if (c1209290hSu4 == null || (interfaceC1209350hT0 = c1209290hSu4.i) == null || (interfaceC1208540hRhLJ = interfaceC1209350hT0.LJ()) == null) {
            return;
        }
        C1209290hSu c1209290hSu5 = (C1209290hSu) this.b;
        if (c1209290hSu5 != null && (interfaceC1209350hT02 = c1209290hSu5.i) != null) {
            aiStatusRecordInfoLIZ = interfaceC1209350hT02.LIZ();
        } else {
            aiStatusRecordInfoLIZ = null;
        }
        C1209290hSu c1209290hSu6 = (C1209290hSu) this.b;
        if (c1209290hSu6 != null) {
            aiCardRenderInfo = c1209290hSu6.n;
        }
        interfaceC1208540hRhLJ.LJIIIZ(aiStatusRecordInfoLIZ, 2, aiCardRenderInfo);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.BaseAiTextPresenter
    /* renamed from: X */
    public final void U(C1209290hSu moduleModel) {
        String str;
        Integer numValueOf;
        AiTextRenderState value;
        AiTextRenderState value2;
        int i;
        InterfaceC1209350hT0 interfaceC1209350hT0;
        CachedStreamContent cachedStreamContentLIZJ;
        String strLJFF;
        String strLJ;
        C1208270hRG c1208270hRGW;
        C1184790gpO<C1209580hTN> c1184790gpO;
        C1184790gpO<AiStreamTypingStateValue> c1184790gpO2;
        C1184790gpO<AiTextRenderState> c1184790gpO3;
        C1184790gpO<C1209730hTc> c1184790gpO4;
        C1184790gpO<List<C1205890hNQ>> c1184790gpO5;
        CachedStreamContent cachedStreamContentLIZJ2;
        String strLJFF2;
        C1184790gpO<AiTextRenderState> c1184790gpO6;
        Intrinsics.checkNotNullParameter(moduleModel, "moduleModel");
        InterfaceC1208540hRh interfaceC1208540hRhLJ = moduleModel.i.LJ();
        if (interfaceC1208540hRhLJ != null) {
            moduleModel.i.LIZ();
            interfaceC1208540hRhLJ.LJ(moduleModel.n);
        }
        super.U(moduleModel);
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        String str2 = null;
        if (c1209290hSu != null) {
            str = c1209290hSu.a;
        } else {
            str = null;
        }
        if (!Intrinsics.areEqual(str, this.n)) {
            this.k = null;
            this.f11998m = false;
            this.o = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MarkdownControlP: onBind isEnd=");
        sb.append(moduleModel.i.LJFF());
        sb.append(", interrupt=");
        CachedStreamContent cachedStreamContentLIZJ3 = moduleModel.i.LIZJ();
        if (cachedStreamContentLIZJ3 != null) {
            numValueOf = Integer.valueOf(cachedStreamContentLIZJ3.LJII);
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", state=");
        C1208270hRG c1208270hRGW2 = W();
        if (c1208270hRGW2 != null && (c1184790gpO6 = c1208270hRGW2.b) != null) {
            value = c1184790gpO6.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(' ');
        sb.append(V());
        C1200500hEj.LJII("AiTextComponent", StringBuilderCache.release(sb));
        if (moduleModel.i.LIZJ() == null) {
            InterfaceC1209350hT0 interfaceC1209350hT02 = moduleModel.i;
            CachedStreamContent cachedStreamContent = new CachedStreamContent(moduleModel);
            List<C1205890hNQ> streamData = moduleModel.i.getStreamData();
            if (streamData != null && cachedStreamContent.LIZIZ == null) {
                cachedStreamContent.LJII(streamData);
            }
            interfaceC1209350hT02.LJIIIIZZ(cachedStreamContent);
        }
        CachedStreamContent cachedStreamContentA0 = a0();
        if (cachedStreamContentA0 != null) {
            cachedStreamContentA0.LJIIJJI = new ALambdaS963S0100000_26(this, 27);
        }
        if (this.i == null) {
            this.i = new AiTextTypingPresenter(getQContext().context(), this);
        }
        this.v = 0;
        AiTextTypingPresenter aiTextTypingPresenter = this.i;
        if (aiTextTypingPresenter != null) {
            aiTextTypingPresenter.LIZJ = moduleModel;
            Lazy<ITypeWriterService> lazy = AiTextTypingPresenter.LJII;
            if (C1209330hSy.LIZ(moduleModel)) {
                aiTextTypingPresenter.LJFF = FlowKt.launchIn(FlowKt.onEach(C1209330hSy.LIZIZ().LLLFF(aiTextTypingPresenter.LIZ()), new AiTextTypingPresenter$collectFlow$1(aiTextTypingPresenter, null)), CoroutineScopeKt.plus(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate()));
                Integer currentPosition = C1209330hSy.LIZIZ().getCurrentPosition(aiTextTypingPresenter.LIZ());
                if (((currentPosition != null && currentPosition.intValue() > 0) || !moduleModel.f3073m) && (cachedStreamContentLIZJ2 = moduleModel.i.LIZJ()) != null && (strLJFF2 = CachedStreamContent.LJFF(cachedStreamContentLIZJ2)) != null) {
                    C1209330hSy.LIZIZ().LLLF(strLJFF2.length(), aiTextTypingPresenter.LIZ());
                }
            }
        }
        C1208270hRG c1208270hRGW3 = W();
        if (c1208270hRGW3 != null && (c1184790gpO5 = c1208270hRGW3.a) != null) {
            c1184790gpO5.observe(getQContext().lifecycleOwner(), this.q);
        }
        C1208270hRG c1208270hRGW4 = W();
        if (c1208270hRGW4 != null && (c1184790gpO4 = c1208270hRGW4.e) != null) {
            c1184790gpO4.observe(getQContext().lifecycleOwner(), this.r);
        }
        C1208270hRG c1208270hRGW5 = W();
        if (c1208270hRGW5 != null && (c1184790gpO3 = c1208270hRGW5.b) != null) {
            value2 = c1184790gpO3.getValue();
        } else {
            value2 = null;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MarkdownControlP setupVisibilityFromRenderState ");
        sb2.append(value2);
        sb2.append(' ');
        C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
        if (c1209290hSu2 != null) {
            str2 = c1209290hSu2.a;
        }
        sb2.append(str2);
        C1200500hEj.LJII("AiTextComponent", StringBuilderCache.release(sb2));
        if (value2 == null) {
            i = -1;
        } else {
            i = C1208360hRP.LIZ[value2.ordinal()];
        }
        switch (i) {
            case 1:
            case 2:
            case 5:
                c0().setVisibility(0);
                break;
            case 3:
            case 6:
                C1209290hSu c1209290hSu3 = (C1209290hSu) this.b;
                if (c1209290hSu3 != null && (interfaceC1209350hT0 = c1209290hSu3.i) != null && (cachedStreamContentLIZJ = interfaceC1209350hT0.LIZJ()) != null && (((strLJFF = CachedStreamContent.LJFF(cachedStreamContentLIZJ)) != null && (!StringsKt__StringsKt.isBlank(strLJFF))) || ((strLJ = cachedStreamContentLIZJ.LJ()) != null && (!StringsKt__StringsKt.isBlank(strLJ))))) {
                    c0().setVisibility(0);
                    break;
                } else {
                    c0().setVisibility(8);
                    break;
                }
            case 4:
                c0().setVisibility(8);
                break;
        }
        e0(true);
        C1208270hRG c1208270hRGW6 = W();
        if (c1208270hRGW6 != null && (c1184790gpO2 = c1208270hRGW6.c) != null) {
            c1184790gpO2.observe(getQContext().lifecycleOwner(), this.j);
        }
        if (Intrinsics.areEqual(moduleModel.i.LJFF(), Boolean.TRUE) && (c1208270hRGW = W()) != null && (c1184790gpO = c1208270hRGW.f) != null) {
            c1184790gpO.setValue(new C1209580hTN(b0()));
        }
        if (!this.l) {
            getQContext().lifecycleOwner().getLifecycle().addObserver(new C1209310hSw(this));
            this.l = true;
        }
        InterfaceC1208540hRh interfaceC1208540hRhLJ2 = moduleModel.i.LJ();
        if (interfaceC1208540hRhLJ2 != null) {
            moduleModel.i.LIZ();
            interfaceC1208540hRhLJ2.LJIIJ(moduleModel.n);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:163:0x0236, code lost:
    
        r9 = "";
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:166:0x023d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e0(boolean r11) {
        /*
            Method dump skipped, instructions count: 689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter.e0(boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0LRQ
    public final void LLLLLLZ(final String content, final boolean z) {
        AiTextRenderState value;
        String strLJI;
        LoadingIndicatorSpan loadingIndicatorSpan;
        C1208270hRG c1208270hRGW;
        C1184790gpO<AiTextTypeWriterState> c1184790gpO;
        C1184790gpO<AiTextTypeWriterState> c1184790gpO2;
        AiTextTypingPresenter aiTextTypingPresenter;
        InterfaceC1209350hT0 interfaceC1209350hT0;
        InterfaceC1208540hRh interfaceC1208540hRhLJ;
        AiCardRenderInfo aiCardRenderInfo;
        InterfaceC1209350hT0 interfaceC1209350hT02;
        InterfaceC1209350hT0 interfaceC1209350hT03;
        InterfaceC1208540hRh interfaceC1208540hRhLJ2;
        AiStatusRecordInfo aiStatusRecordInfoLIZ;
        AiCardRenderInfo aiCardRenderInfo2;
        InterfaceC1209350hT0 interfaceC1209350hT04;
        C1184790gpO<AiTextRenderState> c1184790gpO3;
        Intrinsics.checkNotNullParameter(content, "content");
        C1208270hRG c1208270hRGW2 = W();
        AiTextTypeWriterState value2 = null;
        if (c1208270hRGW2 != null && (c1184790gpO3 = c1208270hRGW2.b) != null) {
            value = c1184790gpO3.getValue();
        } else {
            value = null;
        }
        if (value != AiTextRenderState.INTERRUPTED) {
            SearchTool.LJIIJJI();
            if (!StringsKt__StringsKt.isBlank(content)) {
                C1209290hSu c1209290hSu = (C1209290hSu) this.b;
                if (c1209290hSu != null && (interfaceC1209350hT03 = c1209290hSu.i) != null && (interfaceC1208540hRhLJ2 = interfaceC1209350hT03.LJ()) != null) {
                    C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
                    if (c1209290hSu2 != null && (interfaceC1209350hT04 = c1209290hSu2.i) != null) {
                        aiStatusRecordInfoLIZ = interfaceC1209350hT04.LIZ();
                    } else {
                        aiStatusRecordInfoLIZ = null;
                    }
                    C1209290hSu c1209290hSu3 = (C1209290hSu) this.b;
                    if (c1209290hSu3 != null) {
                        aiCardRenderInfo2 = c1209290hSu3.n;
                    } else {
                        aiCardRenderInfo2 = null;
                    }
                    interfaceC1208540hRhLJ2.LIZIZ(aiStatusRecordInfoLIZ, aiCardRenderInfo2);
                }
                C1209290hSu c1209290hSu4 = (C1209290hSu) this.b;
                if (c1209290hSu4 != null && (interfaceC1209350hT0 = c1209290hSu4.i) != null && (interfaceC1208540hRhLJ = interfaceC1209350hT0.LJ()) != null) {
                    C1209290hSu c1209290hSu5 = (C1209290hSu) this.b;
                    if (c1209290hSu5 != null && (interfaceC1209350hT02 = c1209290hSu5.i) != null) {
                        interfaceC1209350hT02.LIZ();
                    }
                    C1209290hSu c1209290hSu6 = (C1209290hSu) this.b;
                    if (c1209290hSu6 != null) {
                        aiCardRenderInfo = c1209290hSu6.n;
                    } else {
                        aiCardRenderInfo = null;
                    }
                    interfaceC1208540hRhLJ.LJIIJJI(aiCardRenderInfo);
                }
            }
            CachedStreamContent cachedStreamContentA0 = a0();
            if (cachedStreamContentA0 == null || (strLJI = cachedStreamContentA0.LJI(content.length())) == null) {
                strLJI = content;
            }
            if (!z && ((aiTextTypingPresenter = this.i) == null || (!aiTextTypingPresenter.LJI && aiTextTypingPresenter.LIZLLL.length() - aiTextTypingPresenter.LJ <= 0))) {
                loadingIndicatorSpan = (LoadingIndicatorSpan) this.p.getValue();
            } else {
                loadingIndicatorSpan = null;
            }
            k0(loadingIndicatorSpan, strLJI, new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter$onWriteUpdate$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    C1209290hSu c1209290hSu7;
                    InterfaceC1209350hT0 interfaceC1209350hT05;
                    InterfaceC1208540hRh interfaceC1208540hRhLJ3;
                    AiStatusRecordInfo aiStatusRecordInfoLIZ2;
                    InterfaceC1209350hT0 interfaceC1209350hT06;
                    if ((!StringsKt__StringsKt.isBlank(content)) && (c1209290hSu7 = (C1209290hSu) this.b) != null && (interfaceC1209350hT05 = c1209290hSu7.i) != null && (interfaceC1208540hRhLJ3 = interfaceC1209350hT05.LJ()) != null) {
                        C1209290hSu c1209290hSu8 = (C1209290hSu) this.b;
                        AiCardRenderInfo aiCardRenderInfo3 = null;
                        if (c1209290hSu8 != null && (interfaceC1209350hT06 = c1209290hSu8.i) != null) {
                            aiStatusRecordInfoLIZ2 = interfaceC1209350hT06.LIZ();
                        } else {
                            aiStatusRecordInfoLIZ2 = null;
                        }
                        AiTextMarkdownControlPresenter<S> aiTextMarkdownControlPresenter = this;
                        C1209290hSu c1209290hSu9 = (C1209290hSu) aiTextMarkdownControlPresenter.b;
                        if (c1209290hSu9 != null) {
                            aiCardRenderInfo3 = c1209290hSu9.n;
                        }
                        interfaceC1208540hRhLJ3.LJII(aiStatusRecordInfoLIZ2, aiCardRenderInfo3, (C0LUS) aiTextMarkdownControlPresenter.u.getValue());
                    }
                    return Unit.INSTANCE;
                }
            }, z);
            C1208270hRG c1208270hRGW3 = W();
            if (c1208270hRGW3 != null && (c1184790gpO2 = c1208270hRGW3.d) != null) {
                value2 = c1184790gpO2.getValue();
            }
            AiTextTypeWriterState aiTextTypeWriterState = AiTextTypeWriterState.RESUME;
            if (value2 != aiTextTypeWriterState && (c1208270hRGW = W()) != null && (c1184790gpO = c1208270hRGW.d) != null) {
                c1184790gpO.setValue(aiTextTypeWriterState);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void i0(int i, String str, boolean z) {
        BaseMobEvent trendingWordsClick;
        Map<String, Object> map;
        if (z) {
            trendingWordsClick = new TrendingWordsShow();
        } else {
            trendingWordsClick = new TrendingWordsClick();
        }
        C1209290hSu c1209290hSu = (C1209290hSu) this.b;
        Map<String, Object> map2 = null;
        if (c1209290hSu != null) {
            map = c1209290hSu.e;
        } else {
            map = null;
        }
        trendingWordsClick.LJJ(map, false);
        C1209290hSu c1209290hSu2 = (C1209290hSu) this.b;
        if (c1209290hSu2 != null) {
            map2 = c1209290hSu2.f;
        }
        trendingWordsClick.LJJIIZ(map2);
        C8398039t c8398039t = InterfaceC1992507kW.LIZ;
        trendingWordsClick.LJ("search_position", "ai_chat", c8398039t);
        trendingWordsClick.LJ("words_content", str, c8398039t);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("1-");
        sb.append(i);
        trendingWordsClick.LJ("words_position", StringBuilderCache.release(sb), c8398039t);
        trendingWordsClick.LJ("words_source", "ai_underline_words", c8398039t);
        trendingWordsClick.post();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00bb A[PHI: r1 r2 r12
      0x00bb: PHI (r1v7 java.util.List) = (r1v4 java.util.List), (r1v8 java.util.List) binds: [B:48:0x0136, B:24:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r2v6 java.lang.String) = (r2v3 java.lang.String), (r2v7 java.lang.String) binds: [B:48:0x0136, B:24:0x00b3] A[DONT_GENERATE, DONT_INLINE]
      0x00bb: PHI (r12v12 java.lang.String) = (r12v2 java.lang.String), (r12v14 java.lang.String) binds: [B:48:0x0136, B:24:0x00b3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0139 A[PHI: r2 r12
      0x0139: PHI (r2v4 java.lang.String) = (r2v3 java.lang.String), (r2v6 java.lang.String) binds: [B:48:0x0136, B:26:0x00bf] A[DONT_GENERATE, DONT_INLINE]
      0x0139: PHI (r12v3 java.lang.String) = (r12v2 java.lang.String), (r12v12 java.lang.String) binds: [B:48:0x0136, B:26:0x00bf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0110 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k0(com.ss.android.ugc.aweme.search.ai.basecore.component.LoadingIndicatorSpan r26, java.lang.String r27, kotlin.jvm.functions.Function0 r28, boolean r29) {
        /*
            Method dump skipped, instructions count: 550
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.commonbiz.component.text.presenter.AiTextMarkdownControlPresenter.k0(com.ss.android.ugc.aweme.search.ai.basecore.component.LoadingIndicatorSpan, java.lang.String, kotlin.jvm.functions.Function0, boolean):void");
    }
}
