package com.ss.android.ugc.aweme.c2page.common.c2_image.scheduler;

import X.C1BHJ;
import X.C2226908hE;
import X.InterfaceC1892800zFL;
import android.net.Uri;
import com.bytedance.android.ug.Log;
import com.bytedance.lighten.core.ImagePiplinePriority;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2ImageRequestScheduler {
    public final int LIZ;
    public final PriorityBlockingQueue<C1BHJ> LIZIZ = new PriorityBlockingQueue<>();
    public final CopyOnWriteArrayList<C1BHJ> LIZJ = new CopyOnWriteArrayList<>();

    public final synchronized void LIZJ() {
        CollectionsKt__MutableCollectionsKt.removeAll((List) this.LIZJ, (Function1) AFLambdaS405S0000000_46.get$arr$(77));
        while (this.LIZJ.size() < this.LIZ && (!this.LIZIZ.isEmpty())) {
            C1BHJ c1bhjPoll = this.LIZIZ.poll();
            if (c1bhjPoll != null) {
                LIZ(c1bhjPoll);
            } else {
                return;
            }
        }
    }

    public C2ImageRequestScheduler(int i) {
        this.LIZ = i;
    }

    public final synchronized void LIZIZ(C1BHJ c1bhj) {
        this.LIZJ.remove(c1bhj);
        LIZJ();
        if (this.LIZJ.isEmpty() && this.LIZIZ.isEmpty()) {
            Log.i("C2ImageRequestScheduler", "all task finish!");
        }
    }

    public final synchronized void LIZ(final C1BHJ c1bhj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeRequest: ");
        sb.append(c1bhj);
        Log.i("C2ImageRequestScheduler", StringBuilderCache.release(sb));
        UrlModel urlModel = c1bhj.a;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(urlModel.getUri(), urlModel.getUrlList()));
        lightenImageRequestBuilderLoad.callerId("c2_image_req_scheduler");
        lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.IMMEDIATE;
        lightenImageRequestBuilderLoad.LJJJJJ = new InterfaceC1892800zFL() { // from class: X.1BHK
            @Override // X.InterfaceC1892800zFL
            public final void onUltimateProducerReached(String str, String str2, boolean z) {
            }

            @Override // X.InterfaceC1892800zFL
            public final void onRequestCancellation(String str) {
                this.LIZIZ(c1bhj);
            }

            @Override // X.InterfaceC1892800zFL
            public final void onRequestSuccess(Uri uri, C1892360zEd c1892360zEd, String str, boolean z) {
                this.LIZIZ(c1bhj);
            }

            @Override // X.InterfaceC1892800zFL
            public final void onRequestFailure(Uri uri, C1892360zEd c1892360zEd, String str, Throwable th, boolean z) {
                this.LIZIZ(c1bhj);
            }

            @Override // X.InterfaceC1892800zFL
            public final void onRequestStart(Uri uri, C1892360zEd c1892360zEd, Object obj, String str, boolean z) {
                c1bhj.f = System.currentTimeMillis();
                this.LIZJ.add(c1bhj);
            }
        };
        if (!c1bhj.e && c1bhj.c) {
            lightenImageRequestBuilderLoad.loadBitmap();
        } else {
            lightenImageRequestBuilderLoad.LIZIZ();
        }
    }

    public final synchronized void LIZLLL(List<C1BHJ> tasks, Map<String, String> extra) {
        C1BHJ next;
        boolean z;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        Intrinsics.checkNotNullParameter(extra, "extra");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("submitAll ");
        sb.append(tasks.size());
        sb.append(" running ");
        sb.append(this.LIZJ.size());
        sb.append(", left: ");
        sb.append(this.LIZIZ.size());
        sb.append(", extra: ");
        sb.append(extra);
        Log.i("C2ImageRequestScheduler", StringBuilderCache.release(sb));
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = tasks.iterator();
        while (true) {
            String str = null;
            if (!it.hasNext()) {
                break;
            }
            Object next2 = it.next();
            C1BHJ c1bhj = (C1BHJ) next2;
            List<String> urlList = c1bhj.a.getUrlList();
            if (urlList != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            }
            if (StringExtKt.isNotNullOrEmpty(str) && FrescoHelper.isDownloaded(Uri.parse(str))) {
                z = true;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("has download, skip ");
                sb2.append(c1bhj);
                Log.i("C2ImageRequestScheduler", StringBuilderCache.release(sb2));
                if (c1bhj.c) {
                    UrlModel urlModel = c1bhj.a;
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(new C2226908hE(urlModel.getUri(), urlModel.getUrlList()));
                    lightenImageRequestBuilderLoad.callerId("c2_image_req_scheduler");
                    lightenImageRequestBuilderLoad.LJJIIJZLJL = ImagePiplinePriority.IMMEDIATE;
                    lightenImageRequestBuilderLoad.loadBitmap();
                }
            } else {
                z = false;
            }
            boolean zContains = this.LIZJ.contains(c1bhj);
            if (zContains) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("request is running, skip ");
                sb3.append(c1bhj);
                Log.i("C2ImageRequestScheduler", StringBuilderCache.release(sb3));
            }
            if (!z && !zContains) {
                arrayList.add(next2);
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("total skip ");
        sb4.append(tasks.size() - arrayList.size());
        Log.i("C2ImageRequestScheduler", StringBuilderCache.release(sb4));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C1BHJ c1bhj2 = (C1BHJ) it2.next();
            Iterator<C1BHJ> it3 = this.LIZIZ.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    if (Intrinsics.areEqual(next, c1bhj2)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1BHJ c1bhj3 = next;
            if (c1bhj3 != null) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("replace old ");
                sb5.append(c1bhj3);
                sb5.append(" with new ");
                sb5.append(c1bhj2);
                Log.i("C2ImageRequestScheduler", StringBuilderCache.release(sb5));
                this.LIZIZ.remove(c1bhj3);
            }
            this.LIZIZ.add(c1bhj2);
        }
        LIZJ();
    }
}
