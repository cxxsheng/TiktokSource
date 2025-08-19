package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose;

import X.C0BMX;
import X.C0KKP;
import X.C0M6G;
import X.C0M6H;
import X.C0M6I;
import X.C0M6J;
import X.C0M6K;
import X.C0M6Y;
import X.C0M7I;
import X.C0M7P;
import X.C1388005Op;
import X.C1724530urw;
import X.C1728520uyN;
import X.C1738890vF6;
import X.C1744080vNT;
import X.C1854550yFe;
import X.C525180Kbx;
import X.C553460LgT;
import X.C566920M5f;
import Y.ASListenerS2S0200000_13;
import android.content.Context;
import android.database.Cursor;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.apm.trace.fps.FpsTracer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.im.abtest.IMAlbumSupportScrollTimeSetting;
import com.ss.android.ugc.aweme.im.abtest.IMMediaAlbumLargeFontExpKt;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumFpsExp;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.abtest.ImMediaDataSetting;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.event.IMEditMediaEvent;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.fastscroll.ImFastScrollRecyclerView;
import com.ss.android.ugc.aweme.im.camera.ImEditOutData;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.ImConversationParam;
import com.ss.android.ugc.aweme.im.sdk.media.choose.model.MediaChooseParameters;
import com.ss.android.ugc.aweme.im.sdk.widget.WrapGridLayoutManager;
import com.ss.android.ugc.aweme.im.service.model.ChangeMediaParam;
import com.ss.android.ugc.aweme.im.service.model.ImageUploadLogParams;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS158S0101000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class MixMediaChooseFragment2 extends AmeBaseFragment {
    public static final int s = ImMediaDataSetting.LIZIZ().LJIIIIZZ();
    public View e;
    public ViewStub f;
    public View g;
    public FragmentManager h;
    public C0M6H j;
    public Cursor l;

    /* renamed from: m, reason: collision with root package name */
    public C0M6Y f10533m;
    public MediaModel r;
    public Map<Integer, View> c = new LinkedHashMap();
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 460));
    public Mode k = Mode.ALL;
    public final String n = "im_album";
    public final Lazy o = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(245));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 459));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(221));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/business/mediaselectpage/choose/MixMediaChooseFragment2";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MixMediaChooseFragment2";
    }

    public final MediaChooseViewModel2 getViewModel() {
        return (MediaChooseViewModel2) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        EventBusWrapper.unregister(this);
        super.onDestroyView();
        MediaChooseViewModel2 viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.v.clear();
        }
        ((LinkedHashMap) this.c).clear();
    }

    public final void uV() {
        MediaChooseParameters mediaChooseParameters;
        ImConversationParam imConversationParam;
        String conversationId;
        MediaChooseViewModel2 viewModel;
        NextLiveData<List<MediaModel>> nextLiveDataUl1;
        List<MediaModel> value;
        List listLIZ;
        int i;
        MediaChooseViewModel2 viewModel2 = getViewModel();
        if (viewModel2 != null && (mediaChooseParameters = viewModel2.f) != null && (imConversationParam = mediaChooseParameters.getImConversationParam()) != null && (conversationId = imConversationParam.getConversationId()) != null && (viewModel = getViewModel()) != null && (nextLiveDataUl1 = viewModel.ul1()) != null && (value = nextLiveDataUl1.getValue()) != null && (listLIZ = C0M7P.LIZ(value)) != null && (!listLIZ.isEmpty())) {
            LinkScene linkScene = LinkScene.UPLOAD;
            C1744080vNT.LIZ(this, conversationId, linkScene);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(conversationId);
            sb.append("_edit");
            C1744080vNT.LJIIJ(this, StringBuilderCache.release(sb), linkScene);
            this.r = (MediaModel) CollectionsKt___CollectionsKt.first(listLIZ);
            FragmentActivity activity = getActivity();
            MediaModel mediaModel = this.r;
            if (listLIZ.size() == 1) {
                i = 1;
            } else {
                i = 2;
            }
            C0M7I.LIZIZ(activity, mediaModel, i, conversationId, "album_upload", (String) this.q.getValue());
        }
    }

    public final void vV() {
        Cursor cursorYl1;
        NextLiveData<List<MediaModel>> nextLiveDataUl1;
        List<MediaModel> value;
        MediaModel mediaModel;
        MediaChooseViewModel2 viewModel = getViewModel();
        MediaModel mediaModelClone = null;
        if (viewModel == null || (cursorYl1 = viewModel.yl1()) == null) {
            cursorYl1 = null;
        }
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        MediaChooseViewModel2 viewModel2 = getViewModel();
        Intrinsics.checkNotNull(viewModel2);
        MediaChooseViewModel2 viewModel3 = getViewModel();
        if (viewModel3 != null && (nextLiveDataUl1 = viewModel3.ul1()) != null && (value = nextLiveDataUl1.getValue()) != null && (mediaModel = (MediaModel) CollectionsKt___CollectionsKt.firstOrNull((List) value)) != null) {
            mediaModelClone = mediaModel.clone();
        }
        C0M7I.LIZLLL(activity, viewModel2, mediaModelClone, cursorYl1, "preview_btn_click", null, null, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void wV() {
        /*
            r4 = this;
            boolean r0 = r4.isDestroyed()
            if (r0 != 0) goto L3c
            boolean r0 = r4.isViewValid()
            if (r0 == 0) goto L3c
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.viewmodel.MediaChooseViewModel2 r1 = r4.getViewModel()
            if (r1 == 0) goto L1e
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode r0 = r4.k
            if (r0 != 0) goto L18
            com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode r0 = com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.Mode.ALL
        L18:
            java.util.List r3 = r1.rl1(r0)
            if (r3 != 0) goto L23
        L1e:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
        L23:
            int r2 = r3.size()
            kotlin.jvm.internal.ALambdaS158S0101000_13 r1 = new kotlin.jvm.internal.ALambdaS158S0101000_13
            r0 = 4
            r1.<init>(r4, r2, r0)
            com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt.runOnMain(r4, r1)
            X.0M6H r0 = r4.j
            if (r0 == 0) goto L3b
            X.0M6G r0 = r0.LIZ
            if (r0 == 0) goto L3b
            r0.LIZIZ(r3)
        L3b:
            return
        L3c:
            java.lang.String r0 = "!isViewValid"
            X.C566920M5f.LIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MixMediaChooseFragment2.wV():void");
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        NextLiveData<Boolean> nextLiveData;
        MediaChooseViewModel2 viewModel = getViewModel();
        if (viewModel != null && (nextLiveData = viewModel.q) != null) {
            nextLiveData.observe(this, new C1388005Op(new ALambdaS897S0100000_13(this, 433)));
        }
        super.onActivityCreated(bundle);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.c).get(Integer.valueOf(R.id.rou));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rou)) != null) {
                this.c.put(Integer.valueOf(R.id.rou), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onMediaEditEvent(IMEditMediaEvent event) {
        C0M6G c0m6g;
        Intrinsics.checkNotNullParameter(event, "event");
        MediaChooseViewModel2 viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.Dl1(event.getId(), event.getObj());
        }
        C0M6H c0m6h = this.j;
        if (c0m6h != null && (c0m6g = c0m6h.LIZ) != null) {
            c0m6g.notifyDataSetChanged();
        }
    }

    public final void zV(ImEditOutData imEditOutData) {
        C0M6H c0m6h;
        C0M6G c0m6g;
        MediaModel mediaModel;
        MediaChooseViewModel2 viewModel;
        if (imEditOutData == null) {
            return;
        }
        C1728520uyN.LIZ.getClass();
        C1728520uyN.LIZLLL(imEditOutData);
        ChangeMediaParam changeMediaParamLIZIZ = C1738890vF6.LIZIZ(imEditOutData);
        boolean zLJIIIZ = C0M7I.LJIIIZ(this.r, changeMediaParamLIZIZ);
        if (changeMediaParamLIZIZ != null && (mediaModel = this.r) != null && (viewModel = getViewModel()) != null) {
            viewModel.Dl1(mediaModel.getId(), changeMediaParamLIZIZ);
        }
        if (zLJIIIZ && (c0m6h = this.j) != null && (c0m6g = c0m6h.LIZ) != null) {
            c0m6g.notifyDataSetChanged();
        }
    }

    public final void xV(Cursor cursor) {
        int iLIZ;
        C0M6G c0m6g;
        this.l = cursor;
        if (!isDestroyed() && isViewValid()) {
            C553460LgT.LJFF = true;
            IMLog.LIZIZ("media_choose_boost", "有数据了");
            C0M6H c0m6h = this.j;
            if (c0m6h != null && (c0m6g = c0m6h.LIZ) != null) {
                c0m6g.LJFF(cursor);
            }
            Mode mode = this.k;
            if (mode != null && cursor != null) {
                Intrinsics.checkNotNull(mode);
                iLIZ = C0M6I.LIZ(cursor, mode);
            } else {
                iLIZ = 0;
            }
            NoticeSessionUtilsKt.runOnMain(this, new ALambdaS158S0101000_13(this, iLIZ, 4));
            return;
        }
        C566920M5f.LIZ("!isViewValid");
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIMBackToPreviewEvent(C0KKP event) {
        Object objCreateFailure;
        MediaChooseViewModel2 viewModel;
        MediaChooseParameters mediaChooseParameters;
        ImConversationParam imConversationParam;
        String conversationId;
        MediaChooseViewModel2 viewModel2;
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.mix14", "oimbactpre4e", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Intrinsics.areEqual(event.LIZJ, (String) this.q.getValue()) && (viewModel = getViewModel()) != null && (mediaChooseParameters = viewModel.f) != null && (imConversationParam = mediaChooseParameters.getImConversationParam()) != null && (conversationId = imConversationParam.getConversationId()) != null) {
            Cursor cursor = null;
            if (!Intrinsics.areEqual(conversationId, event.LIZ) || (viewModel2 = getViewModel()) == null || (activity = getActivity()) == null) {
                return;
            }
            Cursor cursorYl1 = viewModel2.yl1();
            if (cursorYl1 != null) {
                cursor = cursorYl1;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(conversationId);
            sb.append("_edit");
            String strRelease = StringBuilderCache.release(sb);
            LinkScene linkScene = LinkScene.UPLOAD;
            C1744080vNT.LJIIIZ(event, strRelease, linkScene);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(conversationId);
            sb2.append("_choose");
            C1744080vNT.LJIIJ(event, StringBuilderCache.release(sb2), linkScene);
            zV(event.LIZIZ);
            C0M7I.LIZLLL(activity, viewModel2, this.r, cursor, "edit_back", conversationId, null, null);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onIMBackToPreviewEvent error = ");
                sb3.append(thM1869exceptionOrNullimpl);
                IMLog.i("MixMediaChooseFragment2", StringBuilderCache.release(sb3));
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onIMSendDirectlyEvent(C0M6J event) {
        Object objCreateFailure;
        FragmentActivity activity;
        MediaChooseViewModel2 viewModel;
        ImConversationParam imConversationParam;
        Intrinsics.checkNotNullParameter(event, "event");
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.mix14", "oimsendir3e", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Intrinsics.areEqual(event.LIZLLL, (String) this.q.getValue()) || event.LIZJ || (activity = getActivity()) == null || (viewModel = getViewModel()) == null) {
            return;
        }
        MediaChooseParameters mediaChooseParameters = viewModel.f;
        String conversationId = null;
        if (mediaChooseParameters != null && (imConversationParam = mediaChooseParameters.getImConversationParam()) != null) {
            conversationId = imConversationParam.getConversationId();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(conversationId);
        sb.append("_edit");
        C1744080vNT.LJIIIZ(event, StringBuilderCache.release(sb), LinkScene.UPLOAD);
        zV(event.LIZIZ);
        List<MediaModel> value = viewModel.ul1().getValue();
        if (value != null && value.size() == 1) {
            C1744080vNT.LJI(event, CollectionsKt___CollectionsKt.first((List) value), LinkScene.UPLOAD);
            SessionInfo sessionInfoLJJIJ = C1854550yFe.LJJIJ(conversationId);
            String conversationId2 = sessionInfoLJJIJ.getConversationId();
            boolean z = viewModel.h;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Intrinsics.checkNotNull(sessionInfoLJJIJ);
            C1724530urw.LIZ(sessionInfoLJJIJ, linkedHashMap);
            C525180Kbx.LIZIZ(conversationId2, value, z, new ImageUploadLogParams("message_top_bar", "message_top_bar", null, null, null, linkedHashMap), false, null, null, null, null, 496);
            if (event.LIZIZ != null) {
                C0M7I.LJI(activity, value);
            }
            activity.finish();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onIMSendDirectlyEvent error = ");
                sb2.append(thM1869exceptionOrNullimpl);
                IMLog.i("MixMediaChooseFragment2", StringBuilderCache.release(sb2));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        RecyclerView.Adapter<RecyclerView.ViewHolder> adapterLIZ;
        Integer numValueOf;
        boolean zContains;
        MediaChooseParameters mediaChooseParameters;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        MediaChooseViewModel2 viewModel = getViewModel();
        if (viewModel != null) {
            ImFastScrollRecyclerView imFastScrollRecyclerView = (ImFastScrollRecyclerView) _$_findCachedViewById(R.id.rou);
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C0M6H c0m6h = new C0M6H(contextRequireContext, viewModel, imFastScrollRecyclerView);
            Mode mode = this.k;
            FragmentManager fragmentManager = this.h;
            C0M6G c0m6g = c0m6h.LIZ;
            if (c0m6g != null) {
                c0m6g.LJ(mode, fragmentManager);
            }
            this.j = c0m6h;
            C0M6G c0m6g2 = c0m6h.LIZ;
            if (c0m6g2 != null) {
                adapterLIZ = c0m6g2.LIZ();
            } else {
                adapterLIZ = null;
            }
            imFastScrollRecyclerView.setAdapter(adapterLIZ);
            FragmentActivity activity = getActivity();
            int i = s;
            imFastScrollRecyclerView.setLayoutManager(new WrapGridLayoutManager(activity, i));
            imFastScrollRecyclerView.addItemDecoration(new C0BMX(i, (int) UIUtils.dip2Px(getActivity(), 1.0f)));
            MediaChooseViewModel2 viewModel2 = getViewModel();
            if (viewModel2 != null && (mediaChooseParameters = viewModel2.f) != null) {
                numValueOf = Integer.valueOf(mediaChooseParameters.getScene());
            } else {
                numValueOf = null;
            }
            List list = (List) IMAlbumSupportScrollTimeSetting.LIZIZ.getValue();
            int iLIZ = 0;
            if (list != null) {
                zContains = CollectionsKt___CollectionsKt.contains(list, numValueOf);
            } else {
                zContains = false;
            }
            if (zContains) {
                IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_ALBUM;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initTimeScrollerView isSupport true, scene ");
                sb.append(numValueOf);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                ImFastScrollRecyclerView imFastScrollRecyclerView2 = (ImFastScrollRecyclerView) _$_findCachedViewById(R.id.rou);
                if (imFastScrollRecyclerView2 != null) {
                    imFastScrollRecyclerView2.setFastScrollEnabled(true);
                }
            }
            MediaChooseViewModel2 viewModel3 = getViewModel();
            if (viewModel3 != null && viewModel3.sl1()) {
                if (ImAlbumRefactorExp.LIZ()) {
                    MediaChooseViewModel2 viewModel4 = getViewModel();
                    if (viewModel4 != null) {
                        Mode mode2 = this.k;
                        if (mode2 == null) {
                            mode2 = Mode.ALL;
                        }
                        List<MediaModel> listRl1 = viewModel4.rl1(mode2);
                        if (listRl1 != null) {
                            iLIZ = listRl1.size();
                        }
                    }
                } else {
                    Cursor cursor = this.l;
                    if (cursor != null) {
                        Mode mode3 = this.k;
                        if (mode3 == null) {
                            mode3 = Mode.ALL;
                        }
                        iLIZ = C0M6I.LIZ(cursor, mode3);
                    }
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("initAddMediaBtn ");
                sb2.append(this.k);
                sb2.append(" mediaListCnt ");
                sb2.append(iLIZ);
                C566920M5f.LIZ(StringBuilderCache.release(sb2));
                NoticeSessionUtilsKt.runOnMain(this, new ALambdaS158S0101000_13(this, iLIZ, 4));
            }
            C0M6H c0m6h2 = this.j;
            if (c0m6h2 != null) {
                C0M6Y c0m6y = this.f10533m;
                C0M6G c0m6g3 = c0m6h2.LIZ;
                if (c0m6g3 != null) {
                    c0m6g3.LIZJ(c0m6y);
                }
            }
            if (((Boolean) ImAlbumFpsExp.LIZ.getValue()).booleanValue()) {
                C0M6K c0m6k = (C0M6K) this.o.getValue();
                FpsTracer fpsTracer = (FpsTracer) this.p.getValue();
                c0m6k.getClass();
                Intrinsics.checkNotNullParameter(fpsTracer, "fpsTracer");
                imFastScrollRecyclerView.addOnScrollListener(new ASListenerS2S0200000_13(fpsTracer, c0m6k, 0));
            }
        }
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        LayoutInflater layoutInflaterLIZJ;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null && (layoutInflaterLIZJ = IMMediaAlbumLargeFontExpKt.LIZJ(activity)) != null) {
            inflater = layoutInflaterLIZJ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1802, viewGroup, false);
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
