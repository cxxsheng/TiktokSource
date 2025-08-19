package com.ss.android.ugc.aweme.commerce.sdk.feed.video;

import X.AbstractC1023460cdB;
import X.C1029530cmy;
import X.C1029540cmz;
import X.C1030610coi;
import X.C1030640col;
import X.C1030680cop;
import Y.AConsumerS111S0100000_24;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.ALambdaS94S0110000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommerceInnerVideoListModel extends AbstractC1023460cdB<Aweme, C1030640col> {
    public final C1030610coi a;
    public final Lazy b;
    public final C1030680cop<String> c;
    public int d;
    public final int e;
    public int f;
    public List<? extends Aweme> g;
    public boolean h;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        return ((C1030640col) this.mData).LIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return ((C1030640col) this.mData).LIZ;
    }

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.length == 1) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIZILJ(false);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [T, X.0col] */
    public CommerceInnerVideoListModel(C1030610coi request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.a = request;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(244));
        this.c = new C1030680cop<>();
        this.mData = new C1030640col();
        this.d = 1;
        this.e = 5;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(X.C1030630cok r4) {
        /*
            r3 = this;
            r0 = 0
            r3.h = r0
            r3.mIsLoading = r0
            T r0 = r3.mData
            X.0col r0 = (X.C1030640col) r0
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            r2 = 0
            if (r4 == 0) goto L46
            java.util.List r1 = r4.LIZIZ()
            X.0con r0 = r4.LIZ()
            if (r0 == 0) goto L47
            java.lang.String r0 = r0.LIZ()
        L21:
            java.util.List r1 = r3.LJIIJJI(r0, r1)
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L4a
            java.util.List<X.0Fwf> r0 = r3.mNotifyListeners
            if (r0 == 0) goto L49
            java.util.Iterator r1 = r0.iterator()
        L36:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L49
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            r0.onFailed(r2)
            goto L36
        L46:
            r1 = r2
        L47:
            r0 = r2
            goto L21
        L49:
            return
        L4a:
            T r0 = r3.mData
            X.0col r0 = (X.C1030640col) r0
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1)
            java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r3.g
            if (r1 == 0) goto L66
            T r0 = r3.mData
            X.0col r0 = (X.C1030640col) r0
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1)
            r3.g = r2
        L66:
            java.util.List<X.0Fwf> r0 = r3.mNotifyListeners
            if (r0 == 0) goto L7e
            java.util.Iterator r1 = r0.iterator()
        L6e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L7e
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            r0.onSuccess()
            goto L6e
        L7e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.video.CommerceInnerVideoListModel.LJIILL(X.0cok):void");
    }

    public final void LJIIZILJ(boolean z) {
        if (this.h) {
            return;
        }
        this.h = true;
        CommerceInnerVideoApi commerceInnerVideoApi = (CommerceInnerVideoApi) this.b.getValue();
        C1030610coi c1030610coi = this.a;
        commerceInnerVideoApi.getFeedVideo(c1030610coi.LIZ, c1030610coi.LIZIZ, c1030610coi.LIZJ, CollectionsKt___CollectionsKt.joinToString$default(this.c.snapshot().keySet(), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null), this.a.LJ, this.d, this.e, this.f).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS111S0100000_24(new ALambdaS94S0110000_24(this, z, 5), 27), new AConsumerS111S0100000_24(new ALambdaS94S0110000_24(this, z, 6), 27));
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.d = 1;
        this.f = 0;
        this.g = null;
        CommerceInnerVideoApi commerceInnerVideoApi = (CommerceInnerVideoApi) this.b.getValue();
        C1030610coi c1030610coi = this.a;
        commerceInnerVideoApi.getMainVideo(c1030610coi.LIZ, c1030610coi.LIZIZ, c1030610coi.LIZJ, c1030610coi.LJ).observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 355), 27), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 356), 27));
        LJIIZILJ(true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final List LJIIJJI(String str, List list) {
        boolean z;
        String strLIZ;
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C1029530cmy c1029530cmy = (C1029530cmy) obj;
            Aweme awemeLIZ = c1029530cmy.LIZ();
            String strLIZJ = c1029530cmy.LIZJ();
            if (strLIZJ != null) {
                C1030680cop<String> c1030680cop = this.c;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1029530cmy.LJ());
                sb.append('_');
                sb.append(strLIZJ);
                c1030680cop.put(StringBuilderCache.release(sb), C1030680cop.LIZ);
            }
            if (awemeLIZ != null) {
                awemeLIZ.mallVideoLiveCardData = c1029530cmy;
            }
            if (awemeLIZ != null) {
                awemeLIZ.setRequestId(str);
                String str2 = awemeLIZ.recommendInfo;
                if (str2 != null && str2.length() != 0) {
                    z = false;
                } else {
                    z = true;
                }
                if (z) {
                    C1029540cmz c1029540cmzLIZIZ = c1029530cmy.LIZIZ();
                    String strLIZ2 = null;
                    if (c1029540cmzLIZIZ != null) {
                        strLIZ = c1029540cmzLIZIZ.LIZ();
                    } else {
                        strLIZ = null;
                    }
                    if (StringExtKt.isNotNullOrEmpty(strLIZ)) {
                        Object obj2 = Boolean.FALSE;
                        try {
                            Object obj3 = ExperimentEntityUtiilKt.setting("ec_inner_video_feed_recommend_info_switch", Boolean.class, obj2, Setting.INSTANCE.isSticky());
                            if (obj3 == null) {
                                Intrinsics.throwNpe();
                            }
                            obj2 = obj3;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.f.vi.vid110", "isinnviexrec2iena", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (((Boolean) obj2).booleanValue()) {
                            C1029540cmz c1029540cmzLIZIZ2 = c1029530cmy.LIZIZ();
                            if (c1029540cmzLIZIZ2 != null) {
                                strLIZ2 = c1029540cmzLIZIZ2.LIZ();
                            }
                            awemeLIZ.recommendInfo = strLIZ2;
                        }
                    }
                }
                AwemeService.LJIJI().LLIIIZ(awemeLIZ);
                IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(awemeLIZ.getAid());
                sb2.append("30308");
                iRequestIdServiceLJ.LIZJ(i + ((ArrayList) ((C1030640col) this.mData).LIZIZ).size(), StringBuilderCache.release(sb2), str);
                arrayList.add(awemeLIZ);
            }
            i = i2;
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(boolean r4, X.C1030620coj r5) {
        /*
            r3 = this;
            r0 = 0
            r3.h = r0
            r3.mIsLoading = r0
            if (r5 == 0) goto L1f
            X.0com r0 = r5.LIZJ()
            if (r0 == 0) goto L1f
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L1f
            int r1 = r0.intValue()
            int r0 = r3.d
            int r0 = r0 + 1
            r3.d = r0
            r3.f = r1
        L1f:
            r2 = 0
            if (r5 == 0) goto L57
            java.util.List r1 = r5.LIZIZ()
            X.0con r0 = r5.LIZ()
            if (r0 == 0) goto L58
            java.lang.String r0 = r0.LIZ()
        L30:
            java.util.List r1 = r3.LJIIJJI(r0, r1)
            r0 = r1
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L5b
            if (r4 != 0) goto L5a
            java.util.List<X.0Fwf> r0 = r3.mNotifyListeners
            if (r0 == 0) goto L5a
            java.util.Iterator r1 = r0.iterator()
        L47:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            r0.onFailed(r2)
            goto L47
        L57:
            r1 = r2
        L58:
            r0 = r2
            goto L30
        L5a:
            return
        L5b:
            if (r4 == 0) goto L93
            T r0 = r3.mData
            X.0col r0 = (X.C1030640col) r0
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L90
            T r0 = r3.mData
            X.0col r0 = (X.C1030640col) r0
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1)
            java.util.List<X.0Fwf> r0 = r3.mNotifyListeners
            if (r0 == 0) goto L92
            java.util.Iterator r1 = r0.iterator()
        L80:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            r0.onSuccess()
            goto L80
        L90:
            r3.g = r1
        L92:
            return
        L93:
            T r0 = r3.mData
            X.0col r0 = (X.C1030640col) r0
            java.util.List<com.ss.android.ugc.aweme.feed.model.Aweme> r0 = r0.LIZIZ
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r1)
            java.util.List<X.0Fwf> r0 = r3.mNotifyListeners
            if (r0 == 0) goto Lb6
            java.util.Iterator r1 = r0.iterator()
        La6:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r0 = r1.next()
            X.0Fwf r0 = (X.InterfaceC410620Fwf) r0
            r0.onSuccess()
            goto La6
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.feed.video.CommerceInnerVideoListModel.LJIILIIL(boolean, X.0coj):void");
    }
}
