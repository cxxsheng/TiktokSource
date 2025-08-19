package com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation;

import X.AbstractC1071590dso;
import X.C08MU;
import X.C1071700dsz;
import X.C1071720dt1;
import X.C1165504aQ;
import X.InterfaceC1071710dt0;
import X.InterfaceC2206021BFl;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.ViewUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.creation.IPhotosCreationBarFactory;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.SingleClickChecker;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ViewExposeChecker;
import com.bytedance.ies.ugc.aweme.photos.widget.utils.LargeFontStyleHelper;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.ImageInsCreationInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class CreationBarPresenter extends AbstractC1071590dso implements C08MU, InterfaceC2206021BFl {
    public SmartImageView i;
    public DuxTextView j;
    public DuxTextView k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public DuxTextView f7748m;
    public View n;
    public ImageInsCreationInfo q;
    public List<? extends InterfaceC1071710dt0> r;
    public final OwnerViewModelLazy o = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS855S0100000_24(this, 57), null);
    public final boolean p = TiktokSkinHelper.isNightMode();
    public final SingleClickChecker s = new SingleClickChecker();

    /* renamed from: t, reason: collision with root package name */
    public final ViewExposeChecker f7749t = new ViewExposeChecker();

    @Override // X.InterfaceC2206021BFl
    public final View LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC2206021BFl
    public final float LJIIL() {
        return 0.0f;
    }

    @Override // X.InterfaceC2206021BFl
    public final void onHidden() {
    }

    @Override // X.InterfaceC2206021BFl
    public final void LJJIIZI() {
        LJJJJ("graphic_minidetail_publish_guide_show");
    }

    @Override // X.InterfaceC2206021BFl
    public final View LJI() {
        View view = this.n;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationBar");
            return null;
        }
        return view;
    }

    @Override // X.InterfaceC2206021BFl
    public final Object LJIIZILJ() {
        return LJJJI().getAid();
    }

    @Override // X.InterfaceC2206021BFl
    public final String getGroupId() {
        return String.valueOf(LJJJ().hashCode());
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        SingleClickChecker singleClickChecker = this.s;
        Iterator<View> it = singleClickChecker.LIZ.iterator();
        while (it.hasNext()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(it.next(), null);
        }
        singleClickChecker.LIZ.clear();
        singleClickChecker.LIZIZ();
        this.f7749t.cancel();
        List<? extends InterfaceC1071710dt0> list = this.r;
        if (list != null) {
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1071710dt0) it2.next()).onUnbind();
            }
        }
        this.r = null;
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        Context context = getContext();
        View viewLJJIFFI = LJJIFFI();
        Intrinsics.checkNotNull(viewLJJIFFI, "null cannot be cast to non-null type android.view.ViewGroup");
        View.inflate(context, R.layout.__res_0x7f0d27e4, (ViewGroup) viewLJJIFFI);
        this.s.LIZJ(this);
        this.n = LJJII(R.id.ffa);
        this.i = (SmartImageView) LJJII(R.id.tbp);
        this.j = (DuxTextView) LJJII(R.id.tb3);
        this.k = (DuxTextView) LJJII(R.id.tb0);
        this.l = (DuxImageView) LJJII(R.id.tbo);
        this.f7748m = (DuxTextView) LJJII(R.id.tb1);
        SmartImageView smartImageView = this.i;
        DuxTextView duxTextView = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            smartImageView = null;
        }
        int iLJIILIIL = LargeFontStyleHelper.Attr.LJIILIIL(getContext());
        Intrinsics.checkNotNullParameter(smartImageView, "<this>");
        ViewUtilsKt.LJIIJJI(iLJIILIIL, iLJIILIIL, smartImageView);
        DuxTextView duxTextView2 = this.j;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            duxTextView2 = null;
        }
        ViewUtilsKt.LJIIIZ(duxTextView2, Integer.valueOf(LargeFontStyleHelper.Attr.LJIILL(getContext())));
        DuxTextView duxTextView3 = this.k;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
            duxTextView3 = null;
        }
        ViewUtilsKt.LJIIIZ(duxTextView3, Integer.valueOf(LargeFontStyleHelper.Attr.LJIILJJIL(getContext())));
        DuxTextView duxTextView4 = this.f7748m;
        if (duxTextView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvJump");
        } else {
            duxTextView = duxTextView4;
        }
        ViewUtilsKt.LJIIIZ(duxTextView, Integer.valueOf(LargeFontStyleHelper.Attr.LJIILJJIL(getContext())));
        View viewLJJIII = LJJIII(R.id.tbq);
        if (viewLJJIII != null) {
            int iLJIIL = LargeFontStyleHelper.Attr.LJIIL(getContext());
            ViewUtilsKt.LJIIJJI(iLJIIL, iLJIIL, viewLJJIII);
        }
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        UrlModel urlModel;
        ImageInsCreationInfo imageInsCreationInfo = LJJIZ().LIZ.imageInsCreationInfo;
        if (imageInsCreationInfo == null) {
            return;
        }
        this.q = imageInsCreationInfo;
        SmartImageView smartImageView = this.i;
        ArrayList arrayList = null;
        if (smartImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivIcon");
            smartImageView = null;
        }
        if (this.p) {
            urlModel = imageInsCreationInfo.darkIcon;
        } else {
            urlModel = imageInsCreationInfo.icon;
        }
        FrescoHelper.LIZJ(smartImageView, urlModel);
        DuxTextView duxTextView = this.j;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            duxTextView = null;
        }
        duxTextView.setText(imageInsCreationInfo.title);
        DuxTextView duxTextView2 = this.k;
        if (duxTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDesc");
            duxTextView2 = null;
        }
        duxTextView2.setText(imageInsCreationInfo.subTitle);
        DuxImageView duxImageView = this.l;
        if (duxImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivDivider");
            duxImageView = null;
        }
        ViewExtentionKt.LIZIZ(duxImageView, StringExtKt.isNotNullOrEmpty(imageInsCreationInfo.subTitle));
        DuxTextView duxTextView3 = this.f7748m;
        if (duxTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvJump");
            duxTextView3 = null;
        }
        duxTextView3.setText(imageInsCreationInfo.button);
        SingleClickChecker singleClickChecker = this.s;
        View[] viewArr = new View[1];
        View view = this.n;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creationBar");
            view = null;
        }
        viewArr[0] = view;
        singleClickChecker.LIZ(viewArr);
        this.f7749t.LIZ(this);
        ((LargeScreenPageVM) this.o.getValue()).e.LIZLLL(getOwner(), new C1165504aQ(new ALambdaS497S0200000_24(this, imageInsCreationInfo, 1)));
        IPhotosCreationBarFactory.LIZ.getClass();
        Set<IPhotosCreationBarFactory> value = IPhotosCreationBarFactory.Companion.LIZIZ.getValue();
        if (value != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : value) {
                if (((IPhotosCreationBarFactory) obj).LIZ(imageInsCreationInfo, LJJIJIL())) {
                    arrayList2.add(obj);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C1071720dt1 c1071720dt1LIZIZ = ((IPhotosCreationBarFactory) it.next()).LIZIZ();
                if (c1071720dt1LIZIZ != null) {
                    arrayList.add(c1071720dt1LIZIZ);
                }
            }
        }
        this.r = arrayList;
        if (arrayList != null) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                ((InterfaceC1071710dt0) it2.next()).LIZ(new C1071700dsz(imageInsCreationInfo, LJJIJIL(), LJJJI(), getOwner()));
            }
        }
    }

    public final void LJJJJ(String str) {
        Object objCreateFailure;
        Map mapEmptyMap;
        Aweme awemeLJJJI = LJJJI();
        ImageInsCreationInfo imageInsCreationInfo = this.q;
        if (imageInsCreationInfo == null) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIJL().getEventType());
        eventMapBuilderNewBuilder.appendParam("author_id", awemeLJJJI.getAuthorUid());
        eventMapBuilderNewBuilder.appendParam("group_id", awemeLJJJI.getAid());
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeLJJJI.getAwemeType());
        String str2 = imageInsCreationInfo.logInfo;
        if (str2 == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        } else {
            try {
                objCreateFailure = BtmExtKt.toMap(new JSONObject(str2));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.car.ph.ext12.cre2.cre18", "jstrtma", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Map mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = mapEmptyMap2;
            }
            mapEmptyMap = (Map) objCreateFailure;
        }
        for (Map.Entry entry : mapEmptyMap.entrySet()) {
            eventMapBuilderNewBuilder.appendParam((String) entry.getKey(), entry.getValue());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation.CreationBarPresenter", "com.bytedance.ies.ugc.aweme.photos.detail.flow.card.photos.extras.creation.CreationBarPresenter", "startMob", "(Ljava/lang/String;)V", "0");
    }

    @Override // X.C08MU
    public final void onClick(View view) {
        ImageInsCreationInfo imageInsCreationInfo;
        String strLIZIZ;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "view");
        List<? extends InterfaceC1071710dt0> list = this.r;
        if (list != null) {
            Iterator<? extends InterfaceC1071710dt0> it = list.iterator();
            while (it.hasNext()) {
                strLIZIZ = it.next().LIZIZ();
                if (strLIZIZ != null) {
                    break;
                }
            }
            imageInsCreationInfo = this.q;
            if (imageInsCreationInfo != null || (strLIZIZ = imageInsCreationInfo.schema) == null) {
                return;
            }
        } else {
            imageInsCreationInfo = this.q;
            if (imageInsCreationInfo != null) {
                return;
            } else {
                return;
            }
        }
        if (strLIZIZ.length() != 0) {
            try {
                String eventType = LJJIJL().getEventType();
                if (eventType == null) {
                    eventType = "";
                }
                SmartRouter.buildRoute(getContext(), StringsKt__StringsJVMKt.replace$default(strLIZIZ, "ins_default", eventType, false, 4, (Object) null)).open();
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.ph.de.flo.car.ph.ext12.cre2.cre18", "ocl", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("open shoot activity field:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                EnsureManager.ensureNotReachHere(StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("open shoot activity field:");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                CrashlyticsWrapper.log(StringBuilderCache.release(sb2));
            }
            LJJJJ("graphic_minidetail_publish_guide_click");
        }
    }
}
