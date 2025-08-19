package com.ss.android.ugc.aweme.toolbar;

import X.C0RDW;
import X.C0T61;
import X.C0UCM;
import X.C1395010mIS;
import X.C1395240mIp;
import X.C1395270mIs;
import X.C2226908hE;
import X.C2268221DjV;
import X.InterfaceC1394960mIN;
import X.InterfaceC680210QfQ;
import X.InterfaceC727310SYc;
import android.app.Application;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.TrackExtKt$asTrackingContext$2;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniAdvanceEditorConfig;
import com.ss.android.ugc.aweme.tools.infini.toolbar.config.InfiniQuickSaveConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS36S0301000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS88S0210000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class AbsToolbarItemConfiguration implements Comparable<AbsToolbarItemConfiguration>, InterfaceC680210QfQ {
    public static final /* synthetic */ int l = 0;
    public final MutableLiveData<Integer> a;
    public final MutableLiveData b;
    public boolean c;
    public InterfaceC1394960mIN d;
    public boolean e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;

    public void LIZLLL(View view) {
    }

    public boolean LJ() {
        return false;
    }

    public boolean LJFF() {
        return this instanceof InfiniAdvanceEditorConfig;
    }

    public void LJIIJJI(int i) {
    }

    public abstract void LJIIL();

    @Deprecated(message = "not supported anymore")
    public boolean LJIILJJIL() {
        return this instanceof C1395240mIp;
    }

    public boolean LJIILL() {
        return !(this instanceof InfiniQuickSaveConfig);
    }

    public boolean LJIIZILJ() {
        return false;
    }

    public void LJIJI() {
    }

    public void LJIJJ() {
    }

    public void LJIJJLI(View view) {
    }

    public void LJIL(LottieAnimationView lottieAnimationView, SmartImageView smartImageView) {
    }

    public boolean LJJ(SmartImageView smartImageView, View view) {
        return false;
    }

    public void LJJI(TextView textView) {
    }

    public boolean LJJIFFI(View view, AbsToolbarItemConfiguration absToolbarItemConfiguration) {
        return false;
    }

    public int LJJIII() {
        return 1;
    }

    public Float LJJIIJZLJL() {
        return null;
    }

    public int LJJIIZ() {
        return R.color.white;
    }

    public abstract int LJJIIZI();

    public Drawable LJJIJ() {
        return null;
    }

    public int LJJIJIIJI() {
        return -1;
    }

    public C2226908hE LJJIJIIJIL() {
        return null;
    }

    public abstract C0RDW LJJIJIL();

    public String LJJIJL() {
        return "";
    }

    public boolean LJJIJLIJ() {
        return false;
    }

    public boolean LJJIL() {
        return false;
    }

    public abstract int LJJJ();

    public abstract boolean LJJJI();

    public final FragmentActivity LJI() {
        return (FragmentActivity) this.h.getValue();
    }

    public final VideoPublishEditModel LJII() {
        return (VideoPublishEditModel) this.j.getValue();
    }

    public final CreationData LJIIIIZZ() {
        return (CreationData) this.k.getValue();
    }

    public final ShortVideoContext LJIIIZ() {
        return (ShortVideoContext) this.i.getValue();
    }

    public final C0UCM LJIIJ() {
        return (C0UCM) this.g.getValue();
    }

    public final void LJIJ() {
        InterfaceC1394960mIN interfaceC1394960mIN = this.d;
        if (interfaceC1394960mIN != null) {
            interfaceC1394960mIN.LJIIJ(true);
        }
    }

    public final int hashCode() {
        return LJJIJIL().hashCode() + LJJIJIIJI() + LJJIIZI() + LJJJ();
    }

    public AbsToolbarItemConfiguration() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = mutableLiveData;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 939));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS847S0100000_16(this, 938));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 339));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 763));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 764));
    }

    public final void LJIILIIL() {
        ArrayList arrayList;
        CharSequence confName;
        List<C1395010mIS> listLJIIIIZZ;
        InterfaceC1394960mIN interfaceC1394960mIN = this.d;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ = interfaceC1394960mIN.LJIIIIZZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((C1395010mIS) it.next()).f));
            }
        } else {
            arrayList = new ArrayList();
        }
        try {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            confName = LJJIZ(LJJJ(), application);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.to.abs34", "mits", "java/lang/Exception", ProfileManager.VERSION);
            confName = LJJIJIL().getConfName();
        }
        CreativeMonitorExperiment.LJII("show_toolbar_icon", new ALambdaS36S0301000_16(this, (AbsToolbarItemConfiguration) arrayList, (List<String>) CollectionsKt___CollectionsKt.indexOf((List<? extends CharSequence>) arrayList, confName), (int) confName, (CharSequence) 2));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarItemConfig: id:");
        sb.append(LJJIJIL().getConfName());
        sb.append(", position:");
        sb.append(LJJIJIL().getOrdinal());
        sb.append(", icon:");
        sb.append(LJJIJIIJI());
        sb.append(", desc:");
        sb.append(LJJIIZI());
        sb.append(", state:");
        sb.append(this.b.getValue());
        return StringBuilderCache.release(sb);
    }

    public void LJIILLIIL(boolean z) {
        InterfaceC1394960mIN interfaceC1394960mIN = this.d;
        if (interfaceC1394960mIN != null) {
            C1395270mIs.LIZLLL(1L, new ALambdaS88S0210000_29(interfaceC1394960mIN, this, z, 1));
        }
    }

    public final void LIZIZ(InterfaceC1394960mIN interfaceC1394960mIN) {
        this.d = interfaceC1394960mIN;
        if (!this.c) {
            if (this.b.getValue() == 0) {
                LIZJ(LJJIII(), false);
            }
            this.c = true;
        }
    }

    @Override // java.lang.Comparable
    public final int compareTo(AbsToolbarItemConfiguration absToolbarItemConfiguration) {
        AbsToolbarItemConfiguration other = absToolbarItemConfiguration;
        Intrinsics.checkNotNullParameter(other, "other");
        return LJJIJIL().getOrdinal() - other.LJJIJIL().getOrdinal();
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof AbsToolbarItemConfiguration)) {
            return false;
        }
        AbsToolbarItemConfiguration absToolbarItemConfiguration = (AbsToolbarItemConfiguration) obj;
        if (!Intrinsics.areEqual(LJJIJIL().getConfName(), absToolbarItemConfiguration.LJJIJIL().getConfName()) || LJJIJIL().getOrdinal() != absToolbarItemConfiguration.LJJIJIL().getOrdinal()) {
            return false;
        }
        return true;
    }

    public void onClick(View view) {
        ArrayList arrayList;
        CharSequence confName;
        List<C1395010mIS> listLJIIIIZZ;
        InterfaceC727310SYc interfaceC727310SYcCe = C2268221DjV.LIZ().LJIIZILJ().ce();
        FragmentActivity fragmentActivityLJI = LJI();
        Intrinsics.checkNotNull(fragmentActivityLJI, "null cannot be cast to non-null type android.app.Activity");
        interfaceC727310SYcCe.LJIIZILJ(fragmentActivityLJI);
        InterfaceC1394960mIN interfaceC1394960mIN = this.d;
        TrackExtKt$asTrackingContext$2 trackExtKt$asTrackingContext$2LIZJ = null;
        if (interfaceC1394960mIN != null && (listLJIIIIZZ = interfaceC1394960mIN.LJIIIIZZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIIZZ, 10));
            Iterator<T> it = listLJIIIIZZ.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf(((C1395010mIS) it.next()).f));
            }
        } else {
            arrayList = new ArrayList();
        }
        try {
            Application application = ApplicationHolder.getApplication();
            Intrinsics.checkNotNullExpressionValue(application, "getApplication(...)");
            confName = LJJIZ(LJJJ(), application);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.to.abs34", "mclic", "java/lang/Exception", ProfileManager.VERSION);
            confName = LJJIJIL().getConfName();
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends CharSequence>) arrayList, confName);
        CreationData creationDataLJIIIIZZ = LJIIIIZZ();
        if (creationDataLJIIIIZZ != null) {
            trackExtKt$asTrackingContext$2LIZJ = C0T61.LIZJ(creationDataLJIIIIZZ);
        }
        CreativeMonitorExperiment.LJFF("click_toolbar_icon", trackExtKt$asTrackingContext$2LIZJ, new ALambdaS36S0301000_16(this, (AbsToolbarItemConfiguration) arrayList, (List<String>) iIndexOf, (int) confName, (CharSequence) 1));
    }

    public CharSequence LJJIIJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getText(i);
    }

    public CharSequence LJJIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return context.getResources().getText(i);
    }

    public final void LIZJ(int i, boolean z) {
        Integer value = this.a.getValue();
        if (value != null && value.intValue() == i) {
            return;
        }
        this.a.setValue(Integer.valueOf(i));
        if (z) {
            LJIILLIIL(true);
        }
    }

    public void LJJJIL(SmartImageView smartImageView, View view, View view2, View view3) {
        Integer value = this.a.getValue();
        if (value != null && value.intValue() == 0) {
            if (smartImageView != null) {
                smartImageView.setAlpha(0.5f);
            }
        } else {
            if (smartImageView == null) {
                return;
            }
            smartImageView.setAlpha(1.0f);
        }
    }
}
