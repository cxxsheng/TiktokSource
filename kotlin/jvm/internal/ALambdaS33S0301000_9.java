package kotlin.jvm.internal;

import X.C0G0D;
import X.C0G5G;
import X.C0G5H;
import X.C0G5I;
import X.C0G5J;
import X.C0GRV;
import X.C1289670jYY;
import X.C419720GRb;
import X.C419740GRd;
import X.C424280Gdb;
import X.C424330Gdg;
import X.C424420Gdp;
import X.C429110GlO;
import X.C430550Gni;
import X.C711530Roq;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.os.SystemClock;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ttve.nativePort.TEImageFactory;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.model.FollowerItemList;
import com.ss.android.ugc.aweme.inspire.detail.RecordInspireBottomPresenterLogic;
import com.ss.android.ugc.aweme.inspire.detail.model.TmpMaterialDetail;
import com.ss.android.ugc.aweme.inspire.model.InspirationMaterialType;
import com.ss.android.ugc.aweme.inspire.model.InspireCategory;
import com.ss.android.ugc.aweme.inspire.model.MaterialDetail;
import com.ss.android.ugc.aweme.permission.FollowingItemList;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.SimpleServiceLoadCallback;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.services.external.ui.ChangeBanMusicConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cocreate.creatoredit.CoCreatorEditItemViewHolder;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreateMobParam;
import com.ss.android.ugc.aweme.shortvideo.cocreate.model.CoCreatorRoleStruct;
import com.ss.android.ugc.aweme.shortvideo.cocreate.util.CoCreateMob;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackDataReviewerExtKt;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.aweme.tools.infini.music.InfiniMusicPreloadComponent;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.recorder.inspire.InspireRVAdapter;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.MusicEditButton;
import com.ss.ugc.aweme.creative.CoCreatorModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes2.dex */
public class ALambdaS33S0301000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i3;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0301000_9(int i, int i2, C0G5I c0g5i, C0G5H<User> c0g5h, C0G5H<User> c0g5h2) {
        super(1);
        this.$t = c0g5h2;
        this.i3 = i;
        this.l2 = i2;
        this.l1 = c0g5i;
        this.l0 = c0g5h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0301000_9(int i, int i2, C0G5J c0g5j, C0G5H<User> c0g5h, C0G5H<User> c0g5h2) {
        super(1);
        this.$t = c0g5h2;
        this.i3 = i;
        this.l2 = i2;
        this.l1 = c0g5j;
        this.l0 = c0g5h;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(ICategory iCategory, TmpMaterialDetail tmpMaterialDetail, RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = iCategory;
        this.l1 = tmpMaterialDetail;
        this.l2 = recordInspireBottomPresenterLogic;
        this.i3 = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        int i;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((C419720GRb) aLambdaS33S0301000_9.l2).a.Zk1(aLambdaS33S0301000_9.i3, true)) {
            ImageView imageView = ((C419740GRd) aLambdaS33S0301000_9.l0).b;
            if (((C0GRV) aLambdaS33S0301000_9.l1).LIZ) {
                i = R.drawable.__res_0x7f0803e0;
            } else {
                i = R.drawable.__res_0x7f084937;
            }
            imageView.setImageResource(i);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        int iIntValue = ((((Ref.IntRef) aLambdaS33S0301000_9.l0).element * 100) + ((Number) obj).intValue()) / aLambdaS33S0301000_9.i3;
        Ref.IntRef intRef = (Ref.IntRef) aLambdaS33S0301000_9.l2;
        if (iIntValue > intRef.element) {
            intRef.element = iIntValue;
            Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
            final C429110GlO c429110GlO = (C429110GlO) aLambdaS33S0301000_9.l1;
            final Ref.IntRef intRef2 = (Ref.IntRef) aLambdaS33S0301000_9.l2;
            schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0GlQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C429110GlO c429110GlO2 = c429110GlO;
                    InterfaceC429150GlS interfaceC429150GlS = c429110GlO2.LJIIL;
                    if (interfaceC429150GlS != null) {
                        interfaceC429150GlS.LIZ();
                        return;
                    }
                    InterfaceC679930Qey interfaceC679930Qey = c429110GlO2.LJIIIZ;
                    if (interfaceC679930Qey == null) {
                        return;
                    }
                    interfaceC679930Qey.T1(intRef2.element);
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        IExternalService service = (IExternalService) obj;
        Intrinsics.checkNotNullParameter(service, "service");
        final Activity activity = (Activity) aLambdaS33S0301000_9.l0;
        final Function2 function2 = (Function2) aLambdaS33S0301000_9.l1;
        final Intent intent = (Intent) aLambdaS33S0301000_9.l2;
        final int i = aLambdaS33S0301000_9.i3;
        service.asyncService(activity, "AVStoryService", new SimpleServiceLoadCallback() { // from class: X.0GTz
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service2, long j) {
                Intrinsics.checkNotNullParameter(service2, "service");
                Function2<Context, Intent, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(activity, intent);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, i);
                }
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        InfiniComposer infini = (InfiniComposer) obj;
        Intrinsics.checkNotNullParameter(infini, "$this$infini");
        infini.setEnterFrom("change_music_image");
        List<String> imagePaths = ((ChangeBanMusicConfig) aLambdaS33S0301000_9.l1).getImagePaths();
        if (imagePaths != null) {
            Context context = (Context) aLambdaS33S0301000_9.l2;
            int i = aLambdaS33S0301000_9.i3;
            for (String str : imagePaths) {
                infini.pack(new ALambdaS15S1101000_9(str, TEImageFactory.getImageInfo(((ContextWrapper) context).getContentResolver(), str), i, 1));
            }
        }
        Aweme aweme = (Aweme) aLambdaS33S0301000_9.l0;
        MusicEditButton musicEditButton = aweme.musicEditButton;
        if (musicEditButton != null && musicEditButton.inMusicEditExpire) {
            infini.audio(new ALambdaS893S0100000_9(aweme, 165));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        FollowerItemList followerItemList = (FollowerItemList) obj;
        if (followerItemList.status_code == 0) {
            List listLIZIZ = C0G0D.LIZIZ(followerItemList.getItems());
            boolean zIsHasMore = followerItemList.isHasMore();
            if (aLambdaS33S0301000_9.i3 == 0) {
                ((C0G5I) aLambdaS33S0301000_9.l2).LJ = CollectionUtils.isEmpty(listLIZIZ);
            }
            C0G5I c0g5i = (C0G5I) aLambdaS33S0301000_9.l2;
            if (aLambdaS33S0301000_9.i3 == 0) {
                ((ArrayList) c0g5i.LJFF).clear();
            }
            ((ArrayList) c0g5i.LJFF).addAll(listLIZIZ);
            C0G5G.LIZJ(aLambdaS33S0301000_9.i3, listLIZIZ, zIsHasMore, (C0G5H) aLambdaS33S0301000_9.l1, (C0G5H) aLambdaS33S0301000_9.l0);
            ((C0G5I) aLambdaS33S0301000_9.l2).LIZIZ = followerItemList.getOffset();
            C0G5I c0g5i2 = (C0G5I) aLambdaS33S0301000_9.l2;
            c0g5i2.LIZLLL = zIsHasMore;
            c0g5i2.LIZJ = followerItemList.LJJZZI();
            ((C0G5I) aLambdaS33S0301000_9.l2).LIZ = followerItemList.getMinTime();
        } else {
            C0G5G.LIZ(aLambdaS33S0301000_9.i3, new Throwable(followerItemList.status_msg), (C0G5H) aLambdaS33S0301000_9.l1, (C0G5H) aLambdaS33S0301000_9.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        FollowingItemList followingItemList = (FollowingItemList) obj;
        if (followingItemList.status_code == 0) {
            List<User> items = followingItemList.getItems();
            boolean zIsHasMore = followingItemList.isHasMore();
            if (aLambdaS33S0301000_9.i3 == 0) {
                ((C0G5J) aLambdaS33S0301000_9.l2).LJ = CollectionUtils.isEmpty(items);
            }
            C0G5J c0g5j = (C0G5J) aLambdaS33S0301000_9.l2;
            int i = aLambdaS33S0301000_9.i3;
            Intrinsics.checkNotNull(items);
            if (i == 0) {
                ((ArrayList) c0g5j.LJFF).clear();
            }
            ((ArrayList) c0g5j.LJFF).addAll(items);
            C0G5G.LIZJ(aLambdaS33S0301000_9.i3, items, zIsHasMore, (C0G5H) aLambdaS33S0301000_9.l1, (C0G5H) aLambdaS33S0301000_9.l0);
            ((C0G5J) aLambdaS33S0301000_9.l2).LIZIZ = followingItemList.getOffset();
            C0G5J c0g5j2 = (C0G5J) aLambdaS33S0301000_9.l2;
            c0g5j2.LIZLLL = zIsHasMore;
            c0g5j2.LIZJ = followingItemList.LJJLIIIJLJLI();
            ((C0G5J) aLambdaS33S0301000_9.l2).LIZ = followingItemList.getMinTime();
        } else {
            C0G5G.LIZ(aLambdaS33S0301000_9.i3, new Throwable(followingItemList.status_msg), (C0G5H) aLambdaS33S0301000_9.l1, (C0G5H) aLambdaS33S0301000_9.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        List<CoCreatorModel> arrayList;
        int iIntValue = ((Number) obj).intValue();
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        C430550Gni c430550Gni = (C430550Gni) aLambdaS33S0301000_9.l1;
        CoCreatorModel coCreatorModel = (CoCreatorModel) aLambdaS33S0301000_9.l0;
        CoCreatorModel coCreator = coCreatorModel.copy(coCreatorModel.userId, coCreatorModel.nickName, coCreatorModel.userAvatarJson, ((CoCreatorEditItemViewHolder) aLambdaS33S0301000_9.l2).c.get(iIntValue).LIZIZ(), coCreatorModel.roleName);
        CoCreatorEditItemViewHolder coCreatorEditItemViewHolder = (CoCreatorEditItemViewHolder) aLambdaS33S0301000_9.l2;
        List<CoCreatorRoleStruct> roleList = coCreatorEditItemViewHolder.c;
        ALambdaS58S0301000_9 aLambdaS58S0301000_9 = new ALambdaS58S0301000_9(booleanRef, coCreatorEditItemViewHolder, (C430550Gni) aLambdaS33S0301000_9.l1, iIntValue, 0);
        c430550Gni.getClass();
        Intrinsics.checkNotNullParameter(coCreator, "coCreator");
        Intrinsics.checkNotNullParameter(roleList, "roleList");
        List<CoCreatorModel> value = c430550Gni.a.getValue();
        if (value == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) value)) == null) {
            arrayList = new ArrayList<>();
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.areEqual(coCreator.getUserId(), ((CoCreatorModel) next).getUserId())) {
                if (next != null) {
                    int iIndexOf = arrayList.indexOf(next);
                    arrayList.remove(iIndexOf);
                    arrayList.add(iIndexOf, coCreator);
                }
            }
        }
        if (!C430550Gni.Zk1(arrayList, roleList)) {
            aLambdaS58S0301000_9.invoke();
        } else {
            c430550Gni.a.setValue(arrayList);
        }
        CoCreateMobParam coCreateMobParam = ((CoCreatorEditItemViewHolder) aLambdaS33S0301000_9.l2).d;
        if (coCreateMobParam != null && booleanRef.element) {
            String userId = ((CoCreatorModel) aLambdaS33S0301000_9.l0).getUserId();
            String strLIZLLL = ((CoCreatorEditItemViewHolder) aLambdaS33S0301000_9.l2).c.get(aLambdaS33S0301000_9.i3).LIZLLL();
            String str = "";
            if (strLIZLLL == null) {
                strLIZLLL = "";
            }
            String strLIZLLL2 = ((CoCreatorEditItemViewHolder) aLambdaS33S0301000_9.l2).c.get(iIntValue).LIZLLL();
            if (strLIZLLL2 != null) {
                str = strLIZLLL2;
            }
            CoCreateMob.LJIIIZ(coCreateMobParam, userId, strLIZLLL, str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        String name;
        String str;
        String string;
        String title;
        String lokiId;
        String string2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", C424420Gdp.LIZ.LIZIZ);
        creativeMobEvent.appendParam("shoot_way", C424420Gdp.LIZ.LIZ);
        creativeMobEvent.appendParam("shoot_enter_from", C424420Gdp.LIZ.LIZJ);
        creativeMobEvent.appendParam("enter_from", "inspiration_page");
        ICategory iCategory = (ICategory) aLambdaS33S0301000_9.l0;
        String str2 = null;
        if (iCategory != null) {
            name = iCategory.getName();
        } else {
            name = null;
        }
        creativeMobEvent.appendParamIfNotNull("mv_tab", name);
        if (((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getType() == InspirationMaterialType.UlikeTemplate.getType()) {
            str = "jianying_mv_id";
        } else {
            str = "mv_id";
        }
        TemplateResponseItem template = ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template == null || (string = Long.valueOf(template.getId()).toString()) == null) {
            string = "";
        }
        creativeMobEvent.appendParam(str, string);
        creativeMobEvent.appendParam(MiPushMessage.KEY_CONTENT, "mv");
        TemplateResponseItem template2 = ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template2 != null) {
            title = template2.getTitle();
        } else {
            title = null;
        }
        creativeMobEvent.appendParamIfNotNull("mv_name", title);
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic = (RecordInspireBottomPresenterLogic) aLambdaS33S0301000_9.l2;
        TmpMaterialDetail tmpMaterialDetail = (TmpMaterialDetail) aLambdaS33S0301000_9.l1;
        recordInspireBottomPresenterLogic.getClass();
        creativeMobEvent.appendParam("content_type", RecordInspireBottomPresenterLogic.LJIIJ(tmpMaterialDetail));
        RecordInspireBottomPresenterLogic recordInspireBottomPresenterLogic2 = (RecordInspireBottomPresenterLogic) aLambdaS33S0301000_9.l2;
        TmpMaterialDetail tmpMaterialDetail2 = (TmpMaterialDetail) aLambdaS33S0301000_9.l1;
        recordInspireBottomPresenterLogic2.getClass();
        creativeMobEvent.appendParam("mv_type", RecordInspireBottomPresenterLogic.LJIIJ(tmpMaterialDetail2));
        creativeMobEvent.appendParam("mv_source", "mv_list");
        TemplateResponseItem template3 = ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template3 != null) {
            lokiId = template3.getLokiId();
        } else {
            lokiId = null;
        }
        creativeMobEvent.appendParamIfNotNull("mv_loki_id", lokiId);
        creativeMobEvent.appendParam("impr_position", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_location", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_recommend", 1);
        creativeMobEvent.appendParam("card_type", C424330Gdg.LJIIIIZZ(((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getType()));
        TemplateResponseItem template4 = ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template4 != null && (string2 = Long.valueOf(template4.getId()).toString()) != null) {
            str2 = string2;
        } else {
            NewFaceStickerBean effect = ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getEffect();
            if (effect != null) {
                str2 = effect.id;
            }
        }
        creativeMobEvent.appendParamIfNotNull("material_id", str2);
        creativeMobEvent.appendParamIfNotNull("req_id", ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("prop_req_id", ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("mv_request_id", ((TmpMaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParam("from_group_id", C1289670jYY.LIZIZ());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        String str;
        String string;
        String lokiId;
        String string2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZ);
        creativeMobEvent.appendParam("shoot_enter_from", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZLLL);
        creativeMobEvent.appendParam("enter_from", "inspiration_page");
        creativeMobEvent.appendParam("mv_tab", ((InspireCategory) aLambdaS33S0301000_9.l0).getName());
        if (((MaterialDetail) aLambdaS33S0301000_9.l1).getType() == InspirationMaterialType.UlikeTemplate.getType()) {
            str = "jianying_mv_id";
        } else {
            str = "mv_id";
        }
        TemplateResponseItem template = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template == null || (string = Long.valueOf(template.getId()).toString()) == null) {
            string = "";
        }
        creativeMobEvent.appendParam(str, string);
        creativeMobEvent.appendParam(MiPushMessage.KEY_CONTENT, "mv");
        creativeMobEvent.appendParam("content_type", C424280Gdb.LIZJ((MaterialDetail) aLambdaS33S0301000_9.l1));
        creativeMobEvent.appendParam("mv_type", C424280Gdb.LIZJ((MaterialDetail) aLambdaS33S0301000_9.l1));
        creativeMobEvent.appendParam("mv_source", "mv_list");
        TemplateResponseItem template2 = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        String str2 = null;
        if (template2 != null) {
            lokiId = template2.getLokiId();
        } else {
            lokiId = null;
        }
        creativeMobEvent.appendParamIfNotNull("mv_loki_id", lokiId);
        creativeMobEvent.appendParam("impr_position", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_location", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_index", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_recommend", 1);
        creativeMobEvent.appendParam("card_type", C424330Gdg.LJIIIIZZ(((MaterialDetail) aLambdaS33S0301000_9.l1).getType()));
        String strLIZIZ = ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LJ;
        if (strLIZIZ == null) {
            strLIZIZ = C1289670jYY.LIZIZ();
        }
        creativeMobEvent.appendParam("from_group_id", strLIZIZ);
        TemplateResponseItem template3 = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template3 != null && (string2 = Long.valueOf(template3.getId()).toString()) != null) {
            str2 = string2;
        } else {
            NewFaceStickerBean effect = ((MaterialDetail) aLambdaS33S0301000_9.l1).getEffect();
            if (effect != null) {
                str2 = effect.id;
            }
        }
        creativeMobEvent.appendParamIfNotNull("material_id", str2);
        creativeMobEvent.appendParamIfNotNull("req_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("prop_req_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("mv_request_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        String str;
        String string;
        String lokiId;
        String string2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZ);
        creativeMobEvent.appendParam("shoot_enter_from", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZLLL);
        creativeMobEvent.appendParam("enter_from", "inspiration_page");
        creativeMobEvent.appendParam("mv_tab", ((InspireCategory) aLambdaS33S0301000_9.l0).getName());
        if (((MaterialDetail) aLambdaS33S0301000_9.l1).getType() == InspirationMaterialType.UlikeTemplate.getType()) {
            str = "jianying_mv_id";
        } else {
            str = "mv_id";
        }
        TemplateResponseItem template = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template == null || (string = Long.valueOf(template.getId()).toString()) == null) {
            string = "";
        }
        creativeMobEvent.appendParam(str, string);
        creativeMobEvent.appendParam(MiPushMessage.KEY_CONTENT, "mv");
        creativeMobEvent.appendParam("content_type", C424280Gdb.LIZJ((MaterialDetail) aLambdaS33S0301000_9.l1));
        creativeMobEvent.appendParam("mv_type", C424280Gdb.LIZJ((MaterialDetail) aLambdaS33S0301000_9.l1));
        creativeMobEvent.appendParam("mv_source", "mv_list");
        TemplateResponseItem template2 = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        String str2 = null;
        if (template2 != null) {
            lokiId = template2.getLokiId();
        } else {
            lokiId = null;
        }
        creativeMobEvent.appendParamIfNotNull("mv_loki_id", lokiId);
        creativeMobEvent.appendParam("impr_position", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_location", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_recommend", 1);
        String strLIZIZ = ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LJ;
        if (strLIZIZ == null) {
            strLIZIZ = C1289670jYY.LIZIZ();
        }
        creativeMobEvent.appendParam("from_group_id", strLIZIZ);
        creativeMobEvent.appendParam("card_type", C424330Gdg.LJIIIIZZ(((MaterialDetail) aLambdaS33S0301000_9.l1).getType()));
        TemplateResponseItem template3 = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template3 != null && (string2 = Long.valueOf(template3.getId()).toString()) != null) {
            str2 = string2;
        } else {
            NewFaceStickerBean effect = ((MaterialDetail) aLambdaS33S0301000_9.l1).getEffect();
            if (effect != null) {
                str2 = effect.id;
            }
        }
        creativeMobEvent.appendParamIfNotNull("material_id", str2);
        creativeMobEvent.appendParamIfNotNull("req_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("prop_req_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("mv_request_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        String str;
        String string;
        String title;
        String lokiId;
        String string2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZIZ);
        creativeMobEvent.appendParam("shoot_way", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZ);
        creativeMobEvent.appendParam("shoot_enter_from", ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LIZLLL);
        creativeMobEvent.appendParam("enter_from", "inspiration_page");
        creativeMobEvent.appendParam("mv_tab", ((InspireCategory) aLambdaS33S0301000_9.l0).getName());
        if (((MaterialDetail) aLambdaS33S0301000_9.l1).getType() == InspirationMaterialType.UlikeTemplate.getType()) {
            str = "jianying_mv_id";
        } else {
            str = "mv_id";
        }
        TemplateResponseItem template = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template == null || (string = Long.valueOf(template.getId()).toString()) == null) {
            string = "";
        }
        creativeMobEvent.appendParam(str, string);
        creativeMobEvent.appendParam(MiPushMessage.KEY_CONTENT, "mv");
        TemplateResponseItem template2 = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        String str2 = null;
        if (template2 != null) {
            title = template2.getTitle();
        } else {
            title = null;
        }
        creativeMobEvent.appendParamIfNotNull("mv_name", title);
        creativeMobEvent.appendParam("content_type", C424280Gdb.LIZJ((MaterialDetail) aLambdaS33S0301000_9.l1));
        creativeMobEvent.appendParam("mv_type", C424280Gdb.LIZJ((MaterialDetail) aLambdaS33S0301000_9.l1));
        creativeMobEvent.appendParam("mv_source", "mv_list");
        TemplateResponseItem template3 = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template3 != null) {
            lokiId = template3.getLokiId();
        } else {
            lokiId = null;
        }
        creativeMobEvent.appendParamIfNotNull("mv_loki_id", lokiId);
        creativeMobEvent.appendParam("impr_position", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_location", aLambdaS33S0301000_9.i3 + 1);
        creativeMobEvent.appendParam("mv_recommend", 1);
        String strLIZIZ = ((InspireRVAdapter) aLambdaS33S0301000_9.l2).d.LJ;
        if (strLIZIZ == null) {
            strLIZIZ = C1289670jYY.LIZIZ();
        }
        creativeMobEvent.appendParam("from_group_id", strLIZIZ);
        creativeMobEvent.appendParam("card_type", C424330Gdg.LJIIIIZZ(((MaterialDetail) aLambdaS33S0301000_9.l1).getType()));
        TemplateResponseItem template4 = ((MaterialDetail) aLambdaS33S0301000_9.l1).getTemplate();
        if (template4 != null && (string2 = Long.valueOf(template4.getId()).toString()) != null) {
            str2 = string2;
        } else {
            NewFaceStickerBean effect = ((MaterialDetail) aLambdaS33S0301000_9.l1).getEffect();
            if (effect != null) {
                str2 = effect.id;
            }
        }
        creativeMobEvent.appendParamIfNotNull("material_id", str2);
        creativeMobEvent.appendParamIfNotNull("req_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("prop_req_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        creativeMobEvent.appendParamIfNotNull("mv_request_id", ((MaterialDetail) aLambdaS33S0301000_9.l1).getLogid());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS33S0301000_9 aLambdaS33S0301000_9, Object obj) {
        String shootWay;
        String musicId;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", ((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData().getEditContextModel().getCreationId());
        EditReportModel editReportModel = ((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData().getEditReportModel();
        if (editReportModel != null) {
            shootWay = editReportModel.getShootWay();
        } else {
            shootWay = null;
        }
        creativeMobEvent.appendParam("shoot_way", shootWay);
        creativeMobEvent.appendParam("content_type", CreationReviewerExtKt.LJJIL(((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData()));
        creativeMobEvent.appendParam("content_source", CreationReviewerExtKt.LJJIJLIJ(((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData()));
        Object objValueOf = (Integer) aLambdaS33S0301000_9.l1;
        if (objValueOf == null) {
            objValueOf = Long.valueOf(SystemClock.elapsedRealtime() - ((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).f13419t);
        }
        creativeMobEvent.appendParam("duration", objValueOf);
        AVMusic aVMusic = (AVMusic) aLambdaS33S0301000_9.l0;
        if (aVMusic == null || (musicId = aVMusic.getMusicId()) == null) {
            musicId = "";
        }
        creativeMobEvent.appendParam("music_id", musicId);
        creativeMobEvent.appendParam("status", aLambdaS33S0301000_9.i3);
        creativeMobEvent.appendParam("is_multi_content", MobUtilsKt.LJJJJZ(((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData()));
        creativeMobEvent.appendParam("music_rec_type_auto_load", ((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData().getEditorData().getAudioData().getMusicModel().getMusicRecTypeAutoLoad());
        List<InfiniPackData> packData = ((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData().getEditorData().getPackData();
        int i = 0;
        if (!(packData instanceof Collection) || !packData.isEmpty()) {
            Iterator<T> it = packData.iterator();
            while (it.hasNext()) {
                if (InfiniPackDataReviewerExtKt.LJJJJLL((InfiniPackData) it.next()) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        creativeMobEvent.appendParam("live_cnt", i);
        C711530Roq mediaCount = ((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData().getEditorData().getMediaCount();
        int i2 = mediaCount.LIZ;
        creativeMobEvent.appendParam("pic_cnt", mediaCount.LIZIZ);
        creativeMobEvent.appendParam("video_cnt", i2);
        creativeMobEvent.appendParam("feature", ((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).u);
        creativeMobEvent.appendParam("is_album_preload", Boolean.valueOf(((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).w));
        if (((InfiniMusicPreloadComponent) aLambdaS33S0301000_9.l2).getCreationData().getLivePhotoModel() != null) {
            creativeMobEvent.appendParam("live_content_type", "live");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0259  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$9(kotlin.jvm.internal.ALambdaS33S0301000_9 r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS33S0301000_9.invoke$9(kotlin.jvm.internal.ALambdaS33S0301000_9, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(Ref.IntRef intRef, int i, Ref.IntRef intRef2, C429110GlO c429110GlO, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = intRef;
        this.i3 = i;
        this.l2 = intRef2;
        this.l1 = c429110GlO;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(C419720GRb c419720GRb, int i, C419740GRd c419740GRd, C0GRV c0grv, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c419720GRb;
        this.i3 = i;
        this.l0 = c419740GRd;
        this.l1 = c0grv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(InspireRVAdapter inspireRVAdapter, InspireCategory inspireCategory, int i, MaterialDetail materialDetail, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = inspireRVAdapter;
        this.l0 = inspireCategory;
        this.i3 = i;
        this.l1 = materialDetail;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(InspireRVAdapter inspireRVAdapter, InspireCategory inspireCategory, MaterialDetail materialDetail, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = inspireRVAdapter;
        this.l0 = inspireCategory;
        this.l1 = materialDetail;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(InfiniMusicPreloadComponent infiniMusicPreloadComponent, Integer num, AVMusic aVMusic, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = infiniMusicPreloadComponent;
        this.l1 = num;
        this.l0 = aVMusic;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS33S0301000_9(Activity activity, Activity activity2, Function2<? super Context, ? super Intent, Unit> function2, Intent intent, int i) {
        super(1);
        this.$t = i;
        this.l0 = activity;
        this.l1 = activity2;
        this.l2 = function2;
        this.i3 = intent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(C430550Gni c430550Gni, CoCreatorModel coCreatorModel, CoCreatorEditItemViewHolder coCreatorEditItemViewHolder, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = c430550Gni;
        this.l0 = coCreatorModel;
        this.l2 = coCreatorEditItemViewHolder;
        this.i3 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS33S0301000_9(ChangeBanMusicConfig changeBanMusicConfig, Aweme aweme, Context context, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l1 = changeBanMusicConfig;
        this.l0 = aweme;
        this.l2 = context;
        this.i3 = i;
    }
}
