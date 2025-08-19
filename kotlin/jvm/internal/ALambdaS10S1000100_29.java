package kotlin.jvm.internal;

import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.memories.utils.MemoriesPlayerMob;
import com.ss.android.ugc.aweme.sticker.repository.params.DataInfos;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategory;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryData;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplateCategoryResp;
import com.ss.android.ugc.aweme.sticker.repository.params.GenericTemplatePanelData;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppCoverGenericTemplateService;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes24.dex */
public class ALambdaS10S1000100_29 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS10S1000100_29 aLambdaS10S1000100_29, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = aLambdaS10S1000100_29.s0;
        MemoriesPlayerMob.LJIILIIL(!zBooleanValue ? 1 : 0, System.currentTimeMillis() - aLambdaS10S1000100_29.j1, str, zBooleanValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS10S1000100_29 aLambdaS10S1000100_29, Object obj) {
        List<CKGenericTemplateModel> arrayList;
        List<GenericTemplateCategory> categories;
        Object next;
        GenericTemplateCategoryData genericTemplateCategoryData;
        GenericTemplateCategoryData genericTemplateCategoryData2;
        DataInfos data_infos;
        GenericTemplateCategoryResp it = (GenericTemplateCategoryResp) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.getStatus_code() == 0) {
            List<GenericTemplateCategoryData> data = it.getData();
            DataInfos data_infos2 = null;
            if (data != null && (genericTemplateCategoryData2 = (GenericTemplateCategoryData) CollectionsKt___CollectionsKt.firstOrNull((List) data)) != null && (data_infos = genericTemplateCategoryData2.getData_infos()) != null) {
                arrayList = data_infos.getTemplate_list();
            } else {
                arrayList = null;
            }
            GenericTemplatePanelData genericTemplatePanelData = (GenericTemplatePanelData) ((LinkedHashMap) AppCoverGenericTemplateService.LJI).get(aLambdaS10S1000100_29.s0);
            if (genericTemplatePanelData != null && (categories = genericTemplatePanelData.getCategories()) != null) {
                long j = aLambdaS10S1000100_29.j1;
                Iterator<T> it2 = categories.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = it2.next();
                        if (((GenericTemplateCategory) next).getId() == j) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                GenericTemplateCategory genericTemplateCategory = (GenericTemplateCategory) next;
                if (genericTemplateCategory != null) {
                    List<GenericTemplateCategoryData> data2 = it.getData();
                    if (data2 != null && (genericTemplateCategoryData = (GenericTemplateCategoryData) CollectionsKt___CollectionsKt.firstOrNull((List) data2)) != null) {
                        data_infos2 = genericTemplateCategoryData.getData_infos();
                    }
                    genericTemplateCategory.setData_infos(data_infos2);
                }
            }
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            return Observable.just(arrayList);
        }
        return Observable.just(new ArrayList());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS10S1000100_29(String str, long j, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.j1 = j;
    }
}
