package com.ss.android.ugc.aweme.draft.repository;

import X.AbstractC427230GiM;
import X.C0TW1;
import X.C0TWT;
import X.C0TWU;
import X.C426320Ggt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.DraftMonitorLog;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS38S0301000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public abstract class SimpleDraftSaveHandler extends AbstractC427230GiM {
    public abstract List<C0TW1> LJI(C426320Ggt<VideoPublishEditModel> c426320Ggt);

    @Override // X.InterfaceC426440Gh5
    public final Set<String> LIZIZ(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        HashSet hashSet = new HashSet();
        Iterator<T> it = LJI(params).iterator();
        while (it.hasNext()) {
            hashSet.addAll(((C0TW1) it.next()).LIZ());
        }
        return hashSet;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0Gm2] */
    @Override // X.InterfaceC426440Gh5
    public final void LJ(C426320Ggt<VideoPublishEditModel> params) {
        String str;
        Intrinsics.checkNotNullParameter(params, "params");
        ?? r5 = new Object() { // from class: X.0Gm2
            public final HashMap<String, String> LIZ = new HashMap<>();

            public final String LIZ(String str2, String str3, DraftResourceType resourceType, Function1<? super String, String> doCopyAction) {
                String strInvoke;
                Intrinsics.checkNotNullParameter(resourceType, "resourceType");
                Intrinsics.checkNotNullParameter(doCopyAction, "doCopyAction");
                if (str2 == null) {
                    return "";
                }
                HashMap<String, String> map = this.LIZ;
                if (!FileUtils.LIZJ(str2)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[FileRenameManager] case 1, ");
                    sb.append(str2);
                    sb.append(" -> ");
                    sb.append(str2);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb));
                    return str2;
                }
                File file = new File(str2);
                String canonicalPath = file.getCanonicalPath();
                Intrinsics.checkNotNullExpressionValue(canonicalPath, "getCanonicalPath(...)");
                if (map.containsKey(canonicalPath)) {
                    String str4 = map.get(canonicalPath);
                    if (str4 != null) {
                        String str5 = str4;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[FileRenameManager] case 2: ");
                        sb2.append(str2);
                        sb2.append(" -> ");
                        sb2.append(str5);
                        DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb2));
                        return str5;
                    }
                    "Required value was null.".toString();
                    throw new IllegalStateException("Required value was null.");
                }
                int i = 0;
                if (str3 != null && str3.length() != 0) {
                    strInvoke = doCopyAction.invoke(str3);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[FileRenameManager] case 3: ");
                    sb3.append(str2);
                    sb3.append(" -> ");
                    sb3.append(strInvoke);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb3));
                } else {
                    String name = file.getName();
                    String strRelease = name;
                    while (map.values().contains(strRelease)) {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append(i);
                        sb4.append('_');
                        sb4.append(name);
                        strRelease = StringBuilderCache.release(sb4);
                        i++;
                    }
                    Intrinsics.checkNotNull(strRelease);
                    strInvoke = doCopyAction.invoke(strRelease);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("[FileRenameManager] case 4/5: ");
                    sb5.append(str2);
                    sb5.append(" -> ");
                    sb5.append(strInvoke);
                    DraftMonitorLog.LIZIZ(StringBuilderCache.release(sb5));
                }
                map.put(canonicalPath, strInvoke);
                return strInvoke;
            }
        };
        for (C0TW1 c0tw1 : LJI(params)) {
            if (c0tw1 instanceof C0TWT) {
                C0TWT c0twt = (C0TWT) c0tw1;
                c0twt.LJI.invoke(r5.LIZ(c0twt.LIZJ, c0twt.LIZLLL, c0twt.LJ, new ALambdaS241S0300000_18(this, (SimpleDraftSaveHandler) params, (C426320Ggt<VideoPublishEditModel>) c0tw1, (C0TW1) 5)));
            } else if (c0tw1 instanceof C0TWU) {
                ArrayList arrayList = new ArrayList();
                C0TWU c0twu = (C0TWU) c0tw1;
                int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(c0twu.LIZJ);
                if (lastIndex >= 0) {
                    int i = 0;
                    while (true) {
                        String str2 = c0twu.LIZJ.get(i);
                        List<String> list = c0twu.LIZLLL;
                        if (list != null) {
                            str = list.get(i);
                        } else {
                            str = null;
                        }
                        arrayList.add(r5.LIZ(str2, str, c0twu.LJ, new ALambdaS38S0301000_18(this, (SimpleDraftSaveHandler) params, (C426320Ggt<VideoPublishEditModel>) c0tw1, (C0TW1) i, 0)));
                        if (i == lastIndex) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                c0twu.LJI.invoke(arrayList);
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}
