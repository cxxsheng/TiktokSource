package com.ss.android.ugc.aweme.album.api.impl;

import X.C0GJP;
import X.C0GOW;
import X.C0RXB;
import X.C0UAS;
import X.C1289670jYY;
import X.C1879630yu6;
import X.C1G59;
import X.C20844016ah;
import X.C2268221DjV;
import X.C418110GKw;
import X.C421990GZu;
import X.C676260QXt;
import X.C677850Qbc;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationQueueMobParams;
import com.ss.android.ugc.aweme.aicreation.AILoraScene;
import com.ss.android.ugc.aweme.aicreation.AIType;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aicreation.IAICreationService;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageCheckResult;
import com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraImageChecker;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraBusinessParams;
import com.ss.android.ugc.aweme.aicreation.lora.model.AICreationLoraMobParams;
import com.ss.android.ugc.aweme.aigc.IAIGCMobService;
import com.ss.android.ugc.aweme.album.importpipeline.DefaultSchedules;
import com.ss.android.ugc.aweme.album.importpipeline.Tarot;
import com.ss.android.ugc.aweme.album.importpipeline.TarotV2;
import com.ss.android.ugc.aweme.album.model.ChooseMediaViewModel;
import com.ss.android.ugc.aweme.album.model.MyMediaModel;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessNotBlockingPickPic;
import com.ss.android.ugc.aweme.property.AICreationCreateProcessOpt;
import com.ss.android.ugc.aweme.property.AICreationLoraCamera;
import com.ss.android.ugc.aweme.property.AICreationLoraUploadConfig;
import com.ss.android.ugc.aweme.property.AICreationLoraUseTarotImageProcessing;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.ss.ugc.aweme.creative.CreativeRecommendMobModel;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS0S2911000_9;
import kotlin.jvm.internal.ALambdaS283S0300000_9;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreationLoraChosenResultImpl extends InfiniChosenResultImpl {
    public final ChooseMediaViewModel l;

    @Override // com.ss.android.ugc.aweme.album.api.impl.InfiniChosenResultImpl, X.C0QLQ
    public final void LIZ(final Intent data) {
        final Effect effect;
        int i;
        Intrinsics.checkNotNullParameter(data, "data");
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
        }
        this.g = null;
        final ArrayList arrayList = new ArrayList();
        ArrayList parcelableArrayListExtra = data.getParcelableArrayListExtra("key_choose_media_data");
        if (parcelableArrayListExtra == null) {
            parcelableArrayListExtra = new ArrayList();
        }
        arrayList.addAll(parcelableArrayListExtra);
        final String stringExtra = data.getStringExtra("ai_creation_queue_sticker_id");
        Parcelable parcelableExtra = data.getParcelableExtra("ai_creation_queue_effect");
        if (parcelableExtra instanceof Effect) {
            effect = (Effect) parcelableExtra;
        } else {
            effect = null;
        }
        final String stringExtra2 = data.getStringExtra("ai_creation_queue_tab_name");
        final ShortVideoContext shortVideoContext = (ShortVideoContext) data.getParcelableExtra("key_short_video_context");
        final boolean booleanExtra = data.getBooleanExtra("ai_creation_lora_appending_image", false);
        final List stringArrayListExtra = data.getStringArrayListExtra("ai_creation_lora_checked_paths");
        if (stringArrayListExtra == null) {
            stringArrayListExtra = CollectionsKt__CollectionsKt.emptyList();
        }
        final int intExtra = data.getIntExtra("key_media_select_min_count", AICreationLoraUploadConfig.LIZ().LIZIZ());
        int intExtra2 = data.getIntExtra("key_media_select_max_count", AICreationLoraUploadConfig.LIZ().LIZ());
        final Parcelable parcelableExtra2 = data.getParcelableExtra("ai_creation_lora_business_params");
        final AICreationLoraMobParams aICreationLoraMobParams = (AICreationLoraMobParams) data.getParcelableExtra("ai_creation_lora_mob_params");
        if (arrayList.size() > AICreationLoraUploadConfig.LIZ().LIZ()) {
            Activity activity = this.a;
            C677850Qbc c677850Qbc = new C677850Qbc();
            c677850Qbc.LIZ.LIZ = this.a.getString(R.string.__res_0x7f1103dc, Integer.valueOf(intExtra2));
            c677850Qbc.LIZ.LIZJ = new C676260QXt(48, 0.0d, 6);
            CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
            return;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            MediaModel mediaModel = (MediaModel) it.next();
            Tarot tarot = this.h;
            if (tarot != null) {
                Uri uri = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                i = 1;
                tarot.LIZ(1, uri);
            } else {
                i = 1;
            }
            TarotV2 tarotV2 = this.i;
            if (tarotV2 != null) {
                Uri uri2 = Uri.parse(mediaModel.getFileLocalUriPath());
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
                tarotV2.LIZ(i, uri2);
            }
        }
        C1G59.LJIILJJIL(C0UAS.LIZIZ, "AICreationLoraChosenResultImpl", "start waitForSyncResult. ");
        DefaultSchedules.LIZ().execute(new Runnable() { // from class: com.ss.android.ugc.aweme.album.api.impl.AICreationLoraChosenResultImpl$doTarotChosenResult$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                List<C1879630yu6> arrayList2;
                C1879630yu6 next;
                String strLIZ;
                try {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    AICreationLoraChosenResultImpl aICreationLoraChosenResultImpl = this;
                    Tarot tarot2 = aICreationLoraChosenResultImpl.h;
                    if (tarot2 != null) {
                        arrayList2 = tarot2.LJII();
                    } else {
                        TarotV2 tarotV22 = aICreationLoraChosenResultImpl.i;
                        if (tarotV22 != null) {
                            arrayList2 = tarotV22.LJIIIZ();
                        } else {
                            arrayList2 = new ArrayList<>();
                        }
                    }
                    ArrayList arrayList3 = new ArrayList();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C0UAS c0uas = C0UAS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("waitForSyncResult waited ");
                    sb.append(jCurrentTimeMillis2);
                    C1G59.LJIILJJIL(c0uas, "AICreationLoraChosenResultImpl", StringBuilderCache.release(sb));
                    if (arrayList2.size() >= arrayList.size()) {
                        int i2 = 0;
                        for (Object obj : arrayList) {
                            int i3 = i2 + 1;
                            if (i2 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            MediaModel mediaModel2 = (MediaModel) obj;
                            Iterator<C1879630yu6> it2 = arrayList2.iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    next = it2.next();
                                    if (Intrinsics.areEqual(mediaModel2.getFileLocalUriPath(), C421990GZu.LIZ(next.LIZ.LIZ))) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            C1879630yu6 c1879630yu6 = next;
                            if (c1879630yu6 != null) {
                                Uri uri3 = c1879630yu6.LIZLLL().LIZJ;
                                if (uri3 == null || (strLIZ = C421990GZu.LIZ(uri3)) == null) {
                                    strLIZ = "";
                                }
                                arrayList3.add(strLIZ);
                            }
                            i2 = i3;
                        }
                    }
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S2911000_9((List) arrayList3, (List<String>) arrayList, (List<? extends MediaModel>) this, (AICreationLoraChosenResultImpl) data, (Intent) stringExtra, (String) effect, (Effect) booleanExtra, (boolean) stringArrayListExtra, (List<String>) intExtra, (int) parcelableExtra2, (Parcelable) aICreationLoraMobParams, (AICreationLoraMobParams) shortVideoContext, (ShortVideoContext) stringExtra2, (String) 0));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.al.api.im.AICreationLoraChosenResultImpl$doTarotChosenResult$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS0S2911000_9(e, (Exception) this, (AICreationLoraChosenResultImpl) data, (Intent) arrayList, (List<? extends MediaModel>) stringExtra, (String) effect, (Effect) booleanExtra, (boolean) stringArrayListExtra, (List<String>) intExtra, (int) parcelableExtra2, (Parcelable) aICreationLoraMobParams, (AICreationLoraMobParams) shortVideoContext, (ShortVideoContext) stringExtra2, (String) 1));
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AICreationLoraChosenResultImpl(Activity activity, LifecycleOwner lifecycleOwner, ChooseMediaViewModel chooseMediaViewModel) {
        super(activity, lifecycleOwner);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.l = chooseMediaViewModel;
    }

    public final void LJIIZILJ(final Intent intent, final List<? extends MediaModel> list, final String str, final Effect effect, final boolean z, final List<String> list2, final int i, final Parcelable parcelable, final AICreationLoraMobParams aICreationLoraMobParams, final ShortVideoContext shortVideoContext, final String str2, List<String> list3) {
        List listPlus;
        boolean z2;
        C1G59.LJIILJJIL(C418110GKw.LIZIZ, "AICreationLoraChosenResultImpl", "startLocalCheck: AI 创作写真参考图开始进行本地检测");
        if (((Boolean) AICreationLoraUseTarotImageProcessing.LIZ.getValue()).booleanValue() && list3 != null) {
            listPlus = CollectionsKt___CollectionsKt.plus((Collection) list2, (Iterable) list3);
            z2 = true;
        } else {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(FileAdapterUtils.LJIIJ((MediaModel) it.next()));
            }
            listPlus = CollectionsKt___CollectionsKt.plus((Collection) list2, (Iterable) arrayList);
            z2 = false;
        }
        AICreationLoraImageChecker.LIZIZ(this.a, listPlus, new IFetchEffectListener() { // from class: com.ss.android.ugc.aweme.album.api.impl.AICreationLoraChosenResultImpl$startLocalCheck$1
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final /* bridge */ /* synthetic */ void onSuccess(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS534S0200000_9(e, this.LIZ, 9));
            }
        }, "album", new C0GOW<List<? extends AICreationLoraImageCheckResult>>() { // from class: com.ss.android.ugc.aweme.album.api.impl.AICreationLoraChosenResultImpl$startLocalCheck$2
            @Override // X.C0GOW
            public final void onProgress(int i2, int i3) {
            }

            @Override // X.C0GOW
            public final void onStart() {
            }

            @Override // X.C0GOW
            public final void onError(Exception exc, Integer num) {
                ThreadExtensionKt.LIZLLL(0L, new ALambdaS283S0300000_9(exc, num, this, 3));
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.C0GOW
            public final void LIZ(List validIndices, List invalidIndices, List<? extends AICreationLoraImageCheckResult> list4, List<? extends AICreationLoraImageCheckResult> list5, String str3) {
                String shootEnterFrom;
                IAICreationService iAICreationServiceAiCreationService;
                String shootWay;
                String value;
                String enterFrom;
                CreativeRecommendMobModel creativeRecommendmobModel;
                EditReportModel editReportModel;
                EditReportModel editReportModel2;
                EditReportModel editReportModel3;
                String shootWay2;
                String str4;
                String str5;
                String str6;
                String str7;
                IAICreationQueueService iAICreationQueueServiceAiCreationQueueService;
                String shootWay3;
                String enterFrom2;
                CreativeRecommendMobModel creativeRecommendmobModel2;
                EditReportModel editReportModel4;
                EditReportModel editReportModel5;
                EditReportModel editReportModel6;
                EditReportModel editReportModel7;
                AICreationLoraBusinessParams aICreationLoraBusinessParams;
                ShortVideoContext shortVideoContext2;
                EditReportModel editReportModel8;
                ShortVideoContext shortVideoContext3;
                EditReportModel editReportModel9;
                List<? extends AICreationLoraImageCheckResult> validResults = list4;
                List<? extends AICreationLoraImageCheckResult> invalidResults = list5;
                Intrinsics.checkNotNullParameter(validIndices, "validIndices");
                Intrinsics.checkNotNullParameter(invalidIndices, "invalidIndices");
                Intrinsics.checkNotNullParameter(validResults, "validResults");
                Intrinsics.checkNotNullParameter(invalidResults, "invalidResults");
                if (z) {
                    int size = validResults.size() - list2.size();
                    if (size <= 0) {
                        validResults = CollectionsKt__CollectionsKt.emptyList();
                    } else {
                        validResults = CollectionsKt___CollectionsKt.takeLast(validResults, size);
                    }
                }
                boolean z3 = true;
                if (AICreationCreateProcessOpt.LIZ() && validResults.isEmpty()) {
                    Activity activity = this.a;
                    C677850Qbc c677850Qbc = new C677850Qbc();
                    c677850Qbc.LIZ.LIZ = this.a.getString(R.string.__res_0x7f1103cf);
                    c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activity, c677850Qbc).show();
                } else if (!invalidIndices.isEmpty()) {
                    Activity activity2 = this.a;
                    C677850Qbc c677850Qbc2 = new C677850Qbc();
                    c677850Qbc2.LIZ.LIZ = this.a.getString(R.string.__res_0x7f1103ce);
                    c677850Qbc2.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                    CreativeStyleToastFactory.LIZ(activity2, c677850Qbc2).show();
                }
                if (!((Boolean) AICreationLoraCamera.LIZ.getValue()).booleanValue() || validResults.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = invalidIndices.iterator();
                    while (it2.hasNext()) {
                        Object orNull = CollectionsKt___CollectionsKt.getOrNull(list, ((Number) it2.next()).intValue() - list2.size());
                        if ((orNull instanceof MyMediaModel) && orNull != null) {
                            arrayList2.add(orNull);
                        }
                    }
                    ChooseMediaViewModel chooseMediaViewModel = this.l;
                    if (chooseMediaViewModel != 0) {
                        chooseMediaViewModel.Fl1(arrayList2);
                    }
                }
                if ((!validResults.isEmpty()) || ((Boolean) AICreationCreateProcessNotBlockingPickPic.LIZ.getValue()).booleanValue()) {
                    if (z) {
                        Activity activity3 = this.a;
                        Intent intent2 = new Intent();
                        intent2.putParcelableArrayListExtra("ai_creation_queue_check_result", new ArrayList<>(validResults));
                        intent2.putParcelableArrayListExtra("ai_creation_queue_check_invalid_result", new ArrayList<>(invalidResults));
                        activity3.setResult(201, intent2);
                        this.a.finish();
                        return;
                    }
                    ShortVideoContext shortVideoContext4 = shortVideoContext;
                    if (shortVideoContext4 != null && (editReportModel9 = shortVideoContext4.getEditReportModel()) != null) {
                        shootEnterFrom = editReportModel9.getShootEnterFrom();
                    } else {
                        shootEnterFrom = null;
                    }
                    String stringExtra = intent.getStringExtra("group_id");
                    if (stringExtra == null && ((shortVideoContext3 = shortVideoContext) == null || (stringExtra = shortVideoContext3.m6) == null)) {
                        stringExtra = ((C20844016ah) C2268221DjV.LIZ().LJJJJIZL()).LIZIZ();
                    }
                    String stringExtra2 = intent.getStringExtra("from_group_id");
                    if (stringExtra2 == null && ((shortVideoContext2 = shortVideoContext) == null || (editReportModel8 = shortVideoContext2.getEditReportModel()) == null || (stringExtra2 = editReportModel8.getFromGroupId()) == null)) {
                        stringExtra2 = C1289670jYY.LIZIZ();
                    }
                    Parcelable parcelable2 = parcelable;
                    if (!(parcelable2 instanceof AICreationLoraBusinessParams) || (aICreationLoraBusinessParams = (AICreationLoraBusinessParams) parcelable2) == null || aICreationLoraBusinessParams.e == null) {
                        z3 = false;
                    }
                    boolean zBooleanValue = ((Boolean) AICreationLoraCamera.LIZ.getValue()).booleanValue();
                    String str8 = ProfileManager.VERSION;
                    if (!zBooleanValue && !z3) {
                        if (validResults.size() < i) {
                            return;
                        }
                        IAIGCMobService iAIGCMobServiceLJJLIIIJJIZ = C2268221DjV.LIZ().LJJLIIIJJIZ();
                        ShortVideoContext shortVideoContext5 = shortVideoContext;
                        if (shortVideoContext5 != null && (editReportModel7 = shortVideoContext5.getEditReportModel()) != null) {
                            shootWay2 = editReportModel7.getShootWay();
                        } else {
                            shootWay2 = null;
                        }
                        AICreationLoraMobParams aICreationLoraMobParams2 = aICreationLoraMobParams;
                        if (aICreationLoraMobParams2 != null) {
                            str4 = aICreationLoraMobParams2.b;
                        } else {
                            str4 = null;
                        }
                        String str9 = str;
                        String str10 = str2;
                        Boolean bool = Boolean.TRUE;
                        Integer numValueOf = Integer.valueOf(validResults.size());
                        AICreationLoraMobParams aICreationLoraMobParams3 = aICreationLoraMobParams;
                        if (aICreationLoraMobParams3 != null) {
                            str5 = aICreationLoraMobParams3.c;
                            str6 = aICreationLoraMobParams3.d;
                            str7 = aICreationLoraMobParams3.e;
                        } else {
                            str5 = null;
                            str6 = null;
                            str7 = null;
                        }
                        iAIGCMobServiceLJJLIIIJJIZ.LIZLLL(shootWay2, str4, str9, str10, bool, numValueOf, str5, str6, str7, null, null, null, null, null);
                        IExternalService orNull2 = IExternalService.Companion.getOrNull();
                        if (orNull2 == null || (iAICreationQueueServiceAiCreationQueueService = orNull2.aiCreationQueueService()) == null) {
                            return;
                        }
                        Activity activity4 = this.a;
                        Bundle bundle = new Bundle();
                        String str11 = str;
                        Effect effect2 = effect;
                        ShortVideoContext shortVideoContext6 = shortVideoContext;
                        String str12 = str2;
                        bundle.putString("ai_creation_queue_scene", "ai_lora_create_model");
                        bundle.putString("ai_creation_queue_sticker_id", str11);
                        bundle.putParcelable("ai_creation_queue_effect", effect2);
                        bundle.putParcelableArrayList("ai_creation_queue_check_result", new ArrayList<>(validResults));
                        bundle.putParcelableArrayList("ai_creation_queue_check_invalid_result", new ArrayList<>(invalidResults));
                        bundle.putParcelable("key_short_video_context", shortVideoContext6);
                        if (shortVideoContext6 != null && (editReportModel6 = shortVideoContext6.getEditReportModel()) != null) {
                            shootWay3 = editReportModel6.getShootWay();
                        } else {
                            shootWay3 = null;
                        }
                        if (shortVideoContext6 != null && (editReportModel5 = shortVideoContext6.getEditReportModel()) != null) {
                            enterFrom2 = editReportModel5.getEnterFrom();
                        } else {
                            enterFrom2 = null;
                        }
                        AILoraScene aILoraScene = AILoraScene.AILoraModel;
                        if (shortVideoContext6 != null && (editReportModel4 = shortVideoContext6.getEditReportModel()) != null) {
                            creativeRecommendmobModel2 = editReportModel4.getCreativeRecommendmobModel();
                        } else {
                            creativeRecommendmobModel2 = null;
                        }
                        String strLIZLLL = C0GJP.LIZLLL();
                        if (shortVideoContext6 == null || effect2 == null || !Intrinsics.areEqual(C0RXB.LIZJ(shortVideoContext6, effect2), bool)) {
                            str8 = "0";
                        }
                        bundle.putParcelable("ai_creation_queue_mob_params", new AICreationQueueMobParams(shootWay3, str11, null, "lora_ai", enterFrom2, str12, aILoraScene, creativeRecommendmobModel2, shootEnterFrom, stringExtra, stringExtra2, null, strLIZLLL, str8, null, 3078144));
                        iAICreationQueueServiceAiCreationQueueService.goToAICreationQueueActivity(activity4, bundle);
                        return;
                    }
                    IExternalService orNull3 = IExternalService.Companion.getOrNull();
                    if (orNull3 == null || (iAICreationServiceAiCreationService = orNull3.aiCreationService()) == null) {
                        return;
                    }
                    Activity activity5 = this.a;
                    Bundle bundle2 = new Bundle();
                    String str13 = str;
                    Effect effect3 = effect;
                    String str14 = str2;
                    Parcelable parcelable3 = parcelable;
                    AICreationLoraMobParams aICreationLoraMobParams4 = aICreationLoraMobParams;
                    ShortVideoContext shortVideoContext7 = shortVideoContext;
                    bundle2.putString("ai_creation_queue_scene", "ai_lora_create_model");
                    bundle2.putString("ai_creation_queue_sticker_id", str13);
                    bundle2.putParcelable("ai_creation_queue_effect", effect3);
                    bundle2.putString("ai_creation_queue_tab_name", str14);
                    bundle2.putString("content_source", "upload");
                    bundle2.putParcelable("ai_creation_lora_business_params", parcelable3);
                    bundle2.putParcelable("ai_creation_lora_mob_params", aICreationLoraMobParams4);
                    bundle2.putParcelableArrayList("ai_creation_queue_check_result", new ArrayList<>(validResults));
                    bundle2.putParcelableArrayList("ai_creation_queue_check_invalid_result", new ArrayList<>(invalidResults));
                    bundle2.putParcelable("key_short_video_context", shortVideoContext7);
                    if (shortVideoContext7 != null && (editReportModel3 = shortVideoContext7.getEditReportModel()) != null) {
                        shootWay = editReportModel3.getShootWay();
                    } else {
                        shootWay = null;
                    }
                    if (aICreationLoraMobParams4 == null || (value = aICreationLoraMobParams4.c) == null) {
                        value = AIType.AILora.getValue();
                    }
                    if (shortVideoContext7 != null && (editReportModel2 = shortVideoContext7.getEditReportModel()) != null) {
                        enterFrom = editReportModel2.getEnterFrom();
                    } else {
                        enterFrom = null;
                    }
                    AILoraScene aILoraScene2 = AILoraScene.AILoraModel;
                    if (shortVideoContext7 != null && (editReportModel = shortVideoContext7.getEditReportModel()) != null) {
                        creativeRecommendmobModel = editReportModel.getCreativeRecommendmobModel();
                    } else {
                        creativeRecommendmobModel = null;
                    }
                    String strLIZLLL2 = C0GJP.LIZLLL();
                    if (shortVideoContext7 == null || effect3 == null || !Intrinsics.areEqual(C0RXB.LIZJ(shortVideoContext7, effect3), Boolean.TRUE)) {
                        str8 = "0";
                    }
                    bundle2.putParcelable("ai_creation_queue_mob_params", new AICreationQueueMobParams(shootWay, str13, null, value, enterFrom, str14, aILoraScene2, creativeRecommendmobModel, shootEnterFrom, stringExtra, stringExtra2, null, strLIZLLL2, str8, null, 3078144));
                    iAICreationServiceAiCreationService.goToAICreationLoraUploadResultActivity(activity5, bundle2);
                }
            }
        }, z2);
    }
}
