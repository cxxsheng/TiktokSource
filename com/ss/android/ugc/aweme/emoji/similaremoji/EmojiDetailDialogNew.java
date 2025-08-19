package com.ss.android.ugc.aweme.emoji.similaremoji;

import X.C0BCF;
import X.C1739460vG1;
import X.C1739470vG2;
import X.C1740710vI2;
import X.C1844710xzm;
import X.C1857550yKU;
import Y.AConsumerS121S0100000_34;
import Y.ADListenerS707S0100000_19;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.emoticonpanel.pop.PopHelper;
import com.ss.android.ugc.aweme.emoji.experiment.IMEmojiSimilarAllowListSetting;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailDialogNew;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiContainer;
import com.ss.android.ugc.aweme.emoji.similaremoji.SimilarEmojiStruct;
import com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApi;
import com.ss.android.ugc.aweme.emoji.utils.EmojiApiUtil;
import com.ss.android.ugc.aweme.emoji.utils.EmojiColumnsHelper;
import com.ss.android.ugc.aweme.im.service.IIMInternalService;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.service.IImEmojiService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.ALambdaS91S0210000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes29.dex */
public final class EmojiDetailDialogNew extends EmojiBottomSheetDialog {
    public static final int PANEL_MIDDLE_HEIGHT;
    public static final int SCREEN_HEIGHT;
    public BottomSheetBehavior<View> behavior;
    public final List<C1739470vG2> data;
    public boolean emojiDescVisible;
    public boolean enableSimilar;
    public int lastLongPreviewPos;
    public final EmojiDetailParams params;
    public final PopHelper popHelper;
    public final Lazy recyclerView$delegate;
    public final Lazy rvContainer$delegate;
    public String searchLogId;
    public C1739460vG1 similarAdapter;
    public long startShowTime;
    public static final Companion Companion = new Companion();
    public static final Integer[] similarStickerTypes = {13, 14, 2, 18, 19};

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public int getLayouId() {
        return R.layout.__res_0x7f0d0f6b;
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final C0BCF getSimilarEmojiClickListener() {
        return new C0BCF() { // from class: X.0vG3
            @Override // X.C0BCF
            public final void LIZ(View v, SimilarEmojiStruct similarEmojiStruct, int i) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(similarEmojiStruct, "similarEmojiStruct");
                if (similarEmojiStruct.getSticker() == null) {
                    return;
                }
                this.LIZ.getRvContainer().setLongClick(i);
                this.LIZ.getRvContainer().LIZIZ(true, v, similarEmojiStruct, i, "long_press");
            }

            @Override // X.C0BCF
            public final void LIZIZ(View v, SimilarEmojiStruct similarEmojiStruct, int i) {
                Intrinsics.checkNotNullParameter(v, "v");
                Intrinsics.checkNotNullParameter(similarEmojiStruct, "similarEmojiStruct");
                if (similarEmojiStruct.getSticker() == null) {
                    return;
                }
                EmojiDetailDialogNew emojiDetailDialogNew = this.LIZ;
                EmojiDetailParams emojiDetailParams = emojiDetailDialogNew.params;
                int i2 = emojiDetailParams.LIZLLL;
                if (1 == i2) {
                    emojiDetailDialogNew.getRvContainer().LIZIZ(true, v, similarEmojiStruct, i, "single_click");
                    return;
                }
                if (i2 != 0) {
                    return;
                }
                Function5<? super BaseEmoji, ? super Author, ? super Long, ? super Integer, ? super String, Unit> function5 = emojiDetailParams.LJJII;
                if (function5 != null) {
                    BaseEmoji baseEmoji = new BaseEmoji();
                    baseEmoji.LIZLLL = similarEmojiStruct.getSticker();
                    function5.invoke(baseEmoji, similarEmojiStruct.getAuthor(), Long.valueOf(this.LIZ.params.LJFF), Integer.valueOf(i), this.LIZ.searchLogId);
                }
                this.LIZ.dismiss();
            }
        };
    }

    private final RecyclerView getRecyclerView() {
        return (RecyclerView) this.recyclerView$delegate.getValue();
    }

    public final SimilarEmojiContainer getRvContainer() {
        return (SimilarEmojiContainer) this.rvContainer$delegate.getValue();
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog, com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        String strValueOf = String.valueOf(System.currentTimeMillis() - this.startShowTime);
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        EmojiBusinessMobHelper.LJIIZILJ(strValueOf, "leave_emoji_detail_panel", getMobParams());
    }

