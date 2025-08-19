package com.ss.android.ugc.aweme.tools.imagetemplate;

import X.C0GW1;
import X.C0S7N;
import X.C0U34;
import X.C0U5M;
import X.C0U5O;
import X.C1G2S;
import X.C1G59;
import X.C20845416av;
import X.C2268221DjV;
import X.C2269431DlS;
import X.C770690U4y;
import X.C770760U5f;
import X.C770870U5q;
import X.InterfaceC719890S5o;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.als.AttachOption;
import com.bytedance.als.dsl.AlsComponentBuilder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.nleimage.jni.ImageLayer;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.ies.nleimage.jni.NLEImageSwigJNI;
import com.bytedance.ies.nleimage.jni.TextLayer;
import com.bytedance.ies.nleimage.jni.TextTemplateLayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.imgtemplate.ExtraData;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateActivityResult;
import com.ss.android.ugc.aweme.imgtemplate.ImageTemplateParams;
import com.ss.android.ugc.aweme.tools.imagetemplate.api.TemplatePanelApi;
import com.ss.android.ugc.aweme.tools.imagetemplate.davinci.DavinciAPI;
import com.ss.android.ugc.aweme.tools.imagetemplate.setting.ImageTemplateSettingAPI;
import com.ss.android.ugc.aweme.tools.imagetemplate.templatelist.TemplateListComponent;
import com.ss.android.ugc.aweme.tools.imagetemplate.utils.MobHelper;
import com.ss.android.ugc.aweme.tools.imagetemplate.widget.CustomIconAlertDialog;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene;
import com.ss.android.ugc.gamora.editor.image.simple.SimpleImageEditRootScene$registerComponents$2$5$1;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.io.CloseableKt;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS96S0400000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes11.dex */
public final class CreativeImageTemplateService {
    public static final CreativeImageTemplateService LIZ = new CreativeImageTemplateService();

    public final void LJFF() {
        DavinciAPI.LIZ.LJFF();
        C1G2S.LIZ.LIZ();
    }

    public final void LIZLLL() {
        C0U5M.LIZ.clear();
        C0U5M.LIZIZ.clear();
        C0U5M.LJFF.clear();
        C0U5M.LIZJ.clear();
        C0U5M.LIZLLL = null;
        C0U5M.LJ = -1;
    }

    public final boolean LJI() {
        C770870U5q c770870U5q = (C770870U5q) ImageTemplateSettingAPI.LIZ.getValue();
        if (c770870U5q != null) {
            return c770870U5q.LIZIZ();
        }
        return true;
    }

