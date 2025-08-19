package com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items;

import X.C02MX;
import X.C050K;
import X.C0BQW;
import X.C0T53;
import X.C0T7W;
import X.C0TA2;
import X.C0TA9;
import X.C0TAB;
import X.C0TAC;
import X.C0TAI;
import X.C0TBR;
import X.C0TDI;
import X.C1386500m4j;
import X.C287540B8r;
import X.C368501Om;
import X.C404060Fm5;
import X.C545560LLb;
import X.C694510R5y;
import X.C718210Rzc;
import X.C745260T5d;
import X.C747000TBv;
import X.C747710TEo;
import X.C747720TEp;
import X.C747730TEq;
import X.C747740TEr;
import X.C747750TEs;
import X.C747760TEt;
import X.C831970Wdc;
import Y.AObjectS288S0100000_18;
import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.publish.settings.PublishSettingName;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.DisplayPosition;
import com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem;
import com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.NonNullMutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.ui.common.utils.PublishLayoutViewIds;
import com.ss.android.ugc.aweme.shortvideo.videosync.data.api.VideoSyncApi;
import com.ss.android.ugc.aweme.shortvideo.videosync.data.model.VideoSyncData;
import com.ss.android.ugc.aweme.shortvideo.videosync.ui.SelectedAppRecyclerViewAdapter;
import com.ss.android.ugc.aweme.shortvideo.videosync.utils.VideoSyncEventHelper;
import com.ss.android.ugc.aweme.views.InterceptTouchConstraintLayout;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.ugc.aweme.creative.PublishVideoSyncAppModel;
import com.ss.ugc.aweme.creative.PublishVideoSyncModel;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS0S0701000_18;
import kotlin.jvm.internal.ALambdaS163S0101000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoSyncSettingItemV2 extends BasePublishSettingItem<C0TAB> implements C0TAB {
    public static final /* synthetic */ int LJIJJLI = 0;
    public final C747710TEo LJIIJJI;
    public final NonNullMutableLiveData<C747730TEq> LJIIL;
    public final SelectedAppRecyclerViewAdapter LJIILIIL;
    public final C747750TEs LJIILJJIL;
    public final VideoSyncSettingItemV2 LJIILL;
    public final C745260T5d LJIILLIIL;
    public final C0TA9 LJIIZILJ;
    public final C0TAI LJIJ;
    public final MutableLiveData<Boolean> LJIJI;
    public final MutableLiveData<Integer> LJIJJ;

    @Override // X.C0TAB
    public final MutableLiveData<Integer> LIZ() {
        return this.LJIJJ;
    }

    @Override // X.C0TAB
    public final MutableLiveData LJIIJ() {
        return this.LJIJI;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA2 LJIIZILJ() {
        return this.LJIILL;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TA9 LJIJ() {
        return this.LJIIZILJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final C0TAI LJIJI() {
        return this.LJIJ;
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final SettingUseDataMonitor LJIJJ() {
        return this.LJIILLIIL;
    }

    public final boolean LJJIII() {
        List<C747720TEp> limitAppGroups;
        if (!this.LJIIL.LIZ().LIZJ.getEnableNewVideoSync() || !C0T7W.LIZ(C718210Rzc.LIZ(this.LIZ)) || (limitAppGroups = this.LJIIL.LIZ().LIZJ.getLimitAppGroups()) == null || !(!limitAppGroups.isEmpty())) {
            return false;
        }
        return true;
    }

    @Override // X.C0TAB
    public final void LIZIZ(boolean z) {
        if (z) {
            LJJIFFI();
        } else {
            if (!LJJIII()) {
                return;
            }
            LJJII();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0T5d] */
    public VideoSyncSettingItemV2(C0TDI params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = new C747710TEo();
        this.LJIIL = new NonNullMutableLiveData<>(AFLambdaS316S0000000_18.get$arr$(471));
        this.LJIILIIL = new SelectedAppRecyclerViewAdapter(CollectionsKt__CollectionsKt.emptyList());
        this.LJIILJJIL = new C747750TEs();
        this.LJIILL = this;
        this.LJIILLIIL = new SettingUseDataMonitor() { // from class: X.0T5d
            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final boolean LIZIZ() {
                return true;
            }

            @Override // com.ss.android.ugc.aweme.publish.settingsmanager.monitor.SettingUseDataMonitor
            public final Pair<Boolean, String> LIZ() {
                return TuplesKt.to(Boolean.TRUE, null);
            }
        };
        this.LJIIZILJ = new C0TA9(PublishSettingName.VIDEO_SYNC_V2, C0TBR.LIZLLL);
        this.LJIJ = new C0TAI();
        this.LJIJI = new MutableLiveData<>(Boolean.valueOf(((Boolean) VideoSyncV1V2Mutex.LIZ.getValue()).booleanValue()));
        this.LJIJJ = new MutableLiveData<>();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v9, types: [java.lang.Object] */
    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final void LJJ(LogicComponent pageLifecycleOwner) {
        ?? next;
        C0TA2 c0ta2;
        Intrinsics.checkNotNullParameter(pageLifecycleOwner, "pageLifecycleOwner");
        PublishVideoSyncModel publishVideoSyncModel = this.LIZ.getPublishModel().getPublishVideoSyncModel();
        if (publishVideoSyncModel != null) {
            VideoSyncData.Companion.getClass();
            boolean enableNewVideoSync = publishVideoSyncModel.getEnableNewVideoSync();
            List<PublishVideoSyncAppModel> limitAppGroups = publishVideoSyncModel.getLimitAppGroups();
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(limitAppGroups, 10));
            for (PublishVideoSyncAppModel publishVideoSyncAppModel : limitAppGroups) {
                arrayList.add(new C747720TEp(publishVideoSyncAppModel.getName(), publishVideoSyncAppModel.getIcon(), CollectionsKt___CollectionsKt.toList(publishVideoSyncAppModel.getClientKeys()), MapsKt__MapsKt.toMap(publishVideoSyncAppModel.getOldVersionField()), publishVideoSyncAppModel.getSelected(), publishVideoSyncAppModel.getTagName()));
            }
            VideoSyncData videoSyncData = new VideoSyncData(enableNewVideoSync, CollectionsKt___CollectionsKt.toList(arrayList), publishVideoSyncModel.getTipMessage(), CollectionsKt___CollectionsKt.toList(publishVideoSyncModel.getOldVersionKeysNeedRemove()), publishVideoSyncModel.getRememberChoice(), publishVideoSyncModel.getSyncHintText(), publishVideoSyncModel.getSyncAuthText(), publishVideoSyncModel.getSyncAuthTitle(), null, 256, null);
            C545560LLb c545560LLb = C545560LLb.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hit cache: ");
            sb.append(videoSyncData);
            c545560LLb.LJIIJJI("VideoSyncSettingItemV2", StringBuilderCache.release(sb));
            NonNullMutableLiveData<C747730TEq> nonNullMutableLiveData = this.LJIIL;
            nonNullMutableLiveData.LIZJ(C747730TEq.LIZ(nonNullMutableLiveData.LIZ(), false, false, videoSyncData, 3));
            VideoSyncEventHelper.LIZLLL(this.LIZ, videoSyncData);
        } else {
            C545560LLb.LIZJ.LJIIJJI("VideoSyncSettingItemV2", "do not hit cache");
            final C747710TEo c747710TEo = this.LJIIJJI;
            final ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(this, 365);
            final AFLambdaS375S0000000_18 onError = AFLambdaS375S0000000_18.get$arr$(149);
            c747710TEo.getClass();
            Intrinsics.checkNotNullParameter(onError, "onError");
            c747710TEo.LIZJ.getLimitAppGroups().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C02MX>() { // from class: X.02MW
                @Override // io.reactivex.Observer
                public final void onComplete() {
                }

                @Override // io.reactivex.Observer
                public final void onSubscribe(Disposable d) {
                    Intrinsics.checkNotNullParameter(d, "d");
                }

                @Override // io.reactivex.Observer
                public final void onError(Throwable e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    String message = e.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    VideoSyncData videoSyncData2 = c747710TEo.LIZIZ;
                    if (videoSyncData2 != null) {
                        aLambdaS902S0100000_18.invoke(videoSyncData2);
                    } else {
                        onError.invoke(message);
                    }
                }

                @Override // io.reactivex.Observer
                public final void onNext(C02MX c02mx) {
                    C02MX response = c02mx;
                    Intrinsics.checkNotNullParameter(response, "response");
                    if (response.LIZ() != null && response.LIZIZ() == 0) {
                        aLambdaS902S0100000_18.invoke(response.LIZ());
                        c747710TEo.LIZ(response.LIZ());
                        return;
                    }
                    String strLIZJ = response.LIZJ();
                    if (strLIZJ == null) {
                        strLIZJ = "";
                    }
                    VideoSyncData videoSyncData2 = c747710TEo.LIZIZ;
                    if (videoSyncData2 != null) {
                        aLambdaS902S0100000_18.invoke(videoSyncData2);
                    } else {
                        onError.invoke(strLIZJ);
                    }
                }
            });
        }
        this.LJIJJ.observe(pageLifecycleOwner, new C050K(new ALambdaS902S0100000_18(this, 366)));
        C747000TBv c747000TBv = this.LIZJ;
        synchronized (c747000TBv) {
            C0TAC c0tac = null;
            if (c747000TBv.LIZ) {
                Object obj = ((HashMap) c747000TBv.LIZJ).get(C0TAC.class);
                if (!(obj instanceof C0TAC)) {
                    obj = null;
                }
                C0TAC c0tac2 = (C0TAC) obj;
                if (c0tac2 == null) {
                    Iterator it = c747000TBv.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (((BasePublishSettingItem) next).LJIIZILJ() instanceof C0TAC) {
                                break;
                            }
                        } else {
                            next = 0;
                            break;
                        }
                    }
                    if (next instanceof C0TAC) {
                        c0tac = next;
                    }
                    c0tac2 = c0tac;
                    Map<Class<?>, C0TA2> map = c747000TBv.LIZJ;
                    if (c0tac2 == null) {
                        c0ta2 = C747000TBv.LIZLLL;
                    } else {
                        c0ta2 = c0tac2;
                    }
                    ((HashMap) map).put(C0TAC.class, c0ta2);
                    if (c0tac2 != null) {
                    }
                }
                C694510R5y c694510R5yLIZJ = c0tac2.LIZJ();
                if (c694510R5yLIZJ != null) {
                    c694510R5yLIZJ.observe(pageLifecycleOwner, new AObjectS288S0100000_18(this, 23));
                }
            }
        }
        if (this.LIZ.getSupportSlideBigCover() && (this.LIZ.getBusinessType() instanceof C0T53)) {
            LJJIFFI();
        }
    }

    @Override // com.ss.android.ugc.aweme.publish.settingsmanager.items.base.BasePublishSettingItem
    public final View LJJI(LifecycleOwner containerLifecycleOwner, DisplayPosition position, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(containerLifecycleOwner, "containerLifecycleOwner");
        Intrinsics.checkNotNullParameter(position, "position");
        int iLIZ = PublishLayoutViewIds.LIZ("publish_setting_video_sync_setting_v2");
        if (C1386500m4j.LIZ(iLIZ, "VideoSyncSettingItemV2")) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C1386500m4j.LIZIZ(iLIZ, this.LIZIZ.getActivity(), "VideoSyncSettingItemV2", new ALambdaS163S0101000_18(this, iLIZ, 5));
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.view.ViewGroup");
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZIZ.getActivity()), iLIZ, null, false);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        }
        InterceptTouchConstraintLayout interceptTouchConstraintLayout = (InterceptTouchConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.zsk);
        if (interceptTouchConstraintLayout != null) {
            interceptTouchConstraintLayout.setIntercept(true);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i7x);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_hint);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ljp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xp1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ((SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setImageResource(R.drawable.__res_0x7f083203);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.LIZIZ.getActivity());
        linearLayoutManager.setOrientation(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.setAdapter(this.LJIILIIL);
        recyclerView.addItemDecoration(new C0BQW(UIUtils.INSTANCE.dp2px(this.LIZIZ.getActivity(), 4.0d)));
        this.LJIIL.LIZIZ(containerLifecycleOwner, new ALambdaS0S0701000_18(this, containerLifecycleOwner, position, (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, recyclerView, i, 0));
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.util.ArrayList] */
    public final void LJJIIJ(final View view, C747720TEp c747720TEp, String str) {
        List listEmptyList;
        Object next;
        VideoSyncEventHelper.LIZIZ(this.LIZ, str);
        C747730TEq videoSyncSettingItemViewState = this.LJIIL.LIZ();
        Intrinsics.checkNotNullParameter(videoSyncSettingItemViewState, "videoSyncSettingItemViewState");
        boolean rememberChoice = videoSyncSettingItemViewState.LIZJ.getRememberChoice();
        List<C747720TEp> limitAppGroups = videoSyncSettingItemViewState.LIZJ.getLimitAppGroups();
        String str2 = "";
        if (limitAppGroups != null) {
            listEmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(limitAppGroups, 10));
            for (C747720TEp c747720TEp2 : limitAppGroups) {
                String strLIZLLL = c747720TEp2.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                String strLIZJ = c747720TEp2.LIZJ();
                if (strLIZJ == null) {
                    strLIZJ = "";
                }
                boolean zLJFF = c747720TEp2.LJFF();
                String strLJI = c747720TEp2.LJI();
                if (strLJI == null) {
                    strLJI = "";
                }
                listEmptyList.add(new C747740TEr(strLIZLLL, strLIZJ, zLJFF, strLJI));
            }
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        String syncHintText = videoSyncSettingItemViewState.LIZJ.getSyncHintText();
        if (syncHintText == null) {
            syncHintText = "";
        }
        String syncAuthText = videoSyncSettingItemViewState.LIZJ.getSyncAuthText();
        if (syncAuthText == null) {
            syncAuthText = "";
        }
        String syncAuthTitle = videoSyncSettingItemViewState.LIZJ.getSyncAuthTitle();
        if (syncAuthTitle == null) {
            syncAuthTitle = "";
        }
        String textAlignment = videoSyncSettingItemViewState.LIZJ.getTextAlignment();
        if (textAlignment != null) {
            str2 = textAlignment;
        }
        final C287540B8r c287540B8r = new C287540B8r(syncHintText, rememberChoice, syncAuthText, listEmptyList, syncAuthTitle, str2);
        if (c747720TEp != null) {
            Iterator it = c287540B8r.LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(c747720TEp.LIZLLL(), ((C747740TEr) next).LIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C747740TEr c747740TEr = (C747740TEr) next;
            if (c747740TEr != null) {
                c747740TEr.LIZJ = true;
            }
        }
        DuxBasicPanel.Builder builder = new DuxBasicPanel.Builder(0, false, false, null, null, false, false, false, null, false, null, null, false, false, null, false, false, null, false, 524287, null);
        builder.header(new C831970Wdc(this.LIZIZ.getActivity(), true));
        builder.content(new C747760TEt(this.LIZIZ.getActivity(), c287540B8r, this.LIZ).LIZ());
        builder.autoSwitchDayNight(true);
        builder.useToneBg(true);
        builder.maxPanelHeight((int) (UIUtils.getScreenHeight(this.LIZIZ.getActivity()) * 0.9d));
        DialogInterface.OnDismissListener onDismissListener = new DialogInterface.OnDismissListener() { // from class: com.ss.android.ugc.aweme.shortvideo.ui.common.settingsmanager.items.VideoSyncSettingItemV2$onItemClicked$2
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                boolean z;
                ArrayList arrayList;
                Object next2;
                boolean z2;
                VideoSyncEventHelper videoSyncEventHelper = VideoSyncEventHelper.LIZ;
                PublishData publishData = this.a.LIZ;
                Intrinsics.checkNotNullParameter(publishData, "publishData");
                VideoSyncEventHelper.LIZJ(videoSyncEventHelper, "quit_video_synchro_toast", publishData);
                List<C747740TEr> list = c287540B8r.LIZIZ;
                if ((list instanceof Collection) && list.isEmpty()) {
                    z = false;
                } else {
                    Iterator<T> it2 = list.iterator();
                    while (it2.hasNext()) {
                        if (!(!((C747740TEr) it2.next()).LIZJ)) {
                            z = c287540B8r.LIZ;
                            break;
                        }
                    }
                    z = false;
                }
                VideoSyncData videoSyncData = this.a.LJIIL.LIZ().LIZJ;
                List<C747720TEp> limitAppGroups2 = this.a.LJIIL.LIZ().LIZJ.getLimitAppGroups();
                ArrayList arrayList2 = null;
                if (limitAppGroups2 != null) {
                    C287540B8r c287540B8r2 = c287540B8r;
                    arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(limitAppGroups2, 10));
                    for (C747720TEp c747720TEp3 : limitAppGroups2) {
                        Iterator<T> it3 = c287540B8r2.LIZIZ.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                next2 = it3.next();
                                if (Intrinsics.areEqual(((C747740TEr) next2).LIZ, c747720TEp3.LIZLLL())) {
                                    break;
                                }
                            } else {
                                next2 = null;
                                break;
                            }
                        }
                        C747740TEr c747740TEr2 = (C747740TEr) next2;
                        if (c747740TEr2 != null) {
                            z2 = c747740TEr2.LIZJ;
                        } else {
                            z2 = false;
                        }
                        arrayList.add(C747720TEp.LIZ(c747720TEp3, z2));
                    }
                } else {
                    arrayList = null;
                }
                final VideoSyncData VideoSyncData = videoSyncData.copy(videoSyncData.enableNewVideoSync, arrayList, videoSyncData.tipMessage, videoSyncData.oldVersionKeysNeedRemove, z, videoSyncData.syncHintText, videoSyncData.syncAuthText, videoSyncData.syncAuthTitle, videoSyncData.textAlignment);
                if (!Intrinsics.areEqual(VideoSyncData, this.a.LJIIL.LIZ().LIZJ)) {
                    VideoSyncSettingItemV2 videoSyncSettingItemV2 = this.a;
                    final C747710TEo c747710TEo = videoSyncSettingItemV2.LJIIJJI;
                    final ALambdaS902S0100000_18 aLambdaS902S0100000_18 = new ALambdaS902S0100000_18(videoSyncSettingItemV2, 367);
                    final ALambdaS902S0100000_18 aLambdaS902S0100000_182 = new ALambdaS902S0100000_18(this.a, 368);
                    c747710TEo.getClass();
                    Intrinsics.checkNotNullParameter(VideoSyncData, "VideoSyncData");
                    VideoSyncApi videoSyncApi = c747710TEo.LIZJ;
                    List<C747720TEp> limitAppGroups3 = VideoSyncData.getLimitAppGroups();
                    if (limitAppGroups3 != null) {
                        arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(limitAppGroups3, 10));
                        for (C747720TEp c747720TEp4 : limitAppGroups3) {
                            arrayList2.add(new Object(c747720TEp4.LJFF(), c747720TEp4.LIZIZ()) { // from class: X.0Fm4

                                @SerializedName("selected")
                                public final boolean LIZ;

                                @SerializedName("client_keys")
                                public final List<String> LIZIZ;

                                public final boolean equals(Object obj) {
                                    if (this == obj) {
                                        return true;
                                    }
                                    if (!(obj instanceof C404050Fm4)) {
                                        return false;
                                    }
                                    C404050Fm4 c404050Fm4 = (C404050Fm4) obj;
                                    return this.LIZ == c404050Fm4.LIZ && Intrinsics.areEqual(this.LIZIZ, c404050Fm4.LIZIZ);
                                }

                                public final int hashCode() {
                                    int i = (this.LIZ ? 1231 : 1237) * 31;
                                    List<String> list2 = this.LIZIZ;
                                    return i + (list2 == null ? 0 : list2.hashCode());
                                }

                                public final String toString() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("LimitAppGroup(selected=");
                                    sb.append(this.LIZ);
                                    sb.append(", clientKeys=");
                                    sb.append(this.LIZIZ);
                                    sb.append(')');
                                    return StringBuilderCache.release(sb);
                                }

                                {
                                    this.LIZ = z;
                                    this.LIZIZ = list;
                                }
                            });
                        }
                    }
                    videoSyncApi.updateAuth(new C404060Fm5(arrayList2, VideoSyncData.getRememberChoice())).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<C368501Om>() { // from class: X.02MV
                        @Override // io.reactivex.Observer
                        public final void onComplete() {
                        }

                        @Override // io.reactivex.Observer
                        public final void onSubscribe(Disposable d) {
                            Intrinsics.checkNotNullParameter(d, "d");
                        }

                        @Override // io.reactivex.Observer
                        public final void onError(Throwable e) {
                            Intrinsics.checkNotNullParameter(e, "e");
                            Function1<String, Unit> function1 = aLambdaS902S0100000_182;
                            String message = e.getMessage();
                            if (message == null) {
                                message = "";
                            }
                            function1.invoke(message);
                        }

                        @Override // io.reactivex.Observer
                        public final void onNext(C368501Om c368501Om) {
                            C368501Om response = c368501Om;
                            Intrinsics.checkNotNullParameter(response, "response");
                            if (response.LIZ() == 0) {
                                aLambdaS902S0100000_18.invoke(VideoSyncData);
                                c747710TEo.LIZ(VideoSyncData);
                                return;
                            }
                            Function1<String, Unit> function1 = aLambdaS902S0100000_182;
                            String strLIZIZ = response.LIZIZ();
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            function1.invoke(strLIZIZ);
                        }
                    });
                }
                for (Object obj : c287540B8r.LIZIZ) {
                    C747740TEr c747740TEr3 = (C747740TEr) obj;
                    if (Intrinsics.areEqual(c747740TEr3.LIZ, "今日头条") && c747740TEr3.LIZJ) {
                        if (obj != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zsn).setVisibility(8);
                            return;
                        }
                        return;
                    }
                }
            }
        };
        builder.getClass();
        builder.LJIIJJI = onDismissListener;
        builder.build().show(this.LIZIZ.getActivity().getSupportFragmentManager(), "video_sync_panel");
        VideoSyncEventHelper videoSyncEventHelper = VideoSyncEventHelper.LIZ;
        PublishData publishData = this.LIZ;
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        VideoSyncEventHelper.LIZJ(videoSyncEventHelper, "video_synchro_toast_show", publishData);
    }
}
