package com.ss.android.ugc.aweme.comment.presenter;

import X.AbstractC1046550dEQ;
import X.C1041530d6K;
import X.C1044620dBJ;
import X.C1048150dH0;
import X.C1049830dJi;
import X.C1050820dLJ;
import X.C1051250dM0;
import X.C1052230dNa;
import X.C1054260dQr;
import X.C21327918Ru;
import X.C2244551CmQ;
import X.InterfaceC1049770dJc;
import Y.ACallableS411S0100000_24;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.comment.api.CommentApi;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentEvaluateData;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.model.ImageModel;
import com.ss.android.ugc.aweme.comment.model.PublishEvaluateResponse;
import com.ss.android.ugc.aweme.comment.monitor.CommentPublishSliException;
import com.ss.android.ugc.aweme.comment.param.CommentPublishParameters;
import com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentTrack;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploaderListener;
import com.ss.bduploader.BDVideoInfo;
import com.ss.bduploader.BDVideoUploaderListener;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes18.dex */
public final class CommentPublishPresenter extends C2244551CmQ<C1049830dJi, InterfaceC1049770dJc> {
    public C1054260dQr a;
    public CommentPublishParameters b;
    public int e;
    public Comment f;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(159));
    public final Lazy d = LazyKt__LazyJVMKt.lazy((CommentPublishPresenter$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter$handler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "CommentPublishPresenter$handler$2_invoke");
            return transmitHandler;
        }
    });
    public final Map<String, Comment> g = new HashMap();

    public CommentPublishPresenter() {
        bindModel(new AbstractC1046550dEQ<CommentResponse>() { // from class: X.0dJi
            @Override // X.AbstractC1046550dEQ
            public final /* bridge */ /* synthetic */ void LJIIJJI(CommentResponse commentResponse) {
            }

            @Override // X.C0G80
            public final boolean checkParams(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (params.length == 1) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC1046550dEQ, X.C0G80
            public final boolean sendRequest(Object... params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!super.sendRequest(Arrays.copyOf(params, params.length))) {
                    return false;
                }
                C1008460cEz.LIZIZ().LIZ(this.mHandler, new ACallableS411S0100000_24(params, 6), 0);
                return true;
            }
        });
    }

    @Override // X.C2244551CmQ
    public final void showLoading() {
        super.showLoading();
        C1052230dNa.LIZJ("publish onStart");
        if (C1044620dBJ.LJJIJIIJIL(this.f) || this.mView == 0) {
            return;
        }
        CommentPublishParameters commentPublishParameters = this.b;
        Intrinsics.checkNotNull(commentPublishParameters);
        if (commentPublishParameters.p) {
            K k = this.mView;
            Intrinsics.checkNotNull(k);
            ((InterfaceC1049770dJc) k).JA0(this.g);
        } else {
            K k2 = this.mView;
            if (k2 == 0) {
                return;
            }
            Intrinsics.checkNotNull(k2);
            ((InterfaceC1049770dJc) k2).Sg0(this.f);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x0189  */
    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSuccess() {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter.onSuccess():void");
    }

    public final void o8(long j) {
        if (this.b == null) {
            return;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        CommentPublishParameters commentPublishParameters = this.b;
        Intrinsics.checkNotNull(commentPublishParameters);
        Aweme awemeById = iAwemeServiceLJIJI.getAwemeById(commentPublishParameters.LIZ());
        if (awemeById != null && awemeById.getStatistics() != null && this.mView != 0) {
            AwemeStatistics statistics = awemeById.getStatistics();
            Intrinsics.checkNotNull(statistics);
            long commentCount = statistics.getCommentCount() + j;
            if (commentCount > 0) {
                C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
                C1048150dH0.LJFF(C1050820dLJ.LIZ(awemeById), Long.valueOf(commentCount));
            }
            K k = this.mView;
            Intrinsics.checkNotNull(k);
            ((InterfaceC1049770dJc) k).o8(j);
        }
    }

    @Override // X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onFailed(Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish onFailed: ");
        sb.append(e.getMessage());
        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
        C1054260dQr c1054260dQr = this.a;
        if (c1054260dQr != null) {
            c1054260dQr.LJJ = System.currentTimeMillis();
        }
        CommentPublishParameters commentPublishParameters = this.b;
        Intrinsics.checkNotNull(commentPublishParameters);
        if (commentPublishParameters.p) {
            K k = this.mView;
            Intrinsics.checkNotNull(k);
            ((InterfaceC1049770dJc) k).By0(e, this.g);
        } else {
            K k2 = this.mView;
            if (k2 == 0) {
                return;
            }
            Intrinsics.checkNotNull(k2);
            ((InterfaceC1049770dJc) k2).XZ(this.f, e);
        }
    }

    public final boolean LJJJJLI(final CommentPublishParameters commentPublishParameters) {
        List<ImageModel> list;
        boolean z;
        Observable<PublishEvaluateResponse> observableSubscribeOn;
        Observable<PublishEvaluateResponse> observableObserveOn;
        CommentRoot<?> commentRoot = commentPublishParameters.w;
        InputContent inputContent = commentPublishParameters.y;
        if (inputContent != null) {
            list = inputContent.LJFF;
        } else {
            list = null;
        }
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (C1041530d6K.LIZ(commentRoot, !z)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(System.currentTimeMillis());
            sb.append(UUID.randomUUID());
            commentPublishParameters.f9002t = StringBuilderCache.release(sb);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) this.c.getValue();
            String str = commentPublishParameters.g;
            if (str == null) {
                str = "";
            }
            concurrentHashMap.put(str, new CommentEvaluateData(null, null, null, 0, null, 31));
            Observable<PublishEvaluateResponse> observableLJI = CommentApi.LJI(commentPublishParameters, C1051250dM0.LIZIZ() ? 1 : 0);
            if (observableLJI != null && (observableSubscribeOn = observableLJI.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                observableObserveOn.subscribe(new Observer<PublishEvaluateResponse>() { // from class: X.0dGm
                    @Override // io.reactivex.Observer
                    public final void onComplete() {
                    }

                    @Override // io.reactivex.Observer
                    public final void onError(Throwable e) {
                        Intrinsics.checkNotNullParameter(e, "e");
                    }

                    @Override // io.reactivex.Observer
                    public final void onSubscribe(Disposable d) {
                        Intrinsics.checkNotNullParameter(d, "d");
                    }

                    @Override // io.reactivex.Observer
                    public final void onNext(PublishEvaluateResponse publishEvaluateResponse) {
                        PublishEvaluateResponse t2 = publishEvaluateResponse;
                        Intrinsics.checkNotNullParameter(t2, "t");
                        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) this.c.getValue();
                        String str2 = commentPublishParameters.g;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        CommentEvaluateData commentEvaluateData = (CommentEvaluateData) concurrentHashMap2.get(str2);
                        if (commentEvaluateData != null) {
                            if (commentEvaluateData.LIZIZ() != null) {
                                commentEvaluateData.LJFF(Integer.valueOf(t2.LJJLIIIJLLLLLLLZ()));
                                commentEvaluateData.LJIIIIZZ(t2.LJJLIIJ());
                                commentEvaluateData.LJIIIZ(t2.LJJLJ());
                                commentEvaluateData.LJII(t2.getCreateAwemeConfig());
                                InterfaceC1049770dJc interfaceC1049770dJc = (InterfaceC1049770dJc) this.mView;
                                if (interfaceC1049770dJc != null) {
                                    interfaceC1049770dJc.Zd1(commentEvaluateData);
                                    return;
                                }
                                return;
                            }
                            if (commentEvaluateData == null) {
                                return;
                            }
                            ConcurrentHashMap concurrentHashMap3 = (ConcurrentHashMap) this.c.getValue();
                            String str4 = commentPublishParameters.g;
                            if (str4 != null) {
                                str3 = str4;
                            }
                            concurrentHashMap3.put(str3, new CommentEvaluateData(null, Integer.valueOf(t2.LJJLIIIJLLLLLLLZ()), t2.LJJLIIJ(), t2.LJJLJ(), t2.getCreateAwemeConfig(), 1));
                        }
                    }
                });
            }
        }
        return super.sendRequest(commentPublishParameters);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    @Override // X.C2244551CmQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean sendRequest(java.lang.Object... r7) {
        /*
            r6 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "Presenter#sendRequest"
            X.C1052230dNa.LIZJ(r0)
            int r1 = r7.length
            java.lang.String r3 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.BaseCommentPublishParameters"
            java.lang.String r2 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.CommentPublishParameters"
            r5 = 0
            r0 = 1
            if (r1 != r0) goto L59
            r1 = r7[r5]
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.comment.param.CommentPublishParameters
            if (r0 == 0) goto L5b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r1 = (com.ss.android.ugc.aweme.comment.param.CommentPublishParameters) r1
            boolean r0 = r1.p
            if (r0 == 0) goto L5b
            r0 = r7[r5]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            X.0dJg r0 = (X.AbstractC1049810dJg) r0
            java.util.Map<java.lang.String, java.lang.String> r0 = r0.h
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r4 = r0.iterator()
        L33:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r4.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r3 = r0.getKey()
            java.lang.Object r1 = r0.getValue()
            java.lang.String r1 = (java.lang.String) r1
            X.0dFP r0 = X.C1047160dFP.LIZ
            com.ss.android.ugc.aweme.comment.model.Comment r1 = r0.getFakeComment(r1)
            if (r1 == 0) goto L33
            java.util.Map<java.lang.String, com.ss.android.ugc.aweme.comment.model.Comment> r0 = r6.g
            java.util.HashMap r0 = (java.util.HashMap) r0
            r0.put(r3, r1)
            goto L33
        L59:
            if (r1 != r0) goto Lb0
        L5b:
            r1 = r7[r5]
            boolean r0 = r1 instanceof X.AbstractC1049810dJg
            if (r0 == 0) goto Lb0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r2)
            com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r1 = (com.ss.android.ugc.aweme.comment.param.CommentPublishParameters) r1
            r6.b = r1
            X.0dFP r1 = X.C1047160dFP.LIZ
            r0 = r7[r5]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            X.0dJg r0 = (X.AbstractC1049810dJg) r0
            java.lang.String r0 = r0.g
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r1.getFakeComment(r0)
            if (r0 == 0) goto L7b
            r6.f = r0
        L7b:
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            r0 = r7[r5]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r3)
            X.0dJg r0 = (X.AbstractC1049810dJg) r0
            java.lang.String r0 = r0.LIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.getAwemeById(r0)
            com.ss.android.ugc.aweme.comment.root.CommentRoot r1 = X.C1050820dLJ.LIZ(r0)
            java.lang.String r0 = ""
            boolean r0 = com.ss.android.ugc.aweme.comment.settings.CommentControlUtil.LIZIZ(r1, r0)
            if (r0 != 0) goto L9b
            return r5
        L9b:
            com.ss.android.ugc.aweme.comment.model.Comment r0 = r6.f
            boolean r0 = X.C1044620dBJ.LJJIJIIJIL(r0)
            if (r0 == 0) goto Lb0
            X.0dQr r1 = r6.a
            r0 = r7[r5]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r0 = (com.ss.android.ugc.aweme.comment.param.CommentPublishParameters) r0
            r6.LJJJJZ(r1, r0)
            return r5
        Lb0:
            r0 = r7[r5]
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0, r2)
            com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r0 = (com.ss.android.ugc.aweme.comment.param.CommentPublishParameters) r0
            boolean r0 = r6.LJJJJLI(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter.sendRequest(java.lang.Object[]):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLL(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r9) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 490
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter.LJJJJLL(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:261:0x038b A[Catch: NumberFormatException -> 0x03af, TryCatch #0 {NumberFormatException -> 0x03af, blocks: (B:230:0x0324, B:232:0x032a, B:234:0x0334, B:236:0x0338, B:237:0x0341, B:239:0x0345, B:240:0x034e, B:242:0x0352, B:244:0x0356, B:245:0x035a, B:246:0x035d, B:248:0x0361, B:251:0x036d, B:261:0x038b, B:262:0x0393, B:252:0x0372, B:255:0x037a, B:257:0x0380, B:259:0x0387, B:263:0x0397, B:265:0x039b, B:267:0x039f, B:269:0x03a3, B:270:0x03ab), top: B:282:0x0324 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x016d A[PHI: r0
      0x016d: PHI (r0v115 java.util.List<java.lang.String>) = 
      (r0v102 java.util.List<java.lang.String>)
      (r0v104 java.util.List<java.lang.String>)
      (r0v121 java.util.List<java.lang.String>)
     binds: [B:88:0x016b, B:77:0x014f, B:66:0x0133] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.comment.model.Comment LJJJJL(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters r21) {
        /*
            Method dump skipped, instructions count: 1018
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.presenter.CommentPublishPresenter.LJJJJL(com.ss.android.ugc.aweme.comment.param.CommentPublishParameters):com.ss.android.ugc.aweme.comment.model.Comment");
    }

    /* JADX WARN: Type inference failed for: r5v1, types: [X.0dRE] */
    /* JADX WARN: Type inference failed for: r5v2, types: [X.0dRD] */
    public final void LJJJJZ(final C1054260dQr c1054260dQr, final CommentPublishParameters commentPublishParameters) {
        InputContent inputContent;
        if (commentPublishParameters != null && (inputContent = commentPublishParameters.y) != null) {
            final List<ImageModel> list = inputContent.LJFF;
            int i = 0;
            if (list != null && !list.isEmpty()) {
                if (c1054260dQr != null) {
                    c1054260dQr.LJIIL = list.size();
                }
                final Ref.IntRef intRef = new Ref.IntRef();
                final Ref.IntRef intRef2 = new Ref.IntRef();
                final ArrayList arrayList = new ArrayList();
                boolean z = false;
                for (ImageModel imageModel : list) {
                    int i2 = i + 1;
                    intRef2.element++;
                    if (imageModel.getLiveVideo() != null) {
                        intRef2.element++;
                        arrayList.add(Integer.valueOf(i));
                        z = true;
                    }
                    i = i2;
                }
                if (CommentFeatureSettingsForCommentTrack.LIZ() && z && c1054260dQr != null) {
                    c1054260dQr.LJIIJJI = "live_photo";
                }
                final int size = list.size();
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = true;
                C21327918Ru.LJI(c1054260dQr, list, new BDImageXUploaderListener() { // from class: X.0dRE
                    @Override // com.ss.bduploader.BDImageXUploaderListener
                    public final int imageXUploadCheckNetState(int i3, int i4) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BDImageXUploadListener#imageXUploadCheckNetState: errorCode=");
                        sb.append(i3);
                        sb.append(", tryCount=");
                        sb.append(i4);
                        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                        this.getClass();
                        return NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) ? 1 : 0;
                    }

                    @Override // com.ss.bduploader.BDImageXUploaderListener
                    public final void onLog(int i3, int i4, String info) {
                        Intrinsics.checkNotNullParameter(info, "info");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BDImageXUploadListener#onLog: what=");
                        sb.append(i3);
                        sb.append(", code=");
                        sb.append(i4);
                        sb.append(", info=");
                        sb.append(info);
                        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                    }

                    @Override // com.ss.bduploader.BDImageXUploaderListener
                    public final void onNotify(int i3, long j, BDImageXInfo bDImageXInfo) {
                        int imageProgress;
                        String fakeId;
                        Long lValueOf;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BDImageXUploadListener#onNotify: what=");
                        sb.append(i3);
                        sb.append(", parameter=");
                        sb.append(j);
                        sb.append(", info=");
                        sb.append(bDImageXInfo);
                        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                        if (i3 != 0) {
                            int iIntValue = 0;
                            if (i3 != 1) {
                                if (i3 != 6) {
                                    if (i3 == 7) {
                                        Ref.BooleanRef booleanRef2 = booleanRef;
                                        if (booleanRef2.element) {
                                            booleanRef2.element = false;
                                            C1054260dQr c1054260dQr2 = c1054260dQr;
                                            if (c1054260dQr2 != null) {
                                                c1054260dQr2.LJIILIIL = "upload";
                                            }
                                            CommentPublishPresenter commentPublishPresenter = this;
                                            InterfaceC1049770dJc interfaceC1049770dJc = (InterfaceC1049770dJc) commentPublishPresenter.mView;
                                            if (interfaceC1049770dJc != null) {
                                                Comment comment = commentPublishPresenter.f;
                                                Intrinsics.checkNotNull(comment);
                                                interfaceC1049770dJc.LLJJLIIIJLLLLLLLZ(-1, comment.getFakeId());
                                            }
                                            this.onFailed(new CommentPublishSliException("ClientUploadFailed", j));
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("upload fail errorCode: ");
                                            String str = null;
                                            if (bDImageXInfo != null) {
                                                lValueOf = Long.valueOf(bDImageXInfo.mErrorCode);
                                            } else {
                                                lValueOf = null;
                                            }
                                            sb2.append(lValueOf);
                                            sb2.append(" errorMsg: ");
                                            if (bDImageXInfo != null) {
                                                str = bDImageXInfo.mErrorMsg;
                                            }
                                            sb2.append(str);
                                            C1053000dOp.LJFF(StringBuilderCache.release(sb2));
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                if (!booleanRef.element) {
                                    return;
                                }
                                if (bDImageXInfo != null) {
                                    int i4 = bDImageXInfo.mFileIndex;
                                    List<ImageModel> list2 = list;
                                    Ref.IntRef intRef3 = intRef;
                                    ImageModel imageModel2 = list2.get(i4);
                                    imageModel2.setUri(bDImageXInfo.mImageTosKey);
                                    imageModel2.setImageProgress(100);
                                    intRef3.element++;
                                }
                                if (size <= 1) {
                                    return;
                                }
                                CommentPublishPresenter commentPublishPresenter2 = this;
                                InterfaceC1049770dJc interfaceC1049770dJc2 = (InterfaceC1049770dJc) commentPublishPresenter2.mView;
                                if (interfaceC1049770dJc2 == null) {
                                    return;
                                }
                                Comment comment2 = commentPublishPresenter2.f;
                                if (comment2 == null || (fakeId = comment2.getFakeId()) == null) {
                                    fakeId = "";
                                }
                                interfaceC1049770dJc2.LLJJLIIIJLLLLLLLZ((intRef.element * 100) / intRef2.element, fakeId);
                                return;
                            }
                            if (size != 1) {
                                return;
                            }
                            list.get(0).setImageProgress((int) j);
                            if (list.get(0).getLiveProgress() == null) {
                                imageProgress = list.get(0).getImageProgress();
                            } else {
                                int imageProgress2 = list.get(0).getImageProgress();
                                Integer liveProgress = list.get(0).getLiveProgress();
                                if (liveProgress != null) {
                                    iIntValue = liveProgress.intValue();
                                }
                                imageProgress = (imageProgress2 + iIntValue) / 2;
                            }
                            CommentPublishPresenter commentPublishPresenter3 = this;
                            InterfaceC1049770dJc interfaceC1049770dJc3 = (InterfaceC1049770dJc) commentPublishPresenter3.mView;
                            if (interfaceC1049770dJc3 == null) {
                                return;
                            }
                            Comment comment3 = commentPublishPresenter3.f;
                            Intrinsics.checkNotNull(comment3);
                            interfaceC1049770dJc3.LLJJLIIIJLLLLLLLZ(imageProgress, comment3.getFakeId());
                            return;
                        }
                        if (!booleanRef.element) {
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("BDImageXUploadListener#Image#MsgIsComplete: successCount=");
                        sb3.append(intRef.element);
                        sb3.append(", totalFileCount=");
                        sb3.append(intRef2.element);
                        C1052230dNa.LIZJ(StringBuilderCache.release(sb3));
                        if (intRef.element != intRef2.element) {
                            return;
                        }
                        C1054260dQr c1054260dQr3 = c1054260dQr;
                        if (c1054260dQr3 != null) {
                            c1054260dQr3.LJIJJLI = System.currentTimeMillis();
                        }
                        C1054260dQr c1054260dQr4 = c1054260dQr;
                        if (c1054260dQr4 != null) {
                            c1054260dQr4.LJIL = System.currentTimeMillis();
                        }
                        this.LJJJJLI(commentPublishParameters);
                    }
                }, z, new BDVideoUploaderListener() { // from class: X.0dRD
                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final String getStringFromExtern(int i3) {
                        return null;
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onLog(int i3, int i4, String str) {
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onUploadVideoStage(int i3, long j) {
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final int videoUploadCheckNetState(int i3, int i4) {
                        this.getClass();
                        return NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext()) ? 1 : 0;
                    }

                    @Override // com.ss.bduploader.BDVideoUploaderListener
                    public final void onNotify(int i3, long j, BDVideoInfo bDVideoInfo) {
                        Long lValueOf;
                        String fakeId;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("BDVideoUploaderListener#onNotify: what=");
                        sb.append(i3);
                        sb.append(", parameter=");
                        sb.append(j);
                        sb.append(", info=");
                        sb.append(bDVideoInfo);
                        C1052230dNa.LIZJ(StringBuilderCache.release(sb));
                        if (i3 != 0) {
                            if (i3 != 1) {
                                switch (i3) {
                                    case 8:
                                        if (booleanRef.element) {
                                            if (bDVideoInfo != null) {
                                                long j2 = bDVideoInfo.mFileIndex;
                                                ArrayList<Integer> arrayList2 = arrayList;
                                                List<ImageModel> list2 = list;
                                                Ref.IntRef intRef3 = intRef;
                                                Integer num = (Integer) CollectionsKt___CollectionsKt.getOrNull(arrayList2, (int) j2);
                                                if (num != null) {
                                                    ImageModel imageModel2 = (ImageModel) CollectionsKt___CollectionsKt.getOrNull(list2, num.intValue());
                                                    if (imageModel2 != null) {
                                                        UrlModel liveVideo = imageModel2.getLiveVideo();
                                                        if (liveVideo != null) {
                                                            liveVideo.setUri(bDVideoInfo.mVideoId);
                                                        }
                                                        imageModel2.setLiveProgress(100);
                                                    }
                                                    intRef3.element++;
                                                }
                                            }
                                            if (size > 1) {
                                                CommentPublishPresenter commentPublishPresenter = this;
                                                InterfaceC1049770dJc interfaceC1049770dJc = (InterfaceC1049770dJc) commentPublishPresenter.mView;
                                                if (interfaceC1049770dJc != null) {
                                                    Comment comment = commentPublishPresenter.f;
                                                    if (comment == null || (fakeId = comment.getFakeId()) == null) {
                                                        fakeId = "";
                                                    }
                                                    interfaceC1049770dJc.LLJJLIIIJLLLLLLLZ((intRef.element * 100) / intRef2.element, fakeId);
                                                    break;
                                                }
                                            }
                                        }
                                        break;
                                    case 9:
                                        Ref.BooleanRef booleanRef2 = booleanRef;
                                        if (booleanRef2.element) {
                                            booleanRef2.element = false;
                                            C1054260dQr c1054260dQr2 = c1054260dQr;
                                            if (c1054260dQr2 != null) {
                                                c1054260dQr2.LJIILIIL = "upload";
                                            }
                                            CommentPublishPresenter commentPublishPresenter2 = this;
                                            InterfaceC1049770dJc interfaceC1049770dJc2 = (InterfaceC1049770dJc) commentPublishPresenter2.mView;
                                            if (interfaceC1049770dJc2 != null) {
                                                Comment comment2 = commentPublishPresenter2.f;
                                                Intrinsics.checkNotNull(comment2);
                                                interfaceC1049770dJc2.LLJJLIIIJLLLLLLLZ(-1, comment2.getFakeId());
                                            }
                                            this.onFailed(new CommentPublishSliException("ClientUploadFailed", j));
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("upload fail errorCode: ");
                                            String str = null;
                                            if (bDVideoInfo != null) {
                                                lValueOf = Long.valueOf(bDVideoInfo.mErrorCode);
                                            } else {
                                                lValueOf = null;
                                            }
                                            sb2.append(lValueOf);
                                            sb2.append(" errorMsg: ");
                                            if (bDVideoInfo != null) {
                                                str = bDVideoInfo.mErrorMsg;
                                            }
                                            sb2.append(str);
                                            C1053000dOp.LJFF(StringBuilderCache.release(sb2));
                                            break;
                                        }
                                        break;
                                }
                                return;
                            }
                            if (size != 1) {
                                return;
                            }
                            int i4 = (int) j;
                            list.get(0).setLiveProgress(Integer.valueOf(i4));
                            int imageProgress = (i4 + list.get(0).getImageProgress()) / 2;
                            CommentPublishPresenter commentPublishPresenter3 = this;
                            InterfaceC1049770dJc interfaceC1049770dJc3 = (InterfaceC1049770dJc) commentPublishPresenter3.mView;
                            if (interfaceC1049770dJc3 == null) {
                                return;
                            }
                            Comment comment3 = commentPublishPresenter3.f;
                            Intrinsics.checkNotNull(comment3);
                            interfaceC1049770dJc3.LLJJLIIIJLLLLLLLZ(imageProgress, comment3.getFakeId());
                            return;
                        }
                        if (!booleanRef.element) {
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("BDImageXUploadListener#Video#MsgIsComplete: successCount=");
                        sb3.append(intRef.element);
                        sb3.append(", totalFileCount=");
                        sb3.append(intRef2.element);
                        C1052230dNa.LIZJ(StringBuilderCache.release(sb3));
                        if (intRef.element != intRef2.element) {
                            return;
                        }
                        C1054260dQr c1054260dQr3 = c1054260dQr;
                        if (c1054260dQr3 != null) {
                            c1054260dQr3.LJIJJLI = System.currentTimeMillis();
                        }
                        C1054260dQr c1054260dQr4 = c1054260dQr;
                        if (c1054260dQr4 != null) {
                            c1054260dQr4.LJIL = System.currentTimeMillis();
                        }
                        this.LJJJJLI(commentPublishParameters);
                    }
                });
            }
        }
    }
}
