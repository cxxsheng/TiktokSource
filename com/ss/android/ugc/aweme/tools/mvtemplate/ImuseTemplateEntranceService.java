package com.ss.android.ugc.aweme.tools.mvtemplate;

import X.C0RZS;
import X.C0TRM;
import X.C2268221DjV;
import X.C433190Gry;
import X.C434060GtN;
import X.InterfaceC433860Gt3;
import Y.AConsumerS97S0100000_9;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.tools.cutsamemv.imuse.ImuseTemplateRequestImpl;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.CutsameDataItem;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.cutsame.CutSameThemeUtils;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS130S1200000_50;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS24S0500000_9;
import kotlin.jvm.internal.ALambdaS89S0400000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes2.dex */
public final class ImuseTemplateEntranceService {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(ShortVideoContext shortVideoContext, String str) {
        if (TextUtils.equals("item_refuse_button", shortVideoContext.getEditReportModel().getShootWay())) {
            CreativeMonitorExperiment.LJII("shoot", new ALambdaS135S1100000_9(shortVideoContext, str, 78));
        }
    }

    public static void LIZ(NewMvItem newMvItem, Bundle bundle) {
        String string;
        if (bundle == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (bundle.containsKey("challenge_id")) {
            String string2 = bundle.getString("challenge_id");
            Intrinsics.checkNotNull(string2);
            arrayList.add(string2);
        }
        if (bundle.containsKey("av_challenge_list") && (string = bundle.getString("av_challenge_list")) != null && !StringsKt__StringsKt.isBlank(string)) {
            arrayList.addAll(new Regex(Constants.ACCEPT_TIME_SEPARATOR_SP).split(string, 0));
        }
        ArrayList<String> challengeIds = newMvItem.getChallengeIds();
        if (challengeIds != null) {
            challengeIds.addAll(arrayList);
        }
    }

    public static void LIZJ(String str, Function1 function1, Function2 function2) {
        Lazy lazy = ImuseTemplateRequestImpl.LIZ;
        ImuseTemplateRequestImpl.LIZ(CollectionsKt__CollectionsJVMKt.listOf(str), 1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS97S0100000_9((Function1) new ALambdaS130S1200000_50(function2, (Function2<? super Integer, ? super String, Unit>) str, (String) function1, (Function1<? super NewMvItem, Unit>) 6), 96), new AConsumerS97S0100000_9((Function1) new ALambdaS135S1100000_9(function2, (Function2<? super Integer, ? super String, Unit>) str, (String) 79), 96));
    }

    public static void LJ(Activity activity, String mvId, Bundle bundle, final Function2 function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LIZJ(mvId, new ALambdaS89S0400000_9(activity, (Activity) bundle, (Bundle) null, (Function0<Unit>) function2, (Function2<? super Integer, ? super String, Unit>) 44), new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService$startTemplateChooseMedia$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                int iIntValue = num.intValue();
                String message = str;
                Intrinsics.checkNotNullParameter(message, "message");
                Function2<Integer, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(iIntValue), message);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJI(Activity activity, String mvId, Bundle extras, final Function2 function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(extras, "extras");
        LIZJ(mvId, new ALambdaS24S0500000_9(activity, (Activity) extras, (Bundle) null, (View) null, (Function0<Unit>) function2, (Function2<? super Integer, ? super String, Unit>) 13), new Function2<Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.tools.mvtemplate.ImuseTemplateEntranceService$startTemplateDetailActivity$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str) {
                int iIntValue = num.intValue();
                String message = str;
                Intrinsics.checkNotNullParameter(message, "message");
                Function2<Integer, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(Integer.valueOf(iIntValue), message);
                }
                return Unit.INSTANCE;
            }
        });
    }

    public static void LIZLLL(final Activity activity, final NewMvItem mvItem, final Bundle bundle, final Function0 function0, final Function2 function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvItem, "mvItem");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LIZ(mvItem, bundle);
        C433190Gry c433190Gry = C433190Gry.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startChooseMediaAlbumForCutsame, mvItem = ");
        sb.append(mvItem);
        ToolsLogUtil.i(c433190Gry, "ImuseTemplateEntranceService", StringBuilderCache.release(sb));
        C0RZS c0rzsLJIILLIIL = C2268221DjV.LIZ().LJIILLIIL();
        Intent intent = new Intent();
        intent.putExtras(bundle);
        C0TRM.LJIIIIZZ(intent);
        Parcelable parcelableCreateShortVideoContextFromIntent = c0rzsLJIILLIIL.createShortVideoContextFromIntent(intent);
        Intrinsics.checkNotNull(parcelableCreateShortVideoContextFromIntent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
        final ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableCreateShortVideoContextFromIntent;
        shortVideoContext.e6 = "feed_mv_detail";
        LIZIZ(shortVideoContext, "");
        C434060GtN.LIZ(activity, new InterfaceC433860Gt3() { // from class: X.0GrH
            @Override // X.InterfaceC433860Gt3
            public final void LIZ() {
                String string = activity.getApplicationContext().getString(R.string.__res_0x7f1166c4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), string);
                Function2<Integer, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(-2, string);
                }
            }

            @Override // X.InterfaceC433860Gt3
            public final void LIZIZ() {
                bundle.putStringArrayList("Key_challenge_id", mvItem.getChallengeIds());
                C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContext));
                CutsameDataItem cutsameDataItem = mvItem.getCutsameDataItem();
                if (cutsameDataItem != null && cutsameDataItem.isValidForNLETemplate()) {
                    CutSameThemeUtils.LJI(CutSameThemeUtils.LIZ, activity, mvItem, shortVideoContext, bundle, new BinderC756990Tfy(mvItem, shortVideoContext));
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                        return;
                    }
                    return;
                }
                Function2<Integer, String, Unit> function22 = function2;
                if (function22 == null) {
                    return;
                }
                function22.invoke(-3, C739390Ssg.LIZJ(R.string.__res_0x7f112c1b));
            }
        });
    }

    public static void LJFF(final Activity activity, final NewMvItem mvItem, final Bundle bundle, final View view, final Function0 function0, final Function2 function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvItem, "mvItem");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        LIZ(mvItem, bundle);
        C433190Gry c433190Gry = C433190Gry.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startTemplateDetailActivity, mvItem = ");
        sb.append(mvItem);
        ToolsLogUtil.i(c433190Gry, "ImuseTemplateEntranceService", StringBuilderCache.release(sb));
        C0RZS c0rzsLJIILLIIL = C2268221DjV.LIZ().LJIILLIIL();
        Intent intent = new Intent();
        Bundle extras = intent.getExtras();
        if (extras != null) {
            intent.putExtras(extras);
        }
        C0TRM.LJIIIIZZ(intent);
        Parcelable parcelableCreateShortVideoContextFromIntent = c0rzsLJIILLIIL.createShortVideoContextFromIntent(intent);
        Intrinsics.checkNotNull(parcelableCreateShortVideoContextFromIntent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
        final ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableCreateShortVideoContextFromIntent;
        LIZIZ(shortVideoContext, String.valueOf(mvItem.getId()));
        C434060GtN.LIZ(activity, new InterfaceC433860Gt3() { // from class: X.0GrA
            @Override // X.InterfaceC433860Gt3
            public final void LIZ() {
                String string = activity.getApplicationContext().getString(R.string.__res_0x7f1166c4);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                CreativeStyleToastFactory.LIZJ(activity.getApplicationContext(), string);
                Function2<Integer, String, Unit> function22 = function2;
                if (function22 != null) {
                    function22.invoke(-2, string);
                }
            }

            @Override // X.InterfaceC433860Gt3
            public final void LIZIZ() {
                C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContext));
                C432830GrO.LIZJ(CollectionsKt__CollectionsKt.arrayListOf(mvItem));
                Intent intent2 = new Intent();
                intent2.putExtra("key_position", 0);
                intent2.putExtra("key_release_mvservice", true);
                intent2.putExtra("enable_mv_detail_slide", false);
                intent2.putStringArrayListExtra("Key_challenge_id", mvItem.getChallengeIds());
                if (bundle.containsKey("enable_mv_detail_slide_guide")) {
                    intent2.putExtra("enable_mv_detail_slide_guide", bundle.getBoolean("enable_mv_detail_slide_guide"));
                }
                if (bundle.containsKey("key_show_collect_layout")) {
                    intent2.putExtra("key_show_collect_layout", bundle.getBoolean("key_show_collect_layout"));
                }
                if (bundle.containsKey("mv_source")) {
                    intent2.putExtra("mv_source", bundle.getString("mv_source"));
                }
                if (bundle.containsKey("mv_enter_method")) {
                    intent2.putExtra("mv_enter_method", bundle.getString("mv_enter_method"));
                }
                if (bundle.containsKey("group_id")) {
                    intent2.putExtra("group_id", bundle.getString("group_id"));
                }
                if (bundle.containsKey("shoot_way")) {
                    intent2.putExtra("shoot_way", bundle.getString("shoot_way"));
                }
                if (bundle.containsKey("mv_entrance")) {
                    intent2.putExtra("mv_entrance", bundle.getString("mv_entrance"));
                }
                if (bundle.containsKey("content_type")) {
                    intent2.putExtra("content_type", bundle.getString("content_type"));
                }
                C1297070jkU.LIZ(activity, intent2, view);
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        });
    }
}
