package com.ss.android.ugc.aweme.external.ability;

import X.C0GU1;
import X.C0RXU;
import X.C2268221DjV;
import X.C677060QaL;
import X.C681840Qi3;
import X.C688680Qt5;
import X.C708060RjF;
import X.C708090RjI;
import X.C708110RjK;
import X.C708550Rk2;
import Y.AConsumerS103S0100000_16;
import Y.AFunctionS449S0100000_16;
import Y.AOSubscribeS49S1200000_9;
import Y.AOSubscribeS67S0400000_9;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.cutsame.util.Size;
import com.ss.android.ugc.aweme.album.AlbumItemIconMode;
import com.ss.android.ugc.aweme.mvtheme.BirthdayBlessMvParam;
import com.ss.android.ugc.aweme.mvtheme.MvCreateVideoData;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.EnableComposerMigrationAllAlbum;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.effect.EffectService;
import com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService;
import com.ss.android.ugc.aweme.services.mvtheme.OnProgressListener;
import com.ss.android.ugc.aweme.services.mvtheme.OpenEditPageWithMvThemeParam;
import com.ss.android.ugc.aweme.services.mvtheme.TinyCameraToolSession;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.mvtemplate.MvThemeData;
import com.ss.android.ugc.aweme.tools.mvtemplate.choosemedia.next.MvMediaGoNextImpl;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.ugc.aweme.creation.album.AlbumComposer;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS371S0000000_16;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS0S3002000_53;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS5S1010000_9;
import kotlin.jvm.internal.ALambdaS60S1000000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public final class MvThemeServiceImpl implements IMvThemeService {
    public C0GU1 LIZ;

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final boolean isSmartVideo(int i) {
        return i == 66;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final String videoEditDir() {
        return C2268221DjV.LIZ().LIZ().getFileProvider().LJFF("");
    }

    public final C0GU1 LIZ(Context context) {
        if (this.LIZ == null) {
            synchronized (this) {
                if (this.LIZ == null) {
                    this.LIZ = EffectService.getInstance().createMvEffectPlatform(context.getApplicationContext());
                }
            }
        }
        C0GU1 c0gu1 = this.LIZ;
        Intrinsics.checkNotNull(c0gu1);
        return c0gu1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final void openEditPageWithMvTheme(OpenEditPageWithMvThemeParam param) {
        int i;
        List<String> challenge;
        Serializable serializable;
        List list;
        BirthdayBlessMvParam birthdayBlessMvParam;
        Intrinsics.checkNotNullParameter(param, "param");
        Effect effect = param.getEffect();
        List<String> urlPrefixList = param.getUrlPrefixList();
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
        MvThemeData mvThemeData = new MvThemeData();
        mvThemeData.LJFF(effect);
        mvThemeData.b = urlPrefixList;
        mvThemeData.l = C708550Rk2.LJ(mvThemeData);
        mvThemeData.f13617m = C708550Rk2.LIZLLL(mvThemeData);
        Object obj = param.getExtra().get("key_birthday_bless_mv_param");
        T arrayList = 0;
        arrayList = 0;
        if ((obj instanceof BirthdayBlessMvParam) && (birthdayBlessMvParam = (BirthdayBlessMvParam) obj) != null) {
            mvThemeData.v = birthdayBlessMvParam;
        }
        mvThemeData.w = param.getImSceneParams();
        FragmentActivity activity = param.getActivity();
        List<String> srcFilePaths = param.getSrcFilePathList();
        TinyCameraToolSession cameraSession = param.getCameraSession();
        Intent intent = new Intent();
        intent.putExtra("shoot_way", cameraSession.getShootWay());
        intent.putExtra("creation_id", cameraSession.getCreationId());
        intent.putExtra("shoot_enter_from", cameraSession.getShootEnterFrom());
        ShortVideoContext shortVideoContextLIZIZ = C0RXU.LIZIZ(intent);
        Intrinsics.checkNotNullExpressionValue(shortVideoContextLIZIZ, "let(...)");
        Function1<Boolean, Unit> onFinishCallback = param.getOnFinishCallback();
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(srcFilePaths, "srcFilePaths");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Effect effect2 = mvThemeData.a;
        if (effect2 != null && (challenge = effect2.getChallenge()) != null && (!challenge.isEmpty())) {
            C688680Qt5 c688680Qt5 = new C688680Qt5();
            Bundle bundle = new Bundle();
            bundle.putStringArrayList("Key_challenge_id", new ArrayList<>(challenge));
            c688680Qt5.LIZ(bundle);
            Bundle bundleLJLJL = c688680Qt5.LJLJL();
            if (bundleLJLJL != null) {
                serializable = bundleLJLJL.getSerializable("Key_mv_challenge");
            } else {
                serializable = null;
            }
            if ((serializable instanceof List) && (list = (List) serializable) != null) {
                arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if ((obj2 instanceof AVChallenge) && obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
            }
            objectRef.element = arrayList;
        }
        MvMediaGoNextImpl mvMediaGoNextImpl = new MvMediaGoNextImpl(activity, mvThemeData, (List) objectRef.element, shortVideoContextLIZIZ, null, null, 96);
        mvMediaGoNextImpl.r = onFinishCallback;
        if (mvThemeData.v != null && (i = mvThemeData.h) == mvThemeData.i && i < 400) {
            mvMediaGoNextImpl.s = new Size(400, 400);
        }
        MvCreateVideoData mvCreateVideoDataLIZ = C708060RjF.LIZ(srcFilePaths, mvThemeData);
        C708090RjI c708090RjI = C708090RjI.LIZ;
        C708110RjK c708110RjK = new C708110RjK(mvMediaGoNextImpl, mvCreateVideoDataLIZ);
        c708090RjI.getClass();
        C708090RjI.LIZ(c708110RjK);
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final boolean isEffectReady(Context context, Effect effect) {
        Intrinsics.checkNotNullParameter(context, "context");
        return LIZ(context).LJIJI(effect);
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final void openBirthdayBlessMvEditPage(OpenEditPageWithMvThemeParam param, BirthdayBlessMvParam birthdayBlessMvParam) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(birthdayBlessMvParam, "birthdayBlessMvParam");
        param.getExtra().put("key_birthday_bless_mv_param", birthdayBlessMvParam);
        openEditPageWithMvTheme(param);
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final Dialog provideDefaultLoadingDialog(Activity context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
        creativeStyleProgressBuilder.LIZ.LIZJ = str;
        return CreativeStyleProgressFactory.LIZ(context, 1512, creativeStyleProgressBuilder).LIZ();
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final Observable<Effect> downloadEffectResource(Context context, Effect effect, WeakReference<OnProgressListener> weakReference) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Observable<Effect> observableCreate = Observable.create(new AOSubscribeS67S0400000_9(this, context, effect, weakReference, 1));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        return observableCreate;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final Observable<Effect> downloadEffect(Context context, String effectId, WeakReference<OnProgressListener> weakReference) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Observable observableCreate = Observable.create(new AOSubscribeS49S1200000_9(this, effectId, context, 3));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable<Effect> observableSubscribeOn = observableCreate.flatMap(new AFunctionS449S0100000_16((Function1) new ALambdaS232S0300000_9(this, (MvThemeServiceImpl) context, (Context) weakReference, (WeakReference<OnProgressListener>) 1), 5)).doOnNext(new AConsumerS103S0100000_16((Function1) AFLambdaS371S0000000_16.get$arr$(95), 7)).subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IMvThemeService
    public final void gotoSmartVideoAlbum(Activity context, final String mvId, final int i, final int i2, final String templateName, final String entranceFrom, final String groupId, final String hintText, final boolean z) {
        int i3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mvId, "mvId");
        Intrinsics.checkNotNullParameter(templateName, "templateName");
        Intrinsics.checkNotNullParameter(entranceFrom, "entranceFrom");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(hintText, "hintText");
        if (EnableComposerMigrationAllAlbum.INSTANCE.enable()) {
            Creation creation = CreationDslKt.creation(new Function1<Creation, Unit>() { // from class: com.ss.android.ugc.aweme.external.ability.MvThemeServiceImpl$gotoSmartVideoAlbum$creation$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Creation creation2) {
                    Creation creation3 = creation2;
                    Intrinsics.checkNotNullParameter(creation3, "$this$creation");
                    creation3.setAlbum(CreationDslKt.album(new ALambdaS5S1010000_9(z, hintText, 1)));
                    creation3.setBizData(CreationDslKt.bizData(new ALambdaS60S1000000_9(entranceFrom, 6)));
                    creation3.setFeatureConfig(CreationDslKt.featureConfig(AFLambdaS396S0000000_38.get$arr$(161)));
                    creation3.setCallback(CreationDslKt.callback(new ALambdaS0S3002000_53(mvId, groupId, templateName, i2, i, 1)));
                    return Unit.INSTANCE;
                }
            });
            IComposerService iComposerServiceComposerService = IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).composerService();
            AlbumComposer album = creation.getAlbum();
            Intrinsics.checkNotNull(album);
            iComposerServiceComposerService.startAlbum(context, album, creation.getInfiniEditor(), creation.getPublish(), creation.getBizData(), creation.getDataConfig(), creation.getFeatureConfig(), creation.getFlowConfig(), creation.getCallback());
            return;
        }
        if (z) {
            i3 = 21;
        } else {
            i3 = 14;
        }
        C681840Qi3 c681840Qi3 = new C681840Qi3(i3);
        c681840Qi3.LIZJ = "direct_shoot";
        c681840Qi3.LJJIFFI("feed_page");
        c681840Qi3.LIZIZ("ai_upload_anchor");
        c681840Qi3.LIZLLL = entranceFrom;
        c681840Qi3.LJFF = "click_ai_upload_anchor";
        c681840Qi3.LJ(3);
        c681840Qi3.LJFF(-1, 30);
        c681840Qi3.LJII(-1L, 600000L);
        c681840Qi3.LJIIZILJ(AlbumItemIconMode.MODE_ICON_NUMBER);
        c681840Qi3.LJIIL(hintText);
        Bundle bundleLIZLLL = c681840Qi3.LIZLLL();
        bundleLIZLLL.putString("Key_mv_id", mvId);
        bundleLIZLLL.putString("group_id", groupId);
        bundleLIZLLL.putString("key_template_name", templateName);
        bundleLIZLLL.putInt("key_template_source", i2);
        bundleLIZLLL.putInt("mv_type", i);
        bundleLIZLLL.putString("content_type", "ai_upload");
        C677060QaL.LIZIZ(context, bundleLIZLLL);
    }
}
