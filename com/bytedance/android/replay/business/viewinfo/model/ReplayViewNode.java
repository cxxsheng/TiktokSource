package com.bytedance.android.replay.business.viewinfo.model;

import X.C0XN9;
import X.C0XND;
import X.C0XNF;
import X.C0XNG;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.replay.util.ReplayReflectable;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;

/* loaded from: classes14.dex */
public final class ReplayViewNode {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final float LJIIIIZZ;
    public final float LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final int LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public final int LJIILL;
    public final float LJIILLIIL;
    public final float LJIIZILJ;
    public final float LJIJ;
    public final float LJIJI;
    public final float LJIJJ;
    public final float LJIJJLI;
    public final float LJIL;
    public final float LJJ;
    public final float LJJI;
    public final float LJJIFFI;
    public final int LJJII;
    public final int LJJIII;
    public final int LJJIIJ;
    public final int LJJIIJZLJL;
    public final int LJJIIZ;
    public final int LJJIIZI;
    public final int LJJIJ;
    public final int LJJIJIIJI;
    public final int LJJIJIIJIL;
    public final int LJJIJIL;
    public final int LJJIJL;
    public final int LJJIJLIJ;
    public final int LJJIL;
    public final C0XN9 LJJIZ;
    public final C0XN9 LJJJ;
    public final String LJJJI;
    public final View LJJJIL;
    public final int LJJJJ;
    public static final C0XNF LJJJJJ = new Object() { // from class: X.0XNF
    };
    public static final ConcurrentHashMap<String, Integer> LJJJJI = new ConcurrentHashMap<>();
    public static final int[] LJJJJIZL = new int[2];