    public final void LJIIJJI() {
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new CreativeImageTemplateService$preloadFixResource$1(null), 3, null);
    }

    public final ImageTemplateActivityResult LJIIIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return (ImageTemplateActivityResult) intent.getSerializableExtra("key_result");
    }

    public final C770690U4y LJ(int i) {
        C770760U5f c770760U5fLIZ = ImageTemplateSettingAPI.LIZ(i);
        if (c770760U5fLIZ == null) {
            return null;
        }
        return new C770690U4y(c770760U5fLIZ.LIZ(), c770760U5fLIZ.LIZIZ(), c770760U5fLIZ.LIZJ());
    }

    public final boolean LIZJ(String imgTemplateId) {
        boolean z;
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        if (!NetworkUtils.isNetworkAvailable(C2268221DjV.LIZIZ())) {
            return true;
        }
        Lazy lazy = TemplatePanelApi.LIZ;
        Boolean boolValueOf = null;
        try {
            C0U34 c0u34BlockingFirst = ((TemplatePanelApi.Api) TemplatePanelApi.LIZ.getValue()).getImageTempDetail(imgTemplateId, "").blockingFirst(null);
            if (c0u34BlockingFirst != null) {
                Integer numLIZ = c0u34BlockingFirst.LIZ();
                if (numLIZ != null && numLIZ.intValue() == 3005011) {
                    z = false;
                } else {
                    z = true;
                }
                boolValueOf = Boolean.valueOf(z);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.api.tem27", "chtemval", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C20845416av.LIZIZ, e);
        }
        return !Intrinsics.areEqual(boolValueOf, Boolean.FALSE);
    }

    public final List<String> LJIIIIZZ(String editDataPath) throws Throwable {
        String strLJIILJJIL;
        TextTemplateLayer textTemplateLayerLJIILIIL;
        Intrinsics.checkNotNullParameter(editDataPath, "editDataPath");
        C1G2S.LIZ.LIZ();
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(editDataPath));
            Throwable th = null;
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                LayerVector layerVectorLJFF = NLEImage.LJIILIIL(text).LJFF();
                Intrinsics.checkNotNullExpressionValue(layerVectorLJFF, "getLayers(...)");
                Iterator<Layer> it = layerVectorLJFF.iterator();
                while (it.hasNext()) {
                    Layer next = it.next();
                    String strLJIIIIZZ = next.LJIIIIZZ();
                    if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextLayer_typeName_get())) {
                        TextLayer textLayerLJIILIIL = TextLayer.LJIILIIL(next);
                        if (textLayerLJIILIIL == null || (strLJIILJJIL = textLayerLJIILIIL.LJIILJJIL()) == null) {
                            strLJIILJJIL = "";
                        }
                        if (!TextUtils.isEmpty(strLJIILJJIL)) {
                            arrayList.add(textLayerLJIILIIL.LJIILJJIL());
                        }
                    } else if (Intrinsics.areEqual(strLJIIIIZZ, NLEImageSwigJNI.TextTemplateLayer_typeName_get()) && (textTemplateLayerLJIILIIL = TextTemplateLayer.LJIILIIL(next)) != null) {
                        int iTextTemplateLayer_getTextCount = NLEImageSwigJNI.TextTemplateLayer_getTextCount(textTemplateLayerLJIILIIL.LIZJ, textTemplateLayerLJIILIIL);
                        for (int i = 0; i < iTextTemplateLayer_getTextCount; i++) {
                            arrayList.add(NLEImageSwigJNI.TextTemplateLayer_getText(textTemplateLayerLJIILIIL.LIZJ, textTemplateLayerLJIILIIL, i));
                        }
                    }
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ima1.cre7", "obtimtemteli", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        th = th3;
                        th = th2;
                        CloseableKt.closeFinally(bufferedReader, th);
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.cre7", "obtimtemteli", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C20845416av.LIZIZ, e);
        }
        return arrayList;
    }

    public final void LJII(ExtraData extraData, String imgTemplateId) {
        Intrinsics.checkNotNullParameter(imgTemplateId, "imgTemplateId");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        MobHelper.LJII(extraData, imgTemplateId);
    }

    public final void LJIIJ(ImageTemplateParams activityParams, String str) {
        Intrinsics.checkNotNullParameter(activityParams, "activityParams");
        MobHelper.LJIL(activityParams, str);
    }

    public final void LJIILIIL(Activity activity, ImageTemplateParams params) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!params.isValid()) {
            return;
        }
        Intent intent = new Intent(activity, (Class<?>) ImageTemplateActivity.class);
        intent.putExtra("key_params", params);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intent, 12347);
    }

    public final void LIZ(AlsComponentBuilder alsComponentBuilder, ImageTemplateParams templateParams, SimpleImageEditRootScene$registerComponents$2$5$1 callBack) {
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "alsComponentBuilder");
        Intrinsics.checkNotNullParameter(templateParams, "templateParams");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(SimpleImageTemplateComponent.class.getName());
        sb.append(" api ");
        sb.append(InterfaceC719890S5o.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, InterfaceC719890S5o.class, SimpleImageTemplateComponent.class, new ALambdaS96S0400000_18(new C0GW1(), alsComponentBuilder, templateParams, callBack, 7));
    }

    public final boolean LJIILJJIL(String editDataPath, String oldPath, String newPath) throws Throwable {
        Intrinsics.checkNotNullParameter(editDataPath, "editDataPath");
        Intrinsics.checkNotNullParameter(oldPath, "oldPath");
        Intrinsics.checkNotNullParameter(newPath, "newPath");
        C1G2S.LIZ.LIZ();
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(editDataPath));
            Throwable th = null;
            try {
                String text = TextStreamsKt.readText(bufferedReader);
                CloseableKt.closeFinally(bufferedReader, null);
                NLEImage nLEImageLJIILIIL = NLEImage.LJIILIIL(text);
                LayerVector layerVectorLJFF = nLEImageLJIILIIL.LJFF();
                Intrinsics.checkNotNullExpressionValue(layerVectorLJFF, "getLayers(...)");
                Iterator<Layer> it = layerVectorLJFF.iterator();
                boolean z = false;
                while (it.hasNext()) {
                    Layer next = it.next();
                    if (TextUtils.equals(next.LJIIIIZZ(), NLEImageSwigJNI.ImageLayer_typeName_get())) {
                        ImageLayer imageLayerLJIILIIL = ImageLayer.LJIILIIL(next);
                        if (TextUtils.equals(NLEImageSwigJNI.ImageLayer_getPath(imageLayerLJIILIIL.LIZJ, imageLayerLJIILIIL), oldPath)) {
                            NLEImageSwigJNI.ImageLayer_setPath(imageLayerLJIILIIL.LIZJ, imageLayerLJIILIIL, newPath);
                            z = true;
                        }
                    }
                }
                if (!z) {
                    return true;
                }
                String strNLEImage_save = NLEImageSwigJNI.NLEImage_save(nLEImageLJIILIIL.LIZ, nLEImageLJIILIIL);
                BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(editDataPath));
                try {
                    bufferedWriter.write(strNLEImage_save);
                    CloseableKt.closeFinally(bufferedWriter, null);
                    return true;
                } finally {
                }
            } catch (Throwable th2) {
                try {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.t.ima1.cre7", "uimlay1pat", "java/lang/Throwable", ProfileManager.VERSION);
                } catch (Throwable th3) {
                    th = th3;
                }
                try {
                    throw th2;
                } catch (Throwable th4) {
                    th = th4;
                    th = th2;
                    CloseableKt.closeFinally(bufferedReader, th);
                    throw th;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.ima1.cre7", "uimlay1pat", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C20845416av.LIZIZ, e);
            return false;
        }
    }

    public final void LIZIZ(final AlsComponentBuilder alsComponentBuilder, final SimpleImageEditRootScene parentScene, final ImageTemplateParams params, final C0S7N callbacks) {
        final int i = R.id.ojy;
        Intrinsics.checkNotNullParameter(alsComponentBuilder, "alsComponentBuilder");
        Intrinsics.checkNotNullParameter(parentScene, "parentScene");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callbacks, "callbacks");
        AttachOption attachOption = AttachOption.IMMEDIATE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register component ");
        sb.append(TemplateListComponent.class.getName());
        sb.append(" api ");
        sb.append(C0U5O.class.getName());
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        final C0GW1 c0gw1 = new C0GW1();
        alsComponentBuilder.LIZ.LIZ(null, attachOption, null, C0U5O.class, TemplateListComponent.class, new Function1<ObjectContainer, TemplateListComponent>() { // from class: com.ss.android.ugc.aweme.tools.imagetemplate.CreativeImageTemplateService$addTemplateListComponent$$inlined$component$default$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ TemplateListComponent invoke(ObjectContainer objectContainer) {
                ObjectContainer it = objectContainer;
                Intrinsics.checkNotNullParameter(it, "it");
                long jUptimeMillis = SystemClock.uptimeMillis();
                TemplateListComponent templateListComponent = new TemplateListComponent(it, parentScene, i, params, callbacks);
                alsComponentBuilder.getClass();
                templateListComponent.afterInit$als_release(jUptimeMillis);
                return templateListComponent;
            }
        });
    }

    public final void LJIIL(Context context, String mMsg, String str, String mSureBtnText, Function0 function0) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mMsg, "mMsg");
        Intrinsics.checkNotNullParameter(mSureBtnText, "mSureBtnText");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new CustomIconAlertDialog(context, mMsg, str, mSureBtnText, function0, false));
    }
}