    static {
        int screenHeight = ScreenUtils.getScreenHeight(C1740710vI2.LIZJ());
        SCREEN_HEIGHT = screenHeight;
        PANEL_MIDDLE_HEIGHT = (int) (screenHeight * 0.8d);
    }

    private final HashMap<String, String> getMobParams() {
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        HashMap<String, String> map = new HashMap<>();
        EmojiDetailParams.Scene scene = this.params.LJJIFFI;
        if (scene == EmojiDetailParams.Scene.IM) {
            str = "chat";
        } else if (scene == EmojiDetailParams.Scene.COMMENT) {
            str = UGCMonitor.EVENT_COMMENT;
        } else {
            str = "default";
        }
        map.put(Scene.SCENE_SERVICE, str);
        EmojiDetailParams emojiDetailParams = this.params;
        if (emojiDetailParams.LIZLLL == 0) {
            z = true;
        } else {
            z = false;
        }
        String str6 = "";
        if (!z ? (str2 = emojiDetailParams.LJIILIIL) == null : (str2 = emojiDetailParams.LJIIL) == null) {
            str2 = "";
        }
        map.put("enter_from", str2);
        String str7 = "0";
        if (Intrinsics.areEqual(this.params.LJIIJ, "private")) {
            EmojiDetailParams emojiDetailParams2 = this.params;
            String str8 = emojiDetailParams2.LJJIIZI;
            HashMap<String, String> map2 = emojiDetailParams2.LJJIJL;
            if (map2 == null || (str3 = map2.get("conversation_id")) == null) {
                str3 = "0";
            }
            str5 = "0";
            str7 = str8;
            str6 = "private";
            str4 = str5;
        } else if (!Intrinsics.areEqual(this.params.LJIIJ, "group")) {
            str3 = "";
            str4 = "";
            str7 = "";
            str5 = "";
        } else {
            HashMap<String, String> map3 = this.params.LJJIJL;
            if (map3 == null || (str4 = map3.get("group_category")) == null) {
                str4 = "0";
            }
            HashMap<String, String> map4 = this.params.LJJIJL;
            if (map4 == null || (str5 = map4.get("group_user_cnt")) == null) {
                str5 = "0";
            }
            HashMap<String, String> map5 = this.params.LJJIJL;
            if (map5 == null || (str3 = map5.get("conversation_id")) == null) {
                str3 = "0";
            }
            str6 = "group";
        }
        map.put("chat_type", str6);
        map.put("conversation_id", str3);
        map.put("to_user_id", str7);
        map.put("group_category", str4);
        map.put("group_user_cnt", str5);
        return map;
    }