    public final String toString() {
        String string;
        String string2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJJJJ);
        sb.append(',');
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(',');
        sb.append(this.LIZJ);
        sb.append(',');
        sb.append(this.LIZLLL);
        sb.append(',');
        sb.append(this.LJ);
        sb.append(',');
        sb.append(this.LJFF);
        sb.append(',');
        sb.append(this.LJI);
        sb.append(',');
        sb.append(this.LJII);
        sb.append(',');
        sb.append(this.LJIIIIZZ);
        sb.append(',');
        sb.append(this.LJIIIZ);
        sb.append(',');
        sb.append(this.LJIIJ);
        sb.append(',');
        sb.append(this.LJIIJJI);
        sb.append(',');
        sb.append(this.LJIIL);
        sb.append(',');
        sb.append(this.LJIILIIL);
        sb.append(',');
        sb.append(this.LJIILJJIL);
        sb.append(',');
        sb.append(this.LJIILL);
        sb.append(',');
        sb.append(this.LJIILLIIL);
        sb.append(',');
        sb.append(this.LJIIZILJ);
        sb.append(',');
        sb.append(this.LJIJ);
        sb.append(',');
        sb.append(this.LJIJI);
        sb.append(',');
        sb.append(this.LJIJJ);
        sb.append(',');
        sb.append(this.LJIJJLI);
        sb.append(',');
        sb.append(this.LJIL);
        sb.append(',');
        sb.append(this.LJJI);
        sb.append(',');
        sb.append(this.LJJIFFI);
        sb.append(',');
        sb.append(this.LJJII);
        sb.append(',');
        sb.append(this.LJJIII);
        sb.append(',');
        sb.append(this.LJJIIJ);
        sb.append(',');
        sb.append(this.LJJIIJZLJL);
        sb.append(',');
        sb.append(this.LJJIIZ);
        sb.append(',');
        sb.append(this.LJJIIZI);
        sb.append(',');
        sb.append(this.LJJIJ);
        sb.append(',');
        sb.append(this.LJJIJIIJI);
        sb.append(',');
        sb.append(this.LJJIJIIJIL);
        sb.append(',');
        sb.append(this.LJJIJIL);
        sb.append(',');
        sb.append(this.LJJIJL);
        sb.append(',');
        sb.append(this.LJJIJLIJ);
        sb.append(',');
        sb.append(this.LJJIL);
        sb.append(',');
        C0XN9 c0xn9 = this.LJJIZ;
        String str = "";
        if (c0xn9 == null || (string = c0xn9.toString()) == null) {
            string = "";
        }
        sb.append(string);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        C0XN9 c0xn92 = this.LJJJ;
        if (c0xn92 != null && (string2 = c0xn92.toString()) != null) {
            str = string2;
        }
        sb.append(str);
        sb.append(',');
        sb.append(this.LJJ);
        sb.append(',');
        sb.append(this.LJJJI);
        sb.append('@');
        return StringBuilderCache.release(sb);
    }

    public static String LIZ(Object obj) {
        if (obj == null) {
            return "null";
        }
        if (!(obj instanceof Number) && !(obj instanceof Character) && !(obj instanceof Boolean)) {
            if (obj instanceof String) {
                String str = (String) obj;
                String strTake = StringsKt___StringsKt.take(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, "\n", "\\n", false, 4, (Object) null), "\r", "\\r", false, 4, (Object) null), Constants.ACCEPT_TIME_SEPARATOR_SP, "", false, 4, (Object) null), "@", "", false, 4, (Object) null), 50);
                if (strTake.length() >= str.length()) {
                    return strTake;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strTake);
                sb.append("...");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append('[');
            sb2.append(obj.getClass().getSimpleName());
            sb2.append(']');
            return StringBuilderCache.release(sb2);
        }
        return obj.toString();
    }

    public static Map LIZIZ(Object obj) throws SecurityException {
        String strLIZ;
        Intrinsics.checkNotNullParameter(obj, "obj");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Field[] declaredFields = obj.getClass().getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "obj.javaClass.declaredFields");
        ArrayList arrayList = new ArrayList();
        int length = declaredFields.length;
        int i = 0;
        while (true) {
            boolean z = true;
            if (i >= length) {
                break;
            }
            Field it = declaredFields[i];
            Intrinsics.checkNotNullExpressionValue(it, "it");
            String name = it.getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.name");
            if (!StringsKt__StringsJVMKt.startsWith$default(name, "_$_", false, 2, null)) {
                String name2 = it.getName();
                Intrinsics.checkNotNullExpressionValue(name2, "it.name");
                if (!StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "$", false, 2, (Object) null)) {
                    z = false;
                }
            }
            if (!z) {
                arrayList.add(it);
            }
            i++;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Field field = (Field) it2.next();
            Intrinsics.checkNotNullExpressionValue(field, "field");
            field.setAccessible(true);
            try {
                strLIZ = LIZ(field.get(obj));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.rep2.bu.viewinfo.mo.ReplayViewNode", "keyAllPropertiesAsString", "java/lang/Exception", ProfileManager.VERSION);
                strLIZ = "N/A";
            }
            String name3 = field.getName();
            Intrinsics.checkNotNullExpressionValue(name3, "field.name");
            linkedHashMap.put(name3, strLIZ);
        }
        return linkedHashMap;
    }

    public ReplayViewNode(View view, int i) {
        int i2;
        C0XN9 c0xn9LIZ;
        String strJoinToString$default;
        Drawable foreground;
        Integer numPutIfAbsent;
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJJJIL = view;
        this.LJJJJ = i;
        LJJJJJ.getClass();
        ConcurrentHashMap<String, Integer> concurrentHashMap = LJJJJI;
        String name = view.getClass().getName();
        Integer numValueOf = concurrentHashMap.get(name);
        if (numValueOf == null && (numPutIfAbsent = concurrentHashMap.putIfAbsent(name, (numValueOf = Integer.valueOf(concurrentHashMap.size())))) != null) {
            numValueOf = numPutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(numValueOf, "typeMap.getOrPut(view.ja…ss.name) { typeMap.size }");
        this.LIZ = numValueOf.intValue();
        this.LIZIZ = view.getId();
        this.LIZJ = view.getVisibility();
        this.LIZLLL = view.getAlpha();
        this.LJ = view.getWidth();
        this.LJFF = view.getHeight();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            i2 = layoutParams.width;
        } else {
            i2 = -2;
        }
        this.LJI = i2;
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        this.LJII = layoutParams2 != null ? layoutParams2.height : -2;
        this.LJIIIIZZ = view.getX();
        this.LJIIIZ = view.getY();
        this.LJIIJ = view.getLeft();
        this.LJIIJJI = view.getTop();
        this.LJIIL = view.getRight();
        this.LJIILIIL = view.getBottom();
        int[] iArr = LJJJJIZL;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        this.LJIILJJIL = iArr[0];
        this.LJIILL = iArr[1];
        this.LJIILLIIL = view.getTranslationX();
        this.LJIIZILJ = view.getTranslationY();
        this.LJIJ = view.getTranslationZ();
        this.LJIJI = view.getScaleX();
        this.LJIJJ = view.getScaleY();
        this.LJIJJLI = view.getRotationX();
        this.LJIL = view.getRotationY();
        this.LJJ = view.getRotation();
        this.LJJI = view.getPivotX();
        this.LJJIFFI = view.getPivotY();
        this.LJJII = view.getScrollX();
        this.LJJIII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
        this.LJJIIJ = view.getPaddingLeft();
        this.LJJIIJZLJL = view.getPaddingTop();
        this.LJJIIZ = view.getPaddingRight();
        this.LJJIIZI = view.getPaddingBottom();
        this.LJJIJL = C0XNG.LIZJ(Boolean.valueOf(view.hasFocus()));
        this.LJJIJLIJ = C0XNG.LIZJ(Boolean.valueOf(view.isLayoutRequested()));
        this.LJJIL = C0XNG.LIZJ(Boolean.valueOf(view.isClickable()));
        Drawable background = view.getBackground();
        C0XN9 c0xn9LIZ2 = null;
        if (background != null) {
            c0xn9LIZ = C0XND.LIZ(background);
        } else {
            c0xn9LIZ = null;
        }
        this.LJJIZ = c0xn9LIZ;
        if (Build.VERSION.SDK_INT > 24 && (foreground = view.getForeground()) != null) {
            c0xn9LIZ2 = C0XND.LIZ(foreground);
        }
        this.LJJJ = c0xn9LIZ2;
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.rep2.bu.viewinfo.mo.ReplayViewNode", "<i", "java/lang/Exception", ProfileManager.VERSION);
            Function2<? super String, ? super Map<String, String>, Unit> function2 = ReplayContext.LIZJ;
            if (function2 != null) {
                function2.invoke("replay_error", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("error", e.toString())));
            }
        }
        if (ReplayContext.LJFF.LJI && view.getClass().isAnnotationPresent(ReplayReflectable.class)) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(((LinkedHashMap) LIZIZ(view)).entrySet(), "**", null, null, 0, null, (ReplayViewNode$customAttributes$1) new Function1<Map.Entry<? extends String, ? extends String>, CharSequence>() { // from class: com.bytedance.android.replay.business.viewinfo.model.ReplayViewNode$customAttributes$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<? extends String, ? extends String> entry) {
                    Map.Entry<? extends String, ? extends String> it = entry;
                    Intrinsics.checkNotNullParameter(it, "it");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(StringsKt__StringsJVMKt.replace$default(it.getKey(), "@", "", false, 4, (Object) null));
                    sb.append('=');
                    sb.append(StringsKt__StringsJVMKt.replace$default(it.getValue(), "@", "", false, 4, (Object) null));
                    return StringBuilderCache.release(sb);
                }
            }, 30, null);
        } else {
            strJoinToString$default = "";
        }
        this.LJJJI = strJoinToString$default;
        ViewGroup.LayoutParams layoutParams3 = this.LJJJIL.getLayoutParams();
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            this.LJJIJ = marginLayoutParams.leftMargin;
            this.LJJIJIIJI = marginLayoutParams.topMargin;
            this.LJJIJIIJIL = marginLayoutParams.rightMargin;
            this.LJJIJIL = marginLayoutParams.bottomMargin;
            return;
        }
        this.LJJIJ = 0;
        this.LJJIJIIJI = 0;
        this.LJJIJIIJIL = 0;
        this.LJJIJIL = 0;
    }
}
