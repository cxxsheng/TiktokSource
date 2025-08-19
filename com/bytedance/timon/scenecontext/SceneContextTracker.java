package com.bytedance.timon.scenecontext;

import X.C1254720ieB;
import X.C1254820ieL;
import X.InterfaceC1242700iKn;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.api.SceneInfoNode;
import com.bytedance.timon.scenecontext.util.SceneContextUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.async.stack.transmitter.TransmitDataHolder;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SceneContextTracker {
    public static final SceneContextTracker LIZJ = new SceneContextTracker();
    public static final List<? extends InterfaceC1242700iKn> LIZ = CollectionsKt__CollectionsKt.emptyList();
    public static final Set<String> LIZIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"onTouchEvent", "onInterceptTouchEvent", "dispatchTouchEvent", "dispatchKeyEvent"});

    public static String LIZ(Object obj) {
        if (obj instanceof Class) {
            String name = ((Class) obj).getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "thisOrClass.name");
            return name;
        }
        String name2 = obj.getClass().getName();
        Intrinsics.checkExpressionValueIsNotNull(name2, "thisOrClass.javaClass.name");
        return name2;
    }

    public static SceneInfoNode LIZIZ(View view) {
        SceneInfoNode sceneInfoNode = null;
        if (view == null) {
            return null;
        }
        Object tag = view.getTag(R.id._0j__res_0x7f0aad05);
        if (!(tag instanceof SceneInfoNode)) {
            tag = null;
        }
        SceneInfoNode sceneInfoNode2 = (SceneInfoNode) tag;
        if (sceneInfoNode2 == null) {
            SceneContextUtil sceneContextUtil = SceneContextUtil.INSTANCE;
            View viewLIZ = C1254820ieL.LIZ(view);
            sceneContextUtil.getClass();
            if (viewLIZ != null) {
                while (true) {
                    Object tag2 = viewLIZ.getTag(R.id._0j__res_0x7f0aad05);
                    if (!(tag2 instanceof SceneInfoNode)) {
                        tag2 = null;
                    }
                    SceneInfoNode sceneInfoNode3 = (SceneInfoNode) tag2;
                    if (sceneInfoNode3 != null) {
                        sceneInfoNode = sceneInfoNode3;
                        break;
                    }
                    viewLIZ = C1254820ieL.LIZ(viewLIZ);
                    if (viewLIZ == null) {
                        break;
                    }
                }
            }
            view.setTag(R.id._0j__res_0x7f0aad05, sceneInfoNode);
            return sceneInfoNode;
        }
        return sceneInfoNode2;
    }

    @JvmStatic
    public static final void pop(boolean z) {
        AsyncContext currentContext;
        Object data;
        if (C1254720ieB.LIZIZ && C1254720ieB.LIZIZ && z) {
            if (C1254720ieB.LIZLLL && (currentContext = TransmitDataHolder.getCurrentContext()) != null && (data = currentContext.getData("scene_info")) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pop: ");
                sb.append(data);
                StringBuilderCache.release(sb);
            }
            TransmitDataHolder.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0140  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean push(java.lang.Object r11, java.lang.String r12, java.lang.String r13) {
        /*
            Method dump skipped, instructions count: 601
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon.scenecontext.SceneContextTracker.push(java.lang.Object, java.lang.String, java.lang.String):boolean");
    }
}
