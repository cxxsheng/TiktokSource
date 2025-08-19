package com.ss.android.ugc.gamora.recorder.bottom;

import X.AbstractC687310Qqs;
import X.C1339120kqJ;
import X.C1G59;
import X.C2317371Fga;
import X.C521030KOs;
import X.C686190Qp4;
import X.C686210Qp6;
import X.C687340Qqv;
import X.C687400Qr1;
import X.C687410Qr2;
import X.C687430Qr4;
import X.C690140QvR;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC687050QqS;
import X.InterfaceC687330Qqu;
import X.InterfaceC687460Qr7;
import Y.AComparatorS799S0100000_16;
import android.text.TextUtils;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.CameraBottomTabSortOrder;
import com.ss.android.ugc.aweme.familiar.FamiliarRecordPageUtil;
import com.ss.android.ugc.aweme.services.composer.camera.CameraTabConverter;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.performance.RecordComponentsPerfExperiment;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.shortvideo.widget.TabHost;
import com.ss.android.ugc.gamora.recorder.bottom.BottomTabManager;
import com.ss.android.ugc.gamora.recorder.bottom.TabItemListener;
import com.ss.ugc.aweme.creation.camera.CameraComposer;
import com.ss.ugc.aweme.creation.camera.Mode;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.ALambdaS847S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class BottomTabManager implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public final C687340Qqv b;
    public final Function0<C686210Qp6> c;
    public final List<C687430Qr4> d;
    public C694510R5y<C686210Qp6> e;
    public C687400Qr1 f;
    public TabHost g;
    public ShortVideoContext h;
    public final boolean i;
    public final Lazy j;
    public final List<InterfaceC687050QqS> k;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final C694510R5y<C686210Qp6> LIZJ() {
        C694510R5y<C686210Qp6> c694510R5y = this.e;
        if (c694510R5y != null) {
            return c694510R5y;
        }
        Intrinsics.throwUninitializedPropertyAccessException("bottomTabIndexChangeEvent");
        return null;
    }

    public final String LIZLLL() {
        String str;
        TabHost tabHost = this.g;
        if (tabHost == null) {
            return "";
        }
        TabHost tabHost2 = this.g;
        if (tabHost2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            tabHost2 = null;
        }
        Object objLIZ = tabHost.LIZ(tabHost2.getCurrentIndex());
        if (!(objLIZ instanceof String) || (str = (String) objLIZ) == null) {
            return "";
        }
        return str;
    }

    public final void LJIIIIZZ() {
        C1G59.LIZJ(C1339120kqJ.LIZIZ, "BottomTabPresenter dispatchEvent BottomTabIndexChangeEvent");
        String defaultTag = C2317371Fga.LIZ.getString(R.string.__res_0x7f117428);
        Intrinsics.checkNotNullExpressionValue(defaultTag, "getString(...)");
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            C687410Qr2 c687410Qr2 = ((C687430Qr4) it.next()).LIZ;
            if (c687410Qr2.LIZLLL) {
                defaultTag = c687410Qr2.LIZIZ;
            }
        }
        Intrinsics.checkNotNullParameter(defaultTag, "defaultTag");
        C686210Qp6 c686210Qp6 = new C686210Qp6(null, defaultTag, 0, null);
        c686210Qp6.LIZJ = true;
        C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BottomTabPresenter(");
        sb.append(this.i);
        sb.append(") triggerTabChange: ");
        sb.append(c686210Qp6.LJI);
        sb.append(' ');
        sb.append(c686210Qp6.LJFF);
        sb.append(", ");
        sb.append(c686210Qp6.LIZJ);
        C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
        LJ(c686210Qp6);
        LIZJ().LJI(c686210Qp6);
    }

    public final View LIZIZ(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        TabHost tabHost = this.g;
        if (tabHost == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            tabHost = null;
        }
        if (tabHost.e != null) {
            for (int i = 0; i < tabHost.e.getChildCount(); i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(tabHost.e, i);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && tag.equals(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag())) {
                    return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                }
            }
        }
        return null;
    }

    public final void LJ(C686210Qp6 c686210Qp6) {
        String string;
        C686190Qp4 c686190Qp4 = new C686190Qp4(c686210Qp6.LIZJ);
        c686190Qp4.LIZIZ = c686210Qp6;
        Iterator it = ((ArrayList) this.d).iterator();
        while (it.hasNext()) {
            C687430Qr4 c687430Qr4 = (C687430Qr4) it.next();
            C687410Qr2 c687410Qr2 = c687430Qr4.LIZ;
            if (TextUtils.equals((CharSequence) c686210Qp6.LJFF, c687410Qr2.LIZIZ)) {
                c687430Qr4.LIZJ.setValue(Boolean.FALSE);
                if (c687410Qr2.LJ != null) {
                    if (!RecordComponentsPerfExperiment.LIZ()) {
                        C521030KOs c521030KOs = C521030KOs.LIZIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleBottomTabIndexChangeEvent onTabUnselected:");
                        sb.append(c686210Qp6);
                        ToolsLogUtil.i(c521030KOs, "DualCamera", StringBuilderCache.release(sb));
                    }
                    TabItemListener tabItemListener = c687410Qr2.LJ;
                    Intrinsics.checkNotNull(tabItemListener);
                    tabItemListener.LIZ(c687410Qr2, c686190Qp4);
                }
            }
            Object obj = c686210Qp6.LJI;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.CharSequence");
            if (TextUtils.equals((CharSequence) obj, c687410Qr2.LIZIZ)) {
                c687430Qr4.LIZJ.setValue(Boolean.TRUE);
                if (c687410Qr2.LJ != null) {
                    String str = c687410Qr2.LIZIZ;
                    AbstractC687310Qqs abstractC687310Qqs = c687430Qr4.LIZIZ;
                    String string2 = null;
                    if (abstractC687310Qqs != null) {
                        string = abstractC687310Qqs.getString(R.string.__res_0x7f11743c);
                    } else {
                        string = null;
                    }
                    if (!Intrinsics.areEqual(str, string)) {
                        String str2 = c687410Qr2.LIZIZ;
                        AbstractC687310Qqs abstractC687310Qqs2 = c687430Qr4.LIZIZ;
                        if (abstractC687310Qqs2 != null) {
                            string2 = abstractC687310Qqs2.getString(R.string.__res_0x7f117423);
                        }
                        Intrinsics.areEqual(str2, string2);
                    }
                    if (!RecordComponentsPerfExperiment.LIZ()) {
                        C521030KOs c521030KOs2 = C521030KOs.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleBottomTabIndexChangeEvent onTabSelected:");
                        sb2.append(c686210Qp6);
                        ToolsLogUtil.i(c521030KOs2, "DualCamera", StringBuilderCache.release(sb2));
                    }
                    TabItemListener tabItemListener2 = c687410Qr2.LJ;
                    Intrinsics.checkNotNull(tabItemListener2);
                    tabItemListener2.LIZIZ(c687410Qr2, c686190Qp4);
                }
            }
        }
    }

    public final void LJFF(List<? extends InterfaceC687330Qqu> bottoms, C694510R5y<C686210Qp6> bottomTabIndexChangeEvent) {
        Intrinsics.checkNotNullParameter(bottoms, "bottoms");
        Intrinsics.checkNotNullParameter(bottomTabIndexChangeEvent, "bottomTabIndexChangeEvent");
        this.e = bottomTabIndexChangeEvent;
        for (InterfaceC687330Qqu interfaceC687330Qqu : bottoms) {
            ((ArrayList) this.d).add(new C687430Qr4(interfaceC687330Qqu.LIZIZ(), interfaceC687330Qqu.LIZ()));
        }
    }

    public final C687430Qr4 LIZ(int i, InterfaceC687330Qqu bottomTab) {
        Intrinsics.checkNotNullParameter(bottomTab, "bottomTab");
        TabHost tabHost = null;
        if (this.f == null || this.g == null) {
            return null;
        }
        bottomTab.initialize();
        C687430Qr4 c687430Qr4 = new C687430Qr4(bottomTab.LIZIZ(), bottomTab.LIZ());
        ((ArrayList) this.d).add(c687430Qr4);
        C687410Qr2 c687410Qr2 = c687430Qr4.LIZ;
        String text = c687410Qr2.LIZ;
        String tag = c687410Qr2.LIZIZ;
        C687400Qr1 c687400Qr1 = this.f;
        if (c687400Qr1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tabConfig");
            c687400Qr1 = null;
        }
        c687400Qr1.getClass();
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(tag, "tag");
        c687400Qr1.LIZ(i, new C687410Qr2(text, tag, "", false, null));
        TabHost tabHost2 = this.g;
        if (tabHost2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
        } else {
            tabHost = tabHost2;
        }
        tabHost.requestLayout();
        return c687430Qr4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(ShortVideoContext shortVideoContext, TabHost bottomTabHost) {
        boolean z;
        CameraComposer camera;
        Mode mode;
        String tabTag;
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        Intrinsics.checkNotNullParameter(bottomTabHost, "bottomTabHost");
        this.h = shortVideoContext;
        this.g = bottomTabHost;
        TabHost tabHost = null;
        ShortVideoContext shortVideoContext2 = this.h;
        if (shortVideoContext2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext2 = null;
        }
        C687400Qr1 c687400Qr1 = new C687400Qr1(shortVideoContext2, bottomTabHost);
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) this.d).iterator();
        while (true) {
            if (it.hasNext()) {
                C687430Qr4 c687430Qr4 = (C687430Qr4) it.next();
                String str = c687430Qr4.LIZ.LIZIZ;
                if (str != null && str.length() != 0) {
                    String str2 = c687430Qr4.LIZ.LIZIZ;
                    FamiliarRecordPageUtil.LIZJ.getClass();
                    if (TextUtils.equals(str2, FamiliarRecordPageUtil.LJIIIZ)) {
                        z = true;
                        break;
                    }
                }
            } else {
                z = false;
                break;
            }
        }
        Iterator it2 = ((ArrayList) this.d).iterator();
        while (it2.hasNext()) {
            C687430Qr4 c687430Qr42 = (C687430Qr4) it2.next();
            String str3 = c687430Qr42.LIZ.LIZIZ;
            if (z) {
                if (str3 != null && str3.length() != 0) {
                    if (this.i) {
                        if (FamiliarRecordPageUtil.LJIIJ(str3)) {
                        }
                    } else if (!FamiliarRecordPageUtil.LJIIJ(str3)) {
                    }
                }
            }
            arrayList.add(c687430Qr42);
        }
        ShortVideoContext shortVideoContext3 = this.h;
        if (shortVideoContext3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
            shortVideoContext3 = null;
        }
        if (shortVideoContext3.U6 != null) {
            ShortVideoContext shortVideoContext4 = this.h;
            if (shortVideoContext4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shortVideoContext");
                shortVideoContext4 = null;
            }
            Creation creation = shortVideoContext4.U6;
            if (creation != null && (camera = creation.getCamera()) != null && (mode = camera.getMode()) != null) {
                List<String> allowMode = mode.getAllowMode();
                ArrayList arrayList2 = new ArrayList();
                Iterator<T> it3 = allowMode.iterator();
                while (it3.hasNext()) {
                    String tabTag2 = CameraTabConverter.INSTANCE.getTabTag((String) it3.next());
                    if (tabTag2 != null) {
                        arrayList2.add(tabTag2);
                    }
                }
                List<String> blockMode = mode.getBlockMode();
                ArrayList arrayList3 = new ArrayList();
                Iterator<T> it4 = blockMode.iterator();
                while (it4.hasNext()) {
                    String tabTag3 = CameraTabConverter.INSTANCE.getTabTag((String) it4.next());
                    if (tabTag3 != null) {
                        arrayList3.add(tabTag3);
                    }
                }
                Map<String, String> modeName = mode.getModeName();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<String, String> entry : modeName.entrySet()) {
                    if (CameraTabConverter.INSTANCE.containsMode(entry.getKey())) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(CameraTabConverter.INSTANCE.getTabTag((String) entry2.getKey()), entry2.getValue());
                }
                String currentMode = mode.getCurrentMode();
                if (currentMode != null) {
                    tabTag = CameraTabConverter.INSTANCE.getTabTag(currentMode);
                } else {
                    tabTag = null;
                }
                Iterator it5 = arrayList.iterator();
                while (it5.hasNext()) {
                    C687430Qr4 c687430Qr43 = (C687430Qr4) it5.next();
                    if ((!(!arrayList2.isEmpty()) || arrayList2.contains(c687430Qr43.LIZ.LIZIZ)) && !arrayList3.contains(c687430Qr43.LIZ.LIZIZ)) {
                        if (linkedHashMap2.containsKey(c687430Qr43.LIZ.LIZIZ)) {
                            C687410Qr2 c687410Qr2 = c687430Qr43.LIZ;
                            String str4 = (String) linkedHashMap2.get(c687410Qr2.LIZIZ);
                            if (str4 == null) {
                                str4 = "";
                            }
                            c687410Qr2.LIZ = str4;
                        }
                        if (Intrinsics.areEqual(c687430Qr43.LIZ.LIZIZ, tabTag)) {
                            c687430Qr43.LIZ.LIZLLL = true;
                        }
                    } else {
                        it5.remove();
                    }
                }
            }
        }
        if (this.i && !((Boolean) CameraBottomTabSortOrder.LIZJ.getValue()).booleanValue()) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new AComparatorS799S0100000_16(this, 3));
        }
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            c687400Qr1.LIZ(-1, ((C687430Qr4) it6.next()).LIZ);
        }
        this.f = c687400Qr1;
        TabHost tabHost2 = this.g;
        if (tabHost2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
            tabHost2 = null;
        }
        tabHost2.g.add(new TabHost.OnTabIndexChangedListener() { // from class: X.0Qr0
            @Override // com.ss.android.ugc.aweme.shortvideo.widget.TabHost.OnTabIndexChangedListener
            public final boolean blockSelected(int i, int i2) {
                TabHost tabHost3 = this.LIZ.g;
                if (tabHost3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost3 = null;
                }
                Object objLIZ = tabHost3.LIZ(i2);
                Iterator it7 = ((ArrayList) this.LIZ.d).iterator();
                while (it7.hasNext()) {
                    C687410Qr2 c687410Qr22 = ((C687430Qr4) it7.next()).LIZ;
                    Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.CharSequence");
                    if (TextUtils.equals((CharSequence) objLIZ, c687410Qr22.LIZIZ)) {
                        TabItemListener tabItemListener = c687410Qr22.LJ;
                        if (tabItemListener == null || !tabItemListener.blockSelected()) {
                            return false;
                        }
                        return true;
                    }
                }
                return false;
            }

            @Override // com.ss.android.ugc.aweme.shortvideo.widget.TabHost.OnTabIndexChangedListener
            public final void LIZ(int i, int i2, int i3, boolean z2) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
                C686210Qp6 c686210Qp6;
                TabHost tabHost3 = this.LIZ.g;
                C686210Qp6 c686210Qp6Invoke = null;
                if (tabHost3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost3 = null;
                }
                LinearLayout linearLayout = tabHost3.e;
                if (linearLayout == null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = null;
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(linearLayout, i2);
                }
                TabHost tabHost4 = this.LIZ.g;
                if (tabHost4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost4 = null;
                }
                Object objLIZ = tabHost4.LIZ(i2);
                if (objLIZ == null) {
                    objLIZ = "";
                }
                TabHost tabHost5 = this.LIZ.g;
                if (tabHost5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost5 = null;
                }
                Object objLIZ2 = tabHost5.LIZ(i);
                C687340Qqv c687340Qqv = this.LIZ.b;
                if (c687340Qqv != null) {
                    c686210Qp6 = c687340Qqv.LIZ;
                } else {
                    c686210Qp6 = null;
                }
                C686210Qp6 c686210Qp62 = new C686210Qp6(objLIZ2, objLIZ, i3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                c686210Qp62.LIZJ = z2;
                BottomTabManager bottomTabManager = this.LIZ;
                boolean z3 = bottomTabManager.i;
                c686210Qp62.LIZLLL = z3;
                if (c686210Qp6 != null && c686210Qp6.LIZLLL != z3) {
                    Function0<C686210Qp6> function0 = bottomTabManager.c;
                    if (function0 != null) {
                        c686210Qp6Invoke = function0.invoke();
                    }
                    c686210Qp62.LJ = c686210Qp6Invoke;
                }
                C1339120kqJ c1339120kqJ = C1339120kqJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BottomTabPresenter(");
                sb.append(this.LIZ.i);
                sb.append(") onIndexChanged: ");
                sb.append(c686210Qp62);
                sb.append(", pre:");
                sb.append(i);
                sb.append(", cur:");
                sb.append(i2);
                C1G59.LIZJ(c1339120kqJ, StringBuilderCache.release(sb));
                BottomTabManager bottomTabManager2 = this.LIZ;
                C687340Qqv c687340Qqv2 = bottomTabManager2.b;
                if (c687340Qqv2 != null) {
                    c687340Qqv2.LIZ = c686210Qp62;
                }
                bottomTabManager2.LJ(c686210Qp62);
                if (!Intrinsics.areEqual(objLIZ, "")) {
                    this.LIZ.LIZJ().LJI(c686210Qp62);
                }
            }
        });
        Iterator it7 = ((ArrayList) this.k).iterator();
        while (it7.hasNext()) {
            Object next = it7.next();
            TabHost tabHost3 = this.g;
            if (tabHost3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                tabHost3 = null;
            }
            tabHost3.h.add(next);
        }
        TabHost tabHost4 = this.g;
        if (tabHost4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
        } else {
            tabHost = tabHost4;
        }
        tabHost.setOnCurrentTabClickListener(new InterfaceC687460Qr7() { // from class: X.0Qr3
            @Override // X.InterfaceC687460Qr7
            public final void onCurrentTabClick(int i) {
                TabHost tabHost5 = this.LIZ.g;
                C687400Qr1 c687400Qr12 = null;
                if (tabHost5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                    tabHost5 = null;
                }
                Object objLIZ = tabHost5.LIZ(i);
                C687400Qr1 c687400Qr13 = this.LIZ.f;
                if (c687400Qr13 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tabConfig");
                } else {
                    c687400Qr12 = c687400Qr13;
                }
                Function0<Unit> function0 = c687400Qr12.LIZIZ.get(objLIZ);
                if (function0 != null) {
                    function0.invoke();
                }
            }
        });
        C690140QvR.LIZIZ(this, new ALambdaS847S0100000_16(this, 1182));
    }

    public /* synthetic */ BottomTabManager(FragmentActivity fragmentActivity, ObjectContainer objectContainer, C687340Qqv c687340Qqv, int i) {
        this(fragmentActivity, objectContainer, (i & 4) != 0 ? null : c687340Qqv, (Function0<C686210Qp6>) null);
    }

    public BottomTabManager(FragmentActivity activity, ObjectContainer diContainer, C687340Qqv c687340Qqv, Function0<C686210Qp6> function0) {
        boolean z;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = c687340Qqv;
        this.c = function0;
        this.d = new ArrayList();
        new WeakReference(activity);
        if (function0 != null) {
            z = true;
        } else {
            z = false;
        }
        this.i = z;
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(840));
        this.k = new ArrayList();
    }

    public static void LJII(BottomTabManager bottomTabManager, String tag, boolean z, int i, int i2) {
        int i3 = 0;
        if ((i2 & 2) != 0) {
            z = false;
        }
        if ((i2 & 4) != 0) {
            i = 0;
        }
        bottomTabManager.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        C687400Qr1 c687400Qr1 = bottomTabManager.f;
        if (c687400Qr1 != null && bottomTabManager.g != null && c687400Qr1.LIZ.getChildCount() > 0) {
            int childCount = c687400Qr1.LIZ.getChildCount();
            int i4 = 0;
            while (true) {
                if (i4 >= childCount) {
                    break;
                }
                if (Intrinsics.areEqual(tag, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(c687400Qr1.LIZ, i4).getTag())) {
                    i3 = i4;
                    if (i3 < 0) {
                        return;
                    }
                } else {
                    i4++;
                }
            }
            TabHost tabHost = bottomTabManager.g;
            if (tabHost == null) {
                Intrinsics.throwUninitializedPropertyAccessException("bottomTabHost");
                tabHost = null;
            }
            tabHost.LJFF(i3, i, true, z);
        }
    }
}