    @Override // com.ss.android.ugc.aweme.emoji.store.view.EmojiBottomSheetDialog
    public void initView() {
        C1739460vG1 c1739460vG1 = new C1739460vG1(this.params, new ALambdaS865S0100000_34(this, 69), getSimilarEmojiClickListener(), new ALambdaS918S0100000_34(this, 22));
        c1739460vG1.LLLLLIL(getContext().getString(R.string.__res_0x7f112af6));
        c1739460vG1.setShowFooter(false);
        this.similarAdapter = c1739460vG1;
        RecyclerView recyclerView = getRecyclerView();
        recyclerView.setItemAnimator(null);
        recyclerView.setLayoutManager(new LinearLayoutManager(recyclerView.getContext(), 1, false));
        C1739460vG1 c1739460vG12 = this.similarAdapter;
        if (c1739460vG12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("similarAdapter");
            c1739460vG12 = null;
        }
        recyclerView.setAdapter(c1739460vG12);
        List<C1739470vG2> list = this.data;
        C1739470vG2 c1739470vG2 = new C1739470vG2(0);
        c1739470vG2.LIZIZ = this.params;
        list.add(c1739470vG2);
        C1739460vG1 c1739460vG13 = this.similarAdapter;
        if (c1739460vG13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("similarAdapter");
            c1739460vG13 = null;
        }
        c1739460vG13.setData(this.data);
        SimilarEmojiContainer rvContainer = getRvContainer();
        RecyclerView recyclerView2 = getRecyclerView();
        PopHelper popHelper = this.popHelper;
        EmojiDetailParams params = this.params;
        rvContainer.getClass();
        Intrinsics.checkNotNullParameter(recyclerView2, "recyclerView");
        Intrinsics.checkNotNullParameter(popHelper, "popHelper");
        Intrinsics.checkNotNullParameter(params, "params");
        rvContainer.a = recyclerView2;
        rvContainer.b = popHelper;
        rvContainer.c = params;
        ViewParent parent = rvContainer.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        EmojiDetailParams emojiDetailParams = this.params;
        int i = emojiDetailParams.LIZJ;
        if (i == 0) {
            i = 2;
        }
        if (emojiDetailParams.LJIILJJIL && ArraysKt___ArraysKt.contains((int[]) IMEmojiSimilarAllowListSetting.LIZIZ.getValue(), i) && this.params.LJJIIZ) {
            this.enableSimilar = true;
            int i2 = PANEL_MIDDLE_HEIGHT;
            setRootHeight(i2);
            tryFixHeight(i2);
            fetchSimilarEmojis(i);
        }
        if (PlatformAbility.LIZIZ.getPad().LIZ()) {
            BreakPointConfig breakPointConfig = new BreakPointConfig(getContext());
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0vG4
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    SimilarEmojiContainer rvContainer2 = this.a.getRvContainer();
                    PopHelper popHelper2 = rvContainer2.b;
                    PopHelper popHelper3 = null;
                    if (popHelper2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("popHelper");
                        popHelper2 = null;
                    }
                    if (popHelper2.LJIILLIIL().isShowing()) {
                        PopHelper popHelper4 = rvContainer2.b;
                        if (popHelper4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("popHelper");
                        } else {
                            popHelper3 = popHelper4;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(popHelper3.LJIILLIIL());
                    }
                    this.a.dismiss();
                }
            };
            duxWindowAdaptManager.getClass();
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS707S0100000_19(DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener), 12));
        }
        this.startShowTime = System.currentTimeMillis();
        Lazy lazy = EmojiBusinessMobHelper.LIZ;
        EmojiBusinessMobHelper.LJIIZILJ(null, "emoji_detail_panel_show", getMobParams());
    }

    private final void setRootHeight(int i) {
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.root_view).getLayoutParams();
        layoutParams.height = i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.root_view), layoutParams);
    }

    private final void tryFixHeight(int i) {
        BottomSheetBehavior bottomSheetBehaviorFrom;
        View viewFindViewById = findViewById(R.id.ehu);
        if (viewFindViewById != null && (bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById)) != null) {
            bottomSheetBehaviorFrom.setPeekHeight(i);
            bottomSheetBehaviorFrom.setState(3);
            bottomSheetBehaviorFrom.setSkipCollapsed(true);
        }
    }

    public final void resizeRootHeight(boolean z) {
        float fDip2Px;
        if (this.enableSimilar) {
            return;
        }
        if (z) {
            fDip2Px = UIUtils.dip2Px(getContext(), 290.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(getContext(), 264.0f);
        }
        setRootHeight((int) fDip2Px);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public EmojiDetailDialogNew(EmojiDetailParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Context context = params.LIZ;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("context");
            context = null;
        }
        super(context);
        this.params = params;
        this.rvContainer$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 71));
        this.recyclerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 70));
        this.data = new ArrayList();
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.popHelper = new PopHelper(context2);
        this.lastLongPreviewPos = -1;
        this.searchLogId = "";
    }

    public final List<C1739470vG2> transformSimilarRsp(List<SimilarEmojiStruct> list) {
        Emoji sticker;
        int iLIZJ = EmojiColumnsHelper.LIZJ();
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = CollectionsKt__CollectionsKt.getIndices(list).iterator();
        while (it.hasNext()) {
            int iNextInt = ((IntIterator) it).nextInt();
            if (iNextInt % iLIZJ == 0) {
                ArrayList arrayList2 = new ArrayList();
                for (int i = 0; i < iLIZJ; i++) {
                    int i2 = iNextInt + i;
                    if (i2 >= 0 && i2 < size) {
                        SimilarEmojiStruct similarEmojiStruct = list.get(i2);
                        Author author = similarEmojiStruct.getAuthor();
                        if (author != null && (sticker = similarEmojiStruct.getSticker()) != null) {
                            sticker.setAuthorId(author.getSecUid());
                        }
                        arrayList2.add(similarEmojiStruct);
                    }
                }
                C1739470vG2 c1739470vG2 = new C1739470vG2(1);
                c1739470vG2.LIZIZ = this.params;
                c1739470vG2.LIZJ = arrayList2;
                arrayList.add(c1739470vG2);
            }
        }
        return arrayList;
    }

    public static final class Companion {
        /* JADX WARN: Multi-variable type inference failed */
        public static void LIZ(EmojiDetailParams params) {
            boolean z;
            T t2;
            LifecycleOwner lifecycleOwner;
            String str;
            Intrinsics.checkNotNullParameter(params, "params");
            if (params.LIZLLL == 0) {
                z = true;
            } else {
                z = false;
            }
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (z) {
                t2 = "chat";
            } else {
                String str2 = params.LJIILIIL;
                t2 = str2;
                if (str2 == null) {
                    t2 = "";
                }
            }
            objectRef.element = t2;
            if (ABIMEmojiMobOpt.LIZ() && ((str = params.LJIIL) == null || str.length() == 0)) {
                String str3 = params.LJIIL;
                T t3 = str3;
                if (str3 == null) {
                    t3 = objectRef.element;
                }
                objectRef.element = t3;
            }
            params.LJIIZILJ = new ALambdaS91S0210000_34(params, (EmojiDetailParams) z, (boolean) objectRef, (Ref.ObjectRef<String>) 1);
            if (params.LIZJ == 19) {
                EmojiApi emojiApi = (EmojiApi) PlatformAbility.LIZIZ.getNetwork().LIZ(EmojiApi.class, "https://webcast.amemv.com/");
                if (emojiApi != null) {
                    emojiApi.getUserEmojiInfo(Long.valueOf(params.LIZIZ.getId()), Long.valueOf(params.LJIJ), params.LIZIZ.getAuthorId()).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(params, 19), 13));
                    return;
                }
                return;
            }
            IIMInternalService.Companion.getClass();
            IImEmojiService emojiService = C1844710xzm.LIZ().getEmojiService();
            EmojiDetailDialogNew emojiDetailDialogNew = new EmojiDetailDialogNew(params);
            WeakReference<LifecycleOwner> weakReference = params.LJJIIJZLJL;
            if (weakReference != null) {
                lifecycleOwner = weakReference.get();
            } else {
                lifecycleOwner = null;
            }
            emojiService.LJIJ(emojiDetailDialogNew, lifecycleOwner);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(emojiDetailDialogNew);
        }
    }

    private final void fetchSimilarEmojis(int i) {
        String str;
        String str2;
        List<String> urlList;
        UrlModel urlModel;
        List<String> urlList2;
        String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailDialogNew$fetchSimilarEmojis$provider$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }).second;
        int i2 = this.params.LIZLLL;
        if (i2 == 0) {
            str = "im";
        } else if (1 == i2) {
            str = UGCMonitor.EVENT_COMMENT;
        } else {
            str = "";
        }
        C1739460vG1 c1739460vG1 = this.similarAdapter;
        String uri = null;
        if (c1739460vG1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("similarAdapter");
            c1739460vG1 = null;
        }
        c1739460vG1.showLoadMoreLoading();
        UrlModel urlModel2 = this.params.LJI;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null && !urlList.isEmpty() && (urlModel = this.params.LJI) != null && (urlList2 = urlModel.getUrlList()) != null) {
            str2 = urlList2.get(0);
        } else {
            str2 = null;
        }
        User userLIZ = C1857550yKU.LIZ();
        EmojiApi emojiApi = EmojiApiUtil.LIZ;
        EmojiDetailParams emojiDetailParams = this.params;
        long j = emojiDetailParams.LJIILL;
        long j2 = emojiDetailParams.LJIILLIIL;
        long j3 = emojiDetailParams.LJFF;
        UrlModel urlModel3 = emojiDetailParams.LJI;
        if (urlModel3 != null) {
            uri = urlModel3.getUri();
        }
        int gender = userLIZ.getGender();
        int i3 = userLIZ.recommendAgeStage;
        EmojiDetailParams emojiDetailParams2 = this.params;
        emojiApi.getSimilarEmoji(str3, i, str, j, j2, j3, uri, str2, gender, i3, emojiDetailParams2.LJJIJ, emojiDetailParams2.LJJIJIIJI, emojiDetailParams2.LJJIJIIJIL).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 20), 13), new AConsumerS121S0100000_34(new ALambdaS918S0100000_34(this, 21), 13));
    }
}
