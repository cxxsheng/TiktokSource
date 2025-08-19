package com.ss.android.ugc.gamora.recorder.text;

import X.C1020003s3;
import X.C1395410mJ6;
import X.C1G59;
import X.C740080Stn;
import X.C740110Stq;
import X.InterfaceC1395430mJ8;
import X.InterfaceC740100Stp;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.nativetext.NativeTextContentData;
import com.ss.android.ugc.aweme.setting.EnableInfiniNativeText;
import com.ss.android.ugc.aweme.setting.NativeTextPreLoadLimit;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.text.NativeTextMobHelper;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import java.util.ArrayList;
import java.util.List;
import java.util.TimeZone;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes10.dex */
public /* synthetic */ class RecordTextInputUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<NativeTextContentData, Unit> {
    public RecordTextInputUIComponent$sceneActions$1$2(Object obj) {
        super(1, obj, RecordTextInputUIComponent.class, "clickNext", "clickNext(Lcom/ss/android/ugc/aweme/nativetext/NativeTextContentData;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NativeTextContentData nativeTextContentData) {
        invoke2(nativeTextContentData);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(final NativeTextContentData p0) {
        Pair pair;
        String template_id;
        String title;
        int iMin;
        String template_id2;
        String title2;
        GenericTemplate genericTemplate;
        CKGenericTemplateModel genericTemplateModel;
        Intrinsics.checkNotNullParameter(p0, "p0");
        final RecordTextInputUIComponent recordTextInputUIComponent = (RecordTextInputUIComponent) this.receiver;
        String str = recordTextInputUIComponent.getState().LJJIFFI;
        int length = str.length();
        ArrayList arrayList = new ArrayList();
        final boolean z = !C1020003s3.LIZIZ(recordTextInputUIComponent.r);
        boolean zLandingToDiy = EnableInfiniNativeText.landingToDiy();
        String str2 = recordTextInputUIComponent.r;
        ArrayList arrayList2 = null;
        if (str2 != null) {
            Intrinsics.checkNotNull(str2);
            pair = TuplesKt.to(str2, -1);
        } else {
            List<GenericTemplate> list = recordTextInputUIComponent.v;
            if (list != null && !list.isEmpty()) {
                int size = list.size();
                int iNextInt = Random.Default.nextInt(0, Math.min(size, 3));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("randomTemplateId total ");
                sb.append(size);
                sb.append(" random: ");
                sb.append(iNextInt);
                String msg = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C1G59.LJIILJJIL(C740110Stq.LIZIZ, "NativeTextMode", msg);
                CKGenericTemplateModel genericTemplateModel2 = list.get(iNextInt).getGenericTemplateModel();
                if (genericTemplateModel2 != null) {
                    template_id = genericTemplateModel2.getTemplate_id();
                } else {
                    template_id = null;
                }
                pair = TuplesKt.to(template_id, Integer.valueOf(iNextInt));
            } else {
                pair = TuplesKt.to(null, -1);
            }
        }
        String str3 = (String) pair.getFirst();
        int iIntValue = ((Number) pair.getSecond()).intValue();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("targetId: ");
        sb2.append(str3);
        String msg2 = StringBuilderCache.release(sb2);
        Intrinsics.checkNotNullParameter(msg2, "msg");
        C1G59.LJIILJJIL(C740110Stq.LIZIZ, "NativeTextMode", msg2);
        C740080Stn c740080Stn = NativeTextMobHelper.LIZIZ;
        c740080Stn.LIZ = System.currentTimeMillis();
        c740080Stn.LJ = length;
        if (length > 140 || str3 == null || str3.length() == 0 || (zLandingToDiy && !z)) {
            recordTextInputUIComponent.q1(p0, null);
            return;
        }
        String id = TimeZone.getDefault().getID();
        List<GenericTemplate> list2 = recordTextInputUIComponent.v;
        if (list2 == null || (genericTemplate = (GenericTemplate) CollectionsKt___CollectionsKt.getOrNull(list2, iIntValue)) == null || (genericTemplateModel = genericTemplate.getGenericTemplateModel()) == null || (title = genericTemplateModel.getTitle()) == null) {
            title = "";
        }
        arrayList.add(TuplesKt.to(str3, title));
        recordTextInputUIComponent.u = String.valueOf(System.currentTimeMillis());
        recordTextInputUIComponent.cD0(new ALambdaS848S0100000_17(recordTextInputUIComponent, 1318));
        String strLIZIZ = C1395410mJ6.LIZIZ(str);
        int iLimit = NativeTextPreLoadLimit.limit();
        ArrayList arrayList3 = new ArrayList();
        List<GenericTemplate> list3 = recordTextInputUIComponent.v;
        if (list3 != null) {
            iMin = list3.size();
        } else {
            iMin = 0;
        }
        if (iLimit != -1) {
            iMin = Math.min(iLimit, iMin);
        }
        if (iMin != 0 && strLIZIZ != null && strLIZIZ.length() != 0) {
            List<GenericTemplate> list4 = recordTextInputUIComponent.v;
            if (list4 != null) {
                int i = 0;
                for (Object obj : list4) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    GenericTemplate genericTemplate2 = (GenericTemplate) obj;
                    if (i < iMin && i != iIntValue) {
                        CKGenericTemplateModel genericTemplateModel3 = genericTemplate2.getGenericTemplateModel();
                        if (genericTemplateModel3 == null || (template_id2 = genericTemplateModel3.getTemplate_id()) == null) {
                            template_id2 = "";
                        }
                        CKGenericTemplateModel genericTemplateModel4 = genericTemplate2.getGenericTemplateModel();
                        if (genericTemplateModel4 == null || (title2 = genericTemplateModel4.getTitle()) == null) {
                            title2 = "";
                        }
                        arrayList3.add(TuplesKt.to(template_id2, title2));
                    }
                    i = i2;
                }
            }
            arrayList2 = arrayList3;
        }
        InterfaceC740100Stp interfaceC740100Stp = (InterfaceC740100Stp) recordTextInputUIComponent.p.getValue(recordTextInputUIComponent, RecordTextInputUIComponent.w[1]);
        String str4 = recordTextInputUIComponent.u;
        Intrinsics.checkNotNull(str4);
        Pair pair2 = TuplesKt.to(str3, title);
        Intrinsics.checkNotNull(id);
        interfaceC740100Stp.bJ0(str4, strLIZIZ, pair2, arrayList2, id, recordTextInputUIComponent.t0(), false, new InterfaceC1395430mJ8() { // from class: X.0Sto
            @Override // X.InterfaceC1395430mJ8
            public final void LIZ(NativeTextTemplateModel item, String sign) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(sign, "sign");
                if (!Intrinsics.areEqual(sign, recordTextInputUIComponent.u)) {
                    return;
                }
                item.getLocalPath();
                recordTextInputUIComponent.q1(p0, item);
                recordTextInputUIComponent.hideLoading();
            }

            @Override // X.InterfaceC1395430mJ8
            public final void onError(String error, String sign) {
                Intrinsics.checkNotNullParameter(error, "error");
                Intrinsics.checkNotNullParameter(sign, "sign");
                recordTextInputUIComponent.hideLoading();
                if (z) {
                    CreativeStyleToastFactory.LIZJ(C2274291DtI.LJFF(recordTextInputUIComponent), "生成失败，请重试");
                } else {
                    recordTextInputUIComponent.q1(p0, null);
                }
            }
        });
    }
}
