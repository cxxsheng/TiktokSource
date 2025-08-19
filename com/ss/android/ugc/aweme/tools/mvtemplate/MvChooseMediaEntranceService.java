package com.ss.android.ugc.aweme.tools.mvtemplate;

import X.C0RK2;
import X.C0TRM;
import X.C2268221DjV;
import X.C430610Gno;
import X.C434060GtN;
import X.C739390Ssg;
import X.InterfaceC433860Gt3;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvServiceImpl;
import com.ss.android.ugc.aweme.tools.mvtemplate.action.XiguaEnterAlbumAction;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes2.dex */
public final class MvChooseMediaEntranceService {
    public static final /* synthetic */ int LIZ = 0;

    public static Bundle LIZ(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle.containsKey("mv_source")) {
            bundle2.putString("mv_source", bundle.getString("mv_source"));
        }
        if (bundle.containsKey("mv_enter_method")) {
            bundle2.putString("mv_enter_method", bundle.getString("mv_enter_method"));
        }
        if (bundle.containsKey("mv_click_start_time")) {
            bundle2.putLong("mv_click_start_time", bundle.getLong("mv_click_start_time"));
        }
        if (bundle.containsKey("extra_bind_mv_id")) {
            bundle2.putString("Key_mv_id", bundle.getString("extra_bind_mv_id"));
        }
        if (bundle.containsKey("quick_flash_sticker_id")) {
            bundle2.putString("quick_flash_sticker_id", bundle.getString("quick_flash_sticker_id"));
        }
        if (bundle.containsKey("quick_flash_text_info")) {
            bundle2.putString("quick_flash_text_info", bundle.getString("quick_flash_text_info"));
        }
        if (bundle.containsKey("flash_style_type")) {
            bundle2.putInt("flash_style_type", bundle.getInt("flash_style_type"));
        }
        if (bundle.containsKey("extra_mv_loki_id")) {
            bundle2.putString("Key_mv_loki_id", bundle.getString("extra_mv_loki_id"));
        }
        return bundle2;
    }

    public static void LIZIZ(ShortVideoContext shortVideoContext, String str) {
        if (TextUtils.equals("item_refuse_button", shortVideoContext.getEditReportModel().getShootWay())) {
            CreativeMonitorExperiment.LJII("shoot", new ALambdaS135S1100000_9(shortVideoContext, str, 80));
        }
    }

    public static void LIZJ(Activity context, Intent intent, RecordConfig config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!((IExternalService) ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).ensureReady()).publishService().isPublishable()) {
            CreativeStyleToastFactory.LIZJ(context.getApplicationContext(), C739390Ssg.LIZJ(R.string.__res_0x7f1105cc));
            return;
        }
        C0TRM.LJIIIIZZ(intent);
        Parcelable parcelableCreateShortVideoContextFromIntent = C2268221DjV.LIZ().LJIILLIIL().createShortVideoContextFromIntent(intent);
        Intrinsics.checkNotNull(parcelableCreateShortVideoContextFromIntent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
        C0RK2 c0rk2 = C0RK2.LIZ;
        XiguaEnterAlbumAction xiguaEnterAlbumAction = new XiguaEnterAlbumAction(context, (ShortVideoContext) parcelableCreateShortVideoContextFromIntent, config);
        c0rk2.getClass();
        xiguaEnterAlbumAction.LIZ();
    }

    public static void LIZLLL(final Context context, final NewMvItem mvItem, final Bundle extras) {
        final View view = null;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mvItem, "mvItem");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intent intent = new Intent();
        intent.putExtras(extras);
        C0TRM.LJIIIIZZ(intent);
        Parcelable parcelableCreateShortVideoContextFromIntent = C2268221DjV.LIZ().LJIILLIIL().createShortVideoContextFromIntent(intent);
        Intrinsics.checkNotNull(parcelableCreateShortVideoContextFromIntent, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.ShortVideoContext");
        final ShortVideoContext shortVideoContext = (ShortVideoContext) parcelableCreateShortVideoContextFromIntent;
        LIZIZ(shortVideoContext, String.valueOf(mvItem.getId()));
        final Activity activityLIZ = C430610Gno.LIZ(context);
        C434060GtN.LIZ(activityLIZ, new InterfaceC433860Gt3() { // from class: X.0GrG
            @Override // X.InterfaceC433860Gt3
            public final void LIZ() {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f1166c4, context.getApplicationContext());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v53, types: [T, java.lang.Boolean] */
            @Override // X.InterfaceC433860Gt3
            public final void LIZIZ() {
                EditReportModel editReportModel;
                C432630Gr4.LIZJ(new MvServiceImpl(shortVideoContext));
                NewMvItem newMvItem = mvItem;
                ArrayList arrayList = new ArrayList();
                arrayList.add(newMvItem);
                C432830GrO.LIZJ(arrayList);
                Intent intent2 = new Intent();
                intent2.putExtra("key_position", 0);
                intent2.putExtra("key_release_mvservice", true);
                intent2.putExtra("enable_mv_detail_slide", false);
                intent2.putStringArrayListExtra("Key_challenge_id", mvItem.getChallengeIds());
                String shootWay = null;
                if (extras.containsKey("enable_mv_detail_slide_guide")) {
                    intent2.putExtra("enable_mv_detail_slide_guide", extras.getBoolean("enable_mv_detail_slide_guide"));
                }
                if (extras.containsKey("key_show_collect_layout")) {
                    intent2.putExtra("key_show_collect_layout", extras.getBoolean("key_show_collect_layout"));
                }
                if (extras.containsKey("mv_source")) {
                    intent2.putExtra("mv_source", extras.getString("mv_source"));
                }
                if (extras.containsKey("mv_enter_method")) {
                    intent2.putExtra("mv_enter_method", extras.getString("mv_enter_method"));
                }
                if (extras.containsKey("present_album")) {
                    intent2.putExtra("present_album", extras.getInt("present_album"));
                }
                if (extras.containsKey("prefered_pick_btn_title")) {
                    intent2.putExtra("prefered_pick_btn_title", extras.getString("prefered_pick_btn_title"));
                }
                if (extras.containsKey("activity_video_type")) {
                    intent2.putExtra("activity_video_type", extras.getInt("activity_video_type"));
                }
                if (extras.containsKey("activity_extra_json")) {
                    intent2.putExtra("activity_extra_json", extras.getString("activity_extra_json"));
                }
                if (extras.containsKey("activity_mob_json")) {
                    intent2.putExtra("activity_mob_json", extras.getString("activity_mob_json"));
                }
                if (extras.containsKey("quick_flash_sticker_id")) {
                    intent2.putExtra("quick_flash_sticker_id", extras.getString("quick_flash_sticker_id"));
                }
                if (extras.containsKey("quick_flash_text_info")) {
                    intent2.putExtra("quick_flash_text_info", extras.getString("quick_flash_text_info"));
                }
                if (extras.containsKey("flash_style_type")) {
                    intent2.putExtra("flash_style_type", extras.getInt("flash_style_type"));
                }
                if (extras.containsKey("enter_from")) {
                    intent2.putExtra("enter_from", extras.getString("enter_from"));
                }
                Bundle bundle = extras;
                ShortVideoContext shortVideoContext2 = shortVideoContext;
                if (shortVideoContext2 != null && (editReportModel = shortVideoContext2.getEditReportModel()) != null) {
                    shootWay = editReportModel.getShootWay();
                }
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                if (((Boolean) callScope.getCallResult().value).booleanValue() && Intrinsics.areEqual(shootWay, "feed_card_mv_detail")) {
                    if (bundle.containsKey("enter_from")) {
                        intent2.putExtra("enter_from", bundle.getString("enter_from"));
                    }
                    if (bundle.containsKey("gold_amount")) {
                        intent2.putExtra("gold_amount", bundle.getString("gold_amount"));
                    }
                    if (bundle.containsKey("task_key")) {
                        intent2.putExtra("task_key", bundle.getString("task_key"));
                    }
                    intent2.putExtra("shoot_way", shootWay);
                    if (bundle.containsKey("rapid_task_id")) {
                        intent2.putExtra("task_id", "rapid_task_id");
                    }
                    if (bundle.containsKey("rapid_task_name")) {
                        intent2.putExtra("task_name", "rapid_task_name");
                    }
                }
                Activity activity = activityLIZ;
                if (activity != null) {
                    C1297070jkU.LIZ(activity, intent2, view);
                }
            }
        });
    }
}
