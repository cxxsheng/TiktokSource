package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.AbstractC520390KMg;
import X.C041T;
import X.C0KLM;
import X.C0KLP;
import X.C0KNM;
import X.C0KNO;
import X.C0KPX;
import X.C14RO;
import X.C505110Jkg;
import X.C505280Jkx;
import X.C520400KMh;
import X.C520480KMp;
import X.C520490KMq;
import X.C688270QsQ;
import X.InterfaceC520380KMf;
import X.InterfaceC520440KMl;
import X.InterfaceC520500KMr;
import X.InterfaceC520520KMt;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.bytedance.ies.xbridge.utils.XBridgeKTXKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import com.ss.android.ugc.aweme.content.settings.PoiContentSetting;
import com.ss.android.ugc.aweme.crossplatform.business.AVPublishInfo;
import com.ss.android.ugc.aweme.crossplatform.business.PoiCommentImgAction;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiCommentImgKevaHelper;
import com.ss.android.ugc.aweme.poi.bridge.helper.PoiImageUploadHelper;
import com.ss.android.ugc.aweme.poi.utils.CommentUploadUtils;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.external.poi.content.ILocalLifeService;
import com.ss.android.ugc.aweme.services.external.poi.content.PoiImageEditConfig;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS64S0201000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class XPoiPreviewImageMethod extends AbstractC520390KMg implements ActivityResultListener, StatefulMethod {
    public final List<CompletionBlock<InterfaceC520500KMr>> d = new ArrayList();
    public final List<InterfaceC520520KMt> e = new ArrayList();

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod, com.bytedance.ies.xbridge.IDLXBridgeMethod, com.bytedance.sdk.xbridge.cn.protocol.StatefulMethod
    public final void release() {
    }

    public final AVPublishInfo LIZJ() {
        C0KLP c0klp;
        Object context = getContext();
        if (!(context instanceof C0KLP) || (c0klp = (C0KLP) context) == null) {
            return null;
        }
        return c0klp.N();
    }

    public final Context getContext() {
        ContextProviderFactory contextProviderFactory;
        Context context;
        XContextProviderFactory contextProviderFactory2 = getContextProviderFactory();
        if (contextProviderFactory2 != null && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2.provideInstance(ContextProviderFactory.class)) != null && (context = (Context) contextProviderFactory.provideInstance(Context.class)) != null) {
            return context;
        }
        XContextProviderFactory contextProviderFactory3 = getContextProviderFactory();
        if (contextProviderFactory3 == null) {
            return null;
        }
        return (Context) contextProviderFactory3.provideInstance(Context.class);
    }

    public static C520490KMq LJFF(C520480KMp c520480KMp) {
        C520490KMq c520490KMq = new C520490KMq();
        String str = c520480KMp.LIZ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        c520490KMq.LIZIZ = str;
        String str3 = c520480KMp.LIZIZ;
        if (str3 == null) {
            str3 = "";
        }
        c520490KMq.LIZJ = str3;
        String str4 = c520480KMp.LJII;
        if (str4 == null) {
            str4 = "";
        }
        c520490KMq.LIZLLL = str4;
        String str5 = c520480KMp.LIZJ;
        if (str5 != null) {
            str2 = str5;
        }
        c520490KMq.LJ = str2;
        String str6 = c520480KMp.LJ;
        if (!Boolean.valueOf(C041T.LIZ(str6)).booleanValue() || str6 == null) {
            str6 = "upload";
        }
        c520490KMq.LJFF = str6;
        c520490KMq.LJIIIZ = Intrinsics.areEqual(c520480KMp.LJ, "shoot");
        c520490KMq.LJIIZILJ = c520480KMp.LJFF;
        c520490KMq.LIZ = Intrinsics.areEqual((Object) c520480KMp.LIZLLL, (Object) 2);
        return c520490KMq;
    }

    public final void LIZLLL(InterfaceC520500KMr interfaceC520500KMr) {
        if (!((ArrayList) this.d).isEmpty()) {
            List<CompletionBlock<InterfaceC520500KMr>> list = this.d;
            CompletionBlock completionBlock = (CompletionBlock) ((ArrayList) list).remove(CollectionsKt__CollectionsKt.getLastIndex(list));
            List<InterfaceC520520KMt> list2 = this.e;
            InterfaceC520520KMt interfaceC520520KMt = (InterfaceC520520KMt) ((ArrayList) list2).remove(CollectionsKt__CollectionsKt.getLastIndex(list2));
            String strLIZ = C0KPX.LIZ(getContextProviderFactory());
            if (strLIZ == null) {
                strLIZ = "";
            }
            C520400KMh.LJIILIIL(strLIZ, interfaceC520520KMt, interfaceC520500KMr, null, 24);
            if (completionBlock != null) {
                CompletionBlock.DefaultImpls.onSuccess$default(completionBlock, interfaceC520500KMr, null, 2, null);
            }
        }
    }

    public final void LJ(List<C0KLM> list, List<C0KLM> list2) {
        String musicId;
        Object next;
        int i;
        int lastIndex;
        String str;
        String str2;
        String str3;
        C520490KMq c520490KMq;
        String str4;
        String str5;
        String str6;
        String str7;
        AVPublishInfo aVPublishInfoLIZJ = LIZJ();
        if (aVPublishInfoLIZJ == null) {
            return;
        }
        Iterator<C520490KMq> it = aVPublishInfoLIZJ.getImageList().iterator();
        int i2 = 0;
        while (true) {
            if (it.hasNext()) {
                if (it.next().LIZ) {
                    break;
                } else {
                    i2++;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        Iterator<T> it2 = aVPublishInfoLIZJ.getImageList().iterator();
        while (true) {
            musicId = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (((C520490KMq) next).LIZ) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C520490KMq c520490KMq2 = (C520490KMq) next;
        List<C520490KMq> imageList = aVPublishInfoLIZJ.getImageList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : imageList) {
            if (true ^ ((C520490KMq) obj).LIZ) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        int i3 = 0;
        for (C0KLM c0klm : list) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0KLM c0klm2 = c0klm;
            if (i3 < arrayList.size()) {
                c520490KMq = (C520490KMq) arrayList.get(i3);
            } else {
                c520490KMq = null;
            }
            if (c520490KMq == null || (str4 = c520490KMq.LIZIZ) == null) {
                str4 = c0klm2.LIZ;
            }
            String str8 = c0klm2.LIZ;
            if (c520490KMq != null) {
                str5 = c520490KMq.LJFF;
                str6 = c520490KMq.LJIIZILJ;
                str7 = c520490KMq.LIZLLL;
            } else {
                str5 = null;
                str6 = null;
                str7 = null;
            }
            arrayList2.add(new C520480KMp(str4, str8, null, 1, str5, str6, null, str7, 832));
            i3 = i4;
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        for (C0KLM c0klm3 : list2) {
            if (c520490KMq2 == null || (str = c520490KMq2.LIZIZ) == null) {
                str = c0klm3.LIZ;
            }
            String str9 = c0klm3.LIZ;
            if (c520490KMq2 != null) {
                str2 = c520490KMq2.LJFF;
                str3 = c520490KMq2.LJIIZILJ;
            } else {
                str2 = null;
                str3 = null;
            }
            arrayList3.add(new C520480KMp(str, str9, null, 2, str2, str3, null, null, 960));
        }
        if (!arrayList2.isEmpty()) {
            aVPublishInfoLIZJ.getImageList().clear();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                aVPublishInfoLIZJ.addImageItem(LJFF((C520480KMp) it3.next()));
            }
            if (i2 != -1 && c520490KMq2 != null) {
                aVPublishInfoLIZJ.addImageItem(c520490KMq2, i2);
            }
        }
        if (!arrayList3.isEmpty()) {
            if (i2 != -1) {
                aVPublishInfoLIZJ.getImageList().remove(i2);
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                C520480KMp c520480KMp = (C520480KMp) it4.next();
                AVPublishInfo aVPublishInfoLIZJ2 = LIZJ();
                if (aVPublishInfoLIZJ2 != null) {
                    C520490KMq c520490KMqLJFF = LJFF(c520480KMp);
                    if (i2 == -1) {
                        lastIndex = CollectionsKt__CollectionsKt.getLastIndex(aVPublishInfoLIZJ.getImageList());
                    } else {
                        lastIndex = i2;
                    }
                    aVPublishInfoLIZJ2.addImageItem(c520490KMqLJFF, lastIndex);
                }
            }
        }
        InterfaceC520500KMr interfaceC520500KMr = (InterfaceC520500KMr) XBridgeKTXKt.createXModel(InterfaceC520500KMr.class);
        List<C520490KMq> imageList2 = aVPublishInfoLIZJ.getImageList();
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList2, 10));
        for (C520490KMq c520490KMq3 : imageList2) {
            Intrinsics.checkNotNullParameter(c520490KMq3, "<this>");
            InterfaceC520440KMl interfaceC520440KMl = (InterfaceC520440KMl) XBridgeKTXKt.createXModel(InterfaceC520440KMl.class);
            interfaceC520440KMl.setId(c520490KMq3.LIZIZ);
            interfaceC520440KMl.setPath(c520490KMq3.LIZJ);
            interfaceC520440KMl.setBase64(c520490KMq3.LJ);
            if (c520490KMq3.LIZ) {
                i = 2;
            } else {
                i = 1;
            }
            interfaceC520440KMl.setMediaType(Integer.valueOf(i));
            interfaceC520440KMl.setUri(c520490KMq3.LJI);
            interfaceC520440KMl.setVid(c520490KMq3.LJIIL);
            interfaceC520440KMl.setVideoCoverURL(c520490KMq3.LJIILLIIL);
            interfaceC520440KMl.setDuration(c520490KMq3.LJIILIIL);
            interfaceC520440KMl.setContentSource(c520490KMq3.LJFF);
            arrayList4.add(interfaceC520440KMl);
        }
        interfaceC520500KMr.setMaterials(arrayList4);
        AVMusic music = aVPublishInfoLIZJ.getMusic();
        if (music != null) {
            musicId = music.getMusicId();
        }
        interfaceC520500KMr.setMusic(musicId);
        interfaceC520500KMr.setNeedSave(Boolean.TRUE);
        LIZLLL(interfaceC520500KMr);
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ == null) {
            strLIZ = "";
        }
        if (!arrayList2.isEmpty()) {
            CommentUploadUtils.LJIJ(arrayList2, strLIZ, false, new ALambdaS896S0100000_12(aVPublishInfoLIZJ, 706), 4);
        }
        if (!arrayList3.isEmpty()) {
            CommentUploadUtils.LJIJI(arrayList3, strLIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("with_compress", 1)), new ALambdaS949S0100000_12(aVPublishInfoLIZJ, 42));
        }
        PoiCommentImgKevaHelper.LIZ(aVPublishInfoLIZJ);
    }

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        AVMusic music;
        final InterfaceC520520KMt params = (InterfaceC520520KMt) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZ = C0KPX.LIZ(getContextProviderFactory());
        if (strLIZ == null) {
            strLIZ = "";
        }
        final String musicId = null;
        C520400KMh.LJIILIIL(strLIZ, params, null, null, 28);
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            String imageID = params.getImageID();
            if (imageID != null && imageID.length() != 0) {
                final AVPublishInfo aVPublishInfoLIZJ = LIZJ();
                if (aVPublishInfoLIZJ == null) {
                    C520400KMh.LJIILIIL(strLIZ, params, null, "publishInfo is null", 16);
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "publishInfo is null", null, 4, null);
                    return;
                }
                Iterator<C520490KMq> it = aVPublishInfoLIZJ.getImageList().iterator();
                final int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().LIZIZ, imageID)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                int size = aVPublishInfoLIZJ.getImageList().size();
                if (i >= 0 && i <= size) {
                    for (C520490KMq c520490KMq : aVPublishInfoLIZJ.getImageList()) {
                        String str = c520490KMq.LIZJ;
                        if (str == null || str.length() == 0) {
                            String str2 = c520490KMq.LJ;
                            if (str2 == null || str2.length() == 0) {
                                DmtToast.makeNeutralToast(context, R.string.__res_0x7f1168da).show();
                                C520400KMh.LJIILIIL(strLIZ, params, null, "Image is downloading", 16);
                                CompletionBlock.DefaultImpls.onFailure$default(callback, 0, "Image is downloading", null, 4, null);
                                return;
                            }
                        }
                    }
                    final long jCurrentTimeMillis = System.currentTimeMillis();
                    ((ArrayList) this.d).add(callback);
                    ((ArrayList) this.e).add(params);
                    Object context2 = getContext();
                    if (context2 instanceof IActivityResult) {
                        ((IActivityResult) context2).setActivityResultListener(this);
                    } else if (context2 instanceof C14RO) {
                        Object baseContext = ((ContextWrapper) context2).getBaseContext();
                        if (baseContext instanceof IActivityResult) {
                            ((IActivityResult) baseContext).setActivityResultListener(this);
                        }
                    }
                    C688270QsQ.LIZ = "comment_picture";
                    C688270QsQ.LIZIZ = "";
                    AVPublishInfo aVPublishInfoLIZJ2 = LIZJ();
                    if (aVPublishInfoLIZJ2 != null) {
                        aVPublishInfoLIZJ2.setCurrAction(PoiCommentImgAction.ACTION_IMAGE_PREVIEW);
                    }
                    if (Intrinsics.areEqual(params.getUseOpenCreation(), Boolean.TRUE)) {
                        Activity activity = (Activity) context;
                        Creation creation = CreationDslKt.creation(new ALambdaS64S0201000_12(aVPublishInfoLIZJ, i, params, 12));
                        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                        asyncServiceAsyncSpi.withDialog(activity);
                        asyncServiceAsyncSpi.execute(new ALambdaS232S0300000_9(activity, creation, this, 13));
                        return;
                    }
                    final Activity activity2 = (Activity) context;
                    AVPublishInfo aVPublishInfoLIZJ3 = LIZJ();
                    if (aVPublishInfoLIZJ3 != null && (music = aVPublishInfoLIZJ3.getMusic()) != null) {
                        musicId = music.getMusicId();
                    }
                    ServiceManagerExt.asyncService(Reflection.getOrCreateKotlinClass(IExternalService.class)).execute(new Function1<IExternalService, Unit>() { // from class: com.ss.android.ugc.aweme.poi.bridge.xbridge.XPoiPreviewImageMethod$goPoiEditing$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(IExternalService iExternalService) {
                            String str3;
                            IExternalService execute = iExternalService;
                            Intrinsics.checkNotNullParameter(execute, "$this$execute");
                            ILocalLifeService iLocalLifeServiceLocalLifeService = execute.localLifeService();
                            Activity activity3 = activity2;
                            PoiImageEditConfig.Builder builder = new PoiImageEditConfig.Builder();
                            List<C520490KMq> imageList = aVPublishInfoLIZJ.getImageList();
                            ArrayList<String> arrayList = new ArrayList<>(CollectionsKt__IterablesKt.collectionSizeOrDefault(imageList, 10));
                            Iterator<T> it2 = imageList.iterator();
                            while (it2.hasNext()) {
                                String str4 = ((C520490KMq) it2.next()).LIZJ;
                                if (str4 == null) {
                                    str4 = "";
                                }
                                arrayList.add(str4);
                            }
                            builder.setImageList(arrayList);
                            builder.setMusicId(musicId);
                            builder.needLoadMusic(params.getNeedMusic());
                            builder.setCreationId(aVPublishInfoLIZJ.getCreationId());
                            builder.setRequestCode(10007);
                            Object obj = params.getLogParams().get("poi_id");
                            if (obj instanceof String) {
                                str3 = (String) obj;
                            } else {
                                str3 = null;
                            }
                            builder.setPoiId(str3);
                            builder.setLogParams(params.getLogParams());
                            builder.setEnterFrom("comment_picture");
                            builder.setShootWay("comment_page");
                            builder.setContentSource("upload");
                            builder.setInitialPosition(i);
                            builder.setStartTime(jCurrentTimeMillis);
                            iLocalLifeServiceLocalLifeService.openPoiImageEditingActivity(activity3, builder.build());
                            return Unit.INSTANCE;
                        }
                    });
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("index=");
                sb.append(i);
                C520400KMh.LJIILIIL(strLIZ, params, null, StringBuilderCache.release(sb), 16);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("index=");
                sb2.append(i);
                CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb2), null, 4, null);
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("id=");
            sb3.append(imageID);
            C520400KMh.LJIILIIL(strLIZ, params, null, StringBuilderCache.release(sb3), 16);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("id=");
            sb4.append(imageID);
            CompletionBlock.DefaultImpls.onFailure$default(callback, -3, StringBuilderCache.release(sb4), null, 4, null);
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("ctx=");
        sb5.append(context);
        C520400KMh.LJIILIIL(strLIZ, params, null, StringBuilderCache.release(sb5), 16);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("ctx=");
        sb6.append(context);
        CompletionBlock.DefaultImpls.onFailure$default(callback, 0, StringBuilderCache.release(sb6), null, 4, null);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        Intent intentLIZIZ;
        Object objCreateFailure;
        String str;
        String str2;
        int i3 = 1;
        if (i == 10007 || i == 10007) {
            AVPublishInfo aVPublishInfoLIZJ = LIZJ();
            String name = null;
            if (aVPublishInfoLIZJ != null) {
                aVPublishInfoLIZJ.setCurrAction(null);
            }
            if (i2 == -1 && intent != null && (intentLIZIZ = C505110Jkg.LIZIZ(intent.getStringExtra("key.poicomment.uuid"))) != null) {
                List<C0KNM> listLIZIZ = C505280Jkx.LIZIZ(intentLIZIZ);
                AVMusic aVMusicLIZ = C505280Jkx.LIZ(intentLIZIZ);
                BaseShortVideoContext baseShortVideoContextLIZJ = C505280Jkx.LIZJ(intentLIZIZ);
                if (listLIZIZ != null) {
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    AVPublishInfo aVPublishInfoLIZJ2 = LIZJ();
                    if (aVPublishInfoLIZJ2 != null) {
                        aVPublishInfoLIZJ2.setVideoContext(baseShortVideoContextLIZJ);
                        aVPublishInfoLIZJ2.setMusic(aVMusicLIZ);
                        arrayList2.addAll(aVPublishInfoLIZJ2.getImageList());
                        aVPublishInfoLIZJ2.getImageList().clear();
                    }
                    int i4 = 0;
                    int i5 = 0;
                    for (Object obj : listLIZIZ) {
                        int i6 = i5 + 1;
                        if (i5 < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        C0KNM c0knm = (C0KNM) obj;
                        try {
                            XBaseModel xBaseModelCreateXModel = XBridgeKTXKt.createXModel((Class<XBaseModel>) InterfaceC520380KMf.class);
                            InterfaceC520380KMf interfaceC520380KMf = (InterfaceC520380KMf) xBaseModelCreateXModel;
                            String str3 = c0knm.LIZ;
                            if (str3 == null) {
                                str3 = "";
                            }
                            interfaceC520380KMf.setId(str3);
                            String str4 = c0knm.LIZ;
                            if (str4 == null) {
                                str4 = "";
                            }
                            interfaceC520380KMf.setPath(str4);
                            PoiContentSetting.LIZ.getClass();
                            if (!PoiContentSetting.LIZLLL()) {
                                String str5 = c0knm.LJI;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                interfaceC520380KMf.setBase64(str5);
                            }
                            C520490KMq c520490KMq = (C520490KMq) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i5);
                            if (c520490KMq != null) {
                                str = c520490KMq.LJFF;
                            } else {
                                str = name;
                            }
                            if (!Boolean.valueOf(C041T.LIZ(str)).booleanValue()) {
                                str = name;
                            }
                            if (str == null) {
                                str = "upload";
                            }
                            interfaceC520380KMf.setContentSource(str);
                            int[] iArr = new int[2];
                            iArr[i4] = i4;
                            iArr[i3] = 11;
                            interfaceC520380KMf.setStickerCnt(Integer.valueOf(c0knm.LIZ(iArr)));
                            int[] iArr2 = new int[i3];
                            iArr2[i4] = 2;
                            interfaceC520380KMf.setTextCnt(Integer.valueOf(c0knm.LIZ(iArr2)));
                            Boolean bool = c0knm.LJFF;
                            if (bool == null) {
                                bool = Boolean.FALSE;
                            }
                            interfaceC520380KMf.setBeautified(bool);
                            Boolean bool2 = c0knm.LJ;
                            if (bool2 == null) {
                                bool2 = Boolean.FALSE;
                            }
                            interfaceC520380KMf.setFiltered(bool2);
                            Boolean bool3 = c0knm.LIZLLL;
                            if (bool3 == null) {
                                bool3 = Boolean.FALSE;
                            }
                            interfaceC520380KMf.setQualityEnhanced(bool3);
                            interfaceC520380KMf.setTagCnt(Integer.valueOf(i4));
                            interfaceC520380KMf.setTagContent(CollectionsKt__CollectionsKt.emptyList());
                            List<C0KNO> list = c0knm.LIZJ;
                            ArrayList arrayList3 = new ArrayList();
                            for (Object obj2 : list) {
                                if (C041T.LIZ(((C0KNO) obj2).LIZJ)) {
                                    arrayList3.add(obj2);
                                }
                            }
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                String str6 = ((C0KNO) it.next()).LIZJ;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                arrayList4.add(str6);
                            }
                            interfaceC520380KMf.setStickerText(arrayList4);
                            arrayList.add(xBaseModelCreateXModel);
                            AVPublishInfo aVPublishInfoLIZJ3 = LIZJ();
                            if (aVPublishInfoLIZJ3 != null) {
                                C520490KMq c520490KMq2 = new C520490KMq();
                                String str7 = c0knm.LIZ;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                c520490KMq2.LIZIZ = str7;
                                String str8 = c0knm.LIZ;
                                if (str8 == null) {
                                    str8 = "";
                                }
                                c520490KMq2.LIZJ = str8;
                                String str9 = c0knm.LIZIZ;
                                if (str9 == null) {
                                    str9 = "";
                                }
                                c520490KMq2.LIZLLL = str9;
                                String str10 = c0knm.LJI;
                                if (str10 == null) {
                                    str10 = "";
                                }
                                c520490KMq2.LJ = str10;
                                C520490KMq c520490KMq3 = (C520490KMq) CollectionsKt___CollectionsKt.getOrNull(arrayList2, i5);
                                if (c520490KMq3 != null) {
                                    str2 = c520490KMq3.LJFF;
                                } else {
                                    str2 = null;
                                }
                                if (!Boolean.valueOf(C041T.LIZ(str2)).booleanValue() || str2 == null) {
                                    str2 = "upload";
                                }
                                c520490KMq2.LJFF = str2;
                                aVPublishInfoLIZJ3.addImageItem(c520490KMq2);
                                objCreateFailure = Unit.INSTANCE;
                            } else {
                                objCreateFailure = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.xpo5", "hcal1", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                        if (thM1869exceptionOrNullimpl != null) {
                            CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
                        }
                        i5 = i6;
                        i3 = 1;
                        name = null;
                        i4 = 0;
                    }
                    AVPublishInfo aVPublishInfoLIZJ4 = LIZJ();
                    if (aVPublishInfoLIZJ4 != null) {
                        PoiCommentImgKevaHelper.LIZ(aVPublishInfoLIZJ4);
                    }
                    InterfaceC520500KMr interfaceC520500KMr = (InterfaceC520500KMr) XBridgeKTXKt.createXModel(InterfaceC520500KMr.class);
                    interfaceC520500KMr.setImageList(arrayList);
                    if (aVMusicLIZ != null) {
                        name = aVMusicLIZ.getName();
                    }
                    interfaceC520500KMr.setMusic(name);
                    interfaceC520500KMr.setNeedSave(Boolean.TRUE);
                    LIZLLL(interfaceC520500KMr);
                    PoiImageUploadHelper.LJFF(listLIZIZ, getContextProviderFactory(), LIZJ(), new ALambdaS896S0100000_12(intentLIZIZ, 705));
                    return true;
                }
            }
            InterfaceC520500KMr interfaceC520500KMr2 = (InterfaceC520500KMr) XBridgeKTXKt.createXModel(InterfaceC520500KMr.class);
            interfaceC520500KMr2.setNeedSave(Boolean.FALSE);
            LIZLLL(interfaceC520500KMr2);
        }
        return true;
    }
}
