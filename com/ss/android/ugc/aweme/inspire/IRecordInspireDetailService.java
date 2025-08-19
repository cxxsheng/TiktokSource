package com.ss.android.ugc.aweme.inspire;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AiPortraitModelListResponse;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.inspire.model.RecordInspireDetailParam;
import com.ss.android.ugc.aweme.rv.ICategory;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.TemplateResponseItem;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes2.dex */
public interface IRecordInspireDetailService {

    public static final class DefaultImpls {
    }

    void LJJIIZ(Function1 function1, String str, Function0 function0);

    void LJJIIZI();

    void LJJIJ(String str, String str2, String str3, String str4, Activity activity, RecordConfig recordConfig, String str5, ICategory iCategory, String str6, String str7, String str8);

    void LJJIJIIJI(FragmentActivity fragmentActivity, String str, String str2, String str3, String str4, AiPortraitModelListResponse aiPortraitModelListResponse);

    boolean LJJIJIIJIL();

    void LJJIJIL(String str, String str2, Activity activity, RecordConfig recordConfig, ICategory iCategory, String str3, String str4);

    void LJJIJL(String str, String str2, String str3, Activity activity, RecordConfig recordConfig, ICategory iCategory, String str4, String str5);

    boolean LJJIJLIJ(NewFaceStickerBean newFaceStickerBean, ICategory iCategory, String str, Activity activity, RecordConfig recordConfig, String str2, String str3, String str4, Aweme aweme, AiPortraitModelListResponse aiPortraitModelListResponse, String str5, String str6, String str7, boolean z);

    Boolean LJJIL(String str);

    boolean LJJIZ(NewFaceStickerBean newFaceStickerBean, ICategory iCategory, String str, Context context, RecordConfig recordConfig, String str2, String str3);

    boolean LJJJ(NewFaceStickerBean newFaceStickerBean, ICategory iCategory, String str, Activity activity, RecordConfig recordConfig, boolean z, String str2, String str3, String str4, Aweme aweme, AiPortraitModelListResponse aiPortraitModelListResponse, String str5, List<String> list, String str6, String str7);

    void LJJJI(Function2 function2, CKGenericTemplateModel cKGenericTemplateModel, Function0 function0);

    Boolean LJJJIL(long j);

    void LJJJJ(TemplateResponseItem templateResponseItem, String str, String str2, Activity activity, RecordConfig recordConfig, ICategory iCategory, int i, int i2, String str3, String str4);

    boolean LJJJJI(String str, ICategory iCategory, String str2, Context context, RecordConfig recordConfig, String str3, String str4);

    void LJJJJIZL(String str, Function0<Unit> function0, Function0<Unit> function02);

    void backToInspire();

    void clearCoverCache();

    void cutSameApp(TemplateResponseItem templateResponseItem, String str, String str2, Activity activity);

    Effect findEffectById(String str);

    Object findTemplateById(String str, boolean z);

    Bitmap getDetailCoverByAid(String str);

    IRecordInspireListRepo getInspireRepo();

    boolean isCollectionChanged();

    boolean isEnterDetail();

    boolean isShootSame();

    void openInspireDetail(Context context, RecordInspireDetailParam recordInspireDetailParam);

    void preloadDetailCover(UrlModel urlModel, String str);

    void preloadTemplateStruct(String str, boolean z);

    void setCollectionChanged(boolean z);

    void updateInspireLogic(InspireLogicApi inspireLogicApi);

    void updateInspireRepo(IRecordInspireListRepo iRecordInspireListRepo);

    void updateShootSame();
}
