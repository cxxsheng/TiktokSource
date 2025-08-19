package com.ss.android.ugc.aweme.im.business.chat.msgcell;

import O.O;
import X.C1727080uw3;
import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStore;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.lang.reflect.Field;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class InjectionViewModelKt {
    public static final Field LIZ;
    public static final String LIZIZ;

    static {
        Field declaredField;
        try {
            declaredField = ViewModelStore.class.getDeclaredField("map");
            declaredField.setAccessible(true);
        } catch (NoSuchFieldException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.InjectionViewModelKt", "<clinit>", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
            declaredField = ViewModelStore.class.getDeclaredField("mMap");
            declaredField.setAccessible(true);
        }
        LIZ = declaredField;
        LIZIZ = O.C("androidx.lifecycle.ViewModelProvider.DefaultKey:", C1727080uw3.class.getCanonicalName());
    }

    public static final <T> T LIZJ(RecyclerView.ViewHolder viewHolder, String key) {
        Intrinsics.checkNotNullParameter(viewHolder, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Context context = viewHolder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return (T) LIZIZ(context, key);
    }

    public static final <T> T LIZIZ(Context context, String key) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        StringBuilder sb = new StringBuilder();
        int[] iArr = {0};
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start find ");
        sb2.append(key);
        sb2.append(": ");
        sb.append(StringBuilderCache.release(sb2));
        if (context instanceof FragmentActivity) {
            List<Fragment> fragments = ((FragmentActivity) context).getSupportFragmentManager().getFragments();
            Intrinsics.checkNotNullExpressionValue(fragments, "getFragments(...)");
            List<Fragment> listReversed = CollectionsKt___CollectionsKt.reversed(fragments);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("context is FragmentActivity with ");
            sb3.append(listReversed.size());
            sb3.append(' ');
            sb.append(StringBuilderCache.release(sb3));
            for (Fragment fragment : listReversed) {
                Intrinsics.checkNotNull(fragment);
                T t2 = (T) LIZ(fragment, key, sb, 0, iArr);
                if (t2 != null) {
                    return t2;
                }
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("injection not find, counter = ");
        sb4.append(iArr[0]);
        sb4.append(", info: ");
        sb4.append((Object) sb);
        IMLog.LIZJ(StringBuilderCache.release(sb4));
        NoticeSessionUtilsKt.LIZJ("_injectNullable", AFLambdaS332S0000000_34.get$arr$(370), true);
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZ(androidx.fragment.app.Fragment r4, java.lang.String r5, java.lang.StringBuilder r6, int r7, int[] r8) {
        /*
            r1 = 0
            r0 = r8[r1]
            int r0 = r0 + 1
            r8[r1] = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "find "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = " in "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " with depth = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ": "
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.append(r0)
            boolean r0 = r4.isAdded()
            r3 = 0
            if (r0 == 0) goto Lcb
            boolean r0 = r4.isVisible()
            if (r0 == 0) goto Lcb
            boolean r0 = r4 instanceof X.InterfaceC1727170uwC
            java.lang.String r2 = "key"
            if (r0 == 0) goto L5f
            r0 = r4
            X.0uwC r0 = (X.InterfaceC1727170uwC) r0
            X.0uw3 r0 = r0.GR()
            r0.getClass()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.a
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r5)
        L57:
            if (r1 == 0) goto L99
            java.lang.String r0 = "find it "
            r6.append(r0)
            return r1
        L5f:
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.business.chat.root.RipsChatRoomFragment
            if (r0 != 0) goto L67
            boolean r0 = r4 instanceof com.ss.android.ugc.aweme.im.business.sharemergepage.ShareMergeFragment
            if (r0 == 0) goto L99
        L67:
            java.lang.reflect.Field r1 = com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt.LIZ
            androidx.lifecycle.ViewModelStore r0 = r4.getViewModelStore()
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L99
            boolean r0 = r1 instanceof java.util.Map
            if (r0 != 0) goto L78
            r1 = r3
        L78:
            java.util.Map r1 = (java.util.Map) r1
            if (r1 == 0) goto L99
            java.lang.String r0 = com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt.LIZIZ
            java.lang.Object r1 = r1.get(r0)
            if (r1 == 0) goto L99
            boolean r0 = r1 instanceof X.C1727080uw3
            if (r0 != 0) goto L89
            r1 = r3
        L89:
            X.0uw3 r1 = (X.C1727080uw3) r1
            if (r1 == 0) goto L99
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r2)
            java.util.Map<java.lang.String, java.lang.Object> r0 = r1.a
            java.util.LinkedHashMap r0 = (java.util.LinkedHashMap) r0
            java.lang.Object r1 = r0.get(r5)
            goto L57
        L99:
            java.lang.String r0 = "not found -> "
            r6.append(r0)
            androidx.fragment.app.FragmentManager r0 = r4.getChildFragmentManager()
            java.util.List r1 = r0.getFragments()
            java.lang.String r0 = "getFragments(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.List r0 = kotlin.collections.CollectionsKt.reversed(r1)
            java.util.Iterator r2 = r0.iterator()
        Lb3:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Lcb
            java.lang.Object r1 = r2.next()
            androidx.fragment.app.Fragment r1 = (androidx.fragment.app.Fragment) r1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r0 = r7 + 1
            java.lang.Object r0 = LIZ(r1, r5, r6, r0, r8)
            if (r0 == 0) goto Lb3
            return r0
        Lcb:
            java.lang.String r0 = "finish find "
            r6.append(r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt.LIZ(androidx.fragment.app.Fragment, java.lang.String, java.lang.StringBuilder, int, int[]):java.lang.Object");
    }
}
