package com.ss.android.ugc.aweme.services.utils;

import X.C0GHI;
import X.C0SB9;
import X.C0TDB;
import X.C0TJP;
import X.C0TYL;
import X.C1346840l2l;
import X.C1693080u3D;
import X.C1891780zDh;
import X.C1DWM;
import X.C1FEZ;
import X.C1FTD;
import X.C1G59;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C410370FwG;
import X.C430610Gno;
import X.C500380Jd3;
import X.C701690RXo;
import X.C715310Ruw;
import X.C722760SGp;
import X.C739390Ssg;
import X.C746380T9l;
import X.C747830TFa;
import X.C748930TJg;
import X.C749740TMj;
import X.C754890Tca;
import X.C757540Tgr;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.collect.Lists;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.commercialize.model.PublishExtensionModel;
import com.ss.android.ugc.aweme.common.ShareContext;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.images.HDRInfo;
import com.ss.android.ugc.aweme.images.ImageAlbumData;
import com.ss.android.ugc.aweme.images.ImageEditBean;
import com.ss.android.ugc.aweme.images.ImageFilterInfo;
import com.ss.android.ugc.aweme.images.ImageStickerInfo;
import com.ss.android.ugc.aweme.images.OriginalImageInfo;
import com.ss.android.ugc.aweme.images.PreviewImageInfo;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.miniapp_api.model.MicroAppInfo;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.music.model.MusicTrimState;
import com.ss.android.ugc.aweme.out.AVExternalServiceImpl;
import com.ss.android.ugc.aweme.photo.publish.AwemePermissionModifierTag;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.services.composer.IntentExtKt;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.android.ugc.aweme.setting.PublishVideoTitleExperiment;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.AVNationalTask;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import com.ss.android.ugc.aweme.shortvideo.chapter.ChapterLaunchConfig;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.edit.MicroAppModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModelExt;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.interact.MainBusinessContext;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditMusicModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditPermissionModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.music.InfiniAudioModel;
import com.ss.android.ugc.aweme.shortvideo.model.MusicModel;
import com.ss.android.ugc.aweme.shortvideo.ui.ImagesPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.ui.VideoPublishActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.helper.NationalTaskFetcher;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.ImageAlbumMusicInfo;
import com.ss.ugc.aweme.PreviewConfig;
import com.ss.ugc.aweme.TimerInfoStruct;
import com.ss.ugc.aweme.XiGuaBaseInfo;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.ChargeContentModel;
import com.ss.ugc.aweme.creative.MusicClipData;
import com.ss.ugc.aweme.creative.PublishModel;
import com.ss.ugc.aweme.poi.POIModel;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS241S0300000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes11.dex */
public final class PublishServicesKtAdapterKt {
    public static final MicroAppModel microAppInfoToMicroAppModel(MicroAppInfo microAppInfo) {
        Intrinsics.checkNotNullParameter(microAppInfo, "microAppInfo");
        MicroAppModel microAppModel = new MicroAppModel();
        microAppModel.setAppId(microAppInfo.getAppId());
        microAppModel.setAppName(microAppInfo.getName());
        microAppModel.setAppTitle(microAppInfo.getTitle());
        microAppModel.setDescription(microAppInfo.getDesc());
        microAppModel.setAppUrl(microAppInfo.getWebUrl());
        microAppModel.setSchema(microAppInfo.getSchema());
        microAppModel.setExtra("");
        microAppModel.setCardCode("");
        microAppModel.setCardImage("");
        return microAppModel;
    }

    public static final POIModel poiStructToPoiModel(PoiStruct poiStruct) {
        Intrinsics.checkNotNullParameter(poiStruct, "poiStruct");
        POIModel pOIModel = new POIModel(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0L, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), null, null);
        pOIModel.setPoiId(poiStruct.poiId);
        pOIModel.setPoiAddress(poiStruct.getAddressStr());
        pOIModel.setPoiBackendType(poiStruct.getBackendTypeCode());
        pOIModel.setSelectPoiId(poiStruct.poiId);
        pOIModel.setSelectPoiName(poiStruct.poiName);
        pOIModel.setPoiLatitude(poiStruct.poiLatitude);
        pOIModel.setPoiLongitude(poiStruct.poiLongitude);
        return pOIModel;
    }

    public static final Intent toIntent(VideoPublishConfig videoPublishConfig) {
        Serializable serializable;
        Intent intent = new Intent();
        intent.putExtra("creation_id", videoPublishConfig.getCreationId());
        intent.putExtra("shoot_way", videoPublishConfig.getShootWay());
        intent.putExtra("extra_share_context", videoPublishConfig.getShareContext());
        List<AVChallenge> challenges = videoPublishConfig.getChallenges();
        if ((challenges instanceof Serializable) && (serializable = (Serializable) challenges) != null) {
            intent.putExtra("challenge", serializable);
        }
        String musicOrigin = videoPublishConfig.getMusicOrigin();
        if (musicOrigin != null) {
            intent.putExtra("music_origin", musicOrigin);
        }
        Integer launchFlag = videoPublishConfig.getLaunchFlag();
        if (launchFlag != null) {
            intent.addFlags(launchFlag.intValue());
        }
        return intent;
    }

    public static final Intent imagePublishIntent(Context context, VideoPublishEditModel model) {
        ShareContext shareContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intent intent = new Intent();
        MainBusinessContext mainBusinessContext = model.getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null) {
            intent.putExtra("extra_share_context", shareContext);
        }
        intent.putExtra("args", (Serializable) model);
        IntentExtKt.putComposerCreationData(intent, model.getCreation());
        intent.putExtra("publish_page_launch_point", "composer");
        intent.setClass(context, ImagesPublishActivity.class);
        return intent;
    }

    public static final void enterPublishPage(Context context, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        if (!FileUtils.LIZJ(videoPublishConfig.getFilePath())) {
            CreativeStyleToastFactory.LIZJ(context, C739390Ssg.LIZJ(R.string.__res_0x7f1171f2));
            return;
        }
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        C701690RXo.LJ().LJI(null, false);
        VideoPublishEditModelExt.LJJIIJZLJL(videoPublishEditModel, videoPublishConfig);
        VideoPublishEditModelExt.LJIILJJIL(videoPublishEditModel, videoPublishConfig);
        trySetCommerceNationalTaskInfo(context, videoPublishConfig, videoPublishEditModel);
        AVExternalServiceImpl.LIZ().publishService().anchorMonitoringMob(videoPublishEditModel.getEditContextModel().getCreationId(), videoPublishEditModel.getEditReportModel().getEnterFrom(), videoPublishEditModel.getEditReportModel().getShootWay(), videoPublishEditModel.getCommerceModel(), videoPublishEditModel.microAppModel, videoPublishEditModel.getPOIModel(), videoPublishEditModel.getEditReportModel().getNonCommerceAnchor(), "start_publish");
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, videoPublishIntent(context, videoPublishEditModel, videoPublishConfig));
        Function1<Boolean, Unit> onFinish = videoPublishConfig.getOnFinish();
        if (onFinish != null) {
            onFinish.invoke(Boolean.TRUE);
        }
    }

    public static final void quickPublish(FragmentActivity activity, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quickPublish enterFrom: ");
        sb.append(videoPublishConfig.getEnterFrom());
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (!FileUtils.LIZJ(videoPublishConfig.getFilePath())) {
            CreativeStyleToastFactory.LIZJ(activity, C739390Ssg.LIZJ(R.string.__res_0x7f1171f2));
            return;
        }
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        VideoPublishEditModelExt.LJJIIJZLJL(videoPublishEditModel, videoPublishConfig);
        VideoPublishEditModelExt.LJIILJJIL(videoPublishEditModel, videoPublishConfig);
        processPublishContent(videoPublishEditModel, videoPublishConfig);
        trySetCommerceNationalTaskInfo(activity, videoPublishConfig, videoPublishEditModel);
        new C746380T9l(activity, videoPublishEditModel, videoPublishConfig).LIZ(videoPublishConfig.getObservePublishId());
    }

    public static final void processPublishContent(VideoPublishEditModel videoPublishEditModel, VideoPublishConfig videoPublishConfig) {
        String strRelease;
        ArrayList<AVChallenge> nonRedundantChallenges;
        ArrayList arrayList = new ArrayList();
        String publishTitle = videoPublishConfig.getPublishTitle();
        if (publishTitle != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(publishTitle);
            sb.append(' ');
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        ChallengeCenter challengeCenter = videoPublishEditModel.getChallengeCenter();
        if (challengeCenter != null && (nonRedundantChallenges = challengeCenter.getNonRedundantChallenges()) != null) {
            Iterator<AVChallenge> it = nonRedundantChallenges.iterator();
            while (it.hasNext()) {
                String str = it.next().challengeName;
                Intrinsics.checkNotNull(str);
                if (!StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) str, false, 2, (Object) null)) {
                    C757540Tgr c757540TgrLIZ = C0TYL.LIZ(strRelease, str);
                    arrayList.add(c757540TgrLIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(c757540TgrLIZ.LIZJ);
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            C757540Tgr c757540Tgr = (C757540Tgr) it2.next();
            TextExtraStruct textExtraStruct = new TextExtraStruct();
            textExtraStruct.setType(1);
            String tagStr = c757540Tgr.LIZJ;
            Intrinsics.checkNotNullExpressionValue(tagStr, "tagStr");
            Locale locale = Locale.getDefault();
            Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
            String lowerCase = tagStr.toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            textExtraStruct.setHashTagName(StringsKt__StringsKt.trim((CharSequence) StringsKt__StringsJVMKt.replace$default(lowerCase, "#", "", false, 4, (Object) null)).toString());
            textExtraStruct.setStart(c757540Tgr.LIZ);
            textExtraStruct.setEnd(c757540Tgr.LIZIZ);
            arrayList2.add(textExtraStruct);
        }
        videoPublishEditModel.getPublishModel().setText(strRelease);
        videoPublishEditModel.getPublishModel().setTextExtra(arrayList2);
    }

    public static final void quickImageAlbumPublish(FragmentActivity activity, VideoPublishConfig videoPublishConfig) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("quickImageAlbumPublish enterFrom: ");
        sb.append(videoPublishConfig.getEnterFrom());
        C1G59.LJIILIIL(c0ghi, StringBuilderCache.release(sb));
        if (C410370FwG.LIZ(videoPublishConfig.getImagePathList())) {
            CreativeStyleToastFactory.LIZJ(activity, C739390Ssg.LIZJ(R.string.__res_0x7f1171f2));
            return;
        }
        VideoPublishEditModel videoPublishEditModel = new VideoPublishEditModel();
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        MediaModel mediaModel = new MediaModel(0L);
        videoPublishEditModel.setNewVersion(3);
        videoPublishEditModel.mWorkspace = C1FEZ.LIZ();
        ArrayList arrayList = new ArrayList();
        List<String> imagePathList = videoPublishConfig.getImagePathList();
        Intrinsics.checkNotNull(imagePathList);
        for (String str : imagePathList) {
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(str, options);
            arrayList.add(new ImageEditBean(new OriginalImageInfo(str, options.outWidth, options.outHeight, 1.0f, str, null), new ImageFilterInfo("", "", "", 0.0f, null, ""), new HDRInfo(false), new ImageStickerInfo(new ArrayList()), options.outWidth, options.outHeight, null, "", new PreviewImageInfo(null, false, null, false, null), null, null, null, null));
        }
        videoPublishEditModel.setImageAlbumData(new ImageAlbumData(arrayList, null, null, null));
        ImageEditBean imageEditBean = (ImageEditBean) CollectionsKt___CollectionsKt.firstOrNull((List) videoPublishEditModel.getImageAlbumData().getImageAlbumItems());
        if (imageEditBean != null) {
            mediaModel.setFileLocalUriPath(imageEditBean.getOriginalImageInfo().getFilePath());
            videoPublishEditModel.getTranscodingModel().setOutputWidth(imageEditBean.getWidth());
            videoPublishEditModel.getTranscodingModel().setOutputHeight(imageEditBean.getHeight());
            videoPublishEditModel.mVideoCanvasHeight = imageEditBean.getWidth();
            videoPublishEditModel.mVideoCanvasWidth = imageEditBean.getHeight();
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(new VideoSegment(mediaModel));
        Workspace mWorkspace = videoPublishEditModel.mWorkspace;
        Intrinsics.checkNotNullExpressionValue(mWorkspace, "mWorkspace");
        videoPublishEditModel.setPreviewInfo(C0SB9.LIZ(true, mWorkspace, arrayList2, new long[]{-1, -1}));
        VideoPublishEditModelExt.LJIILJJIL(videoPublishEditModel, videoPublishConfig);
        processPublishContent(videoPublishEditModel, videoPublishConfig);
        trySetCommerceNationalTaskInfo(activity, videoPublishConfig, videoPublishEditModel);
        new C746380T9l(activity, videoPublishEditModel, videoPublishConfig).LIZ(videoPublishConfig.getObservePublishId());
    }

    public static final void internalStartEditAwemeActivity(Activity activity, VideoPublishConfig videoPublishConfig, Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        internalStartEditAwemeActivity2(activity, videoPublishConfig, aweme);
    }

    public static final void internalStartEditAwemeActivity2(final Activity activity, final VideoPublishConfig videoPublishConfig, final Aweme aweme) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(videoPublishConfig, "videoPublishConfig");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.utils.PublishServicesKtAdapterKt.internalStartEditAwemeActivity2.1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<CreationData> emitter) throws JSONException {
                boolean z;
                int privateStatus;
                boolean z2;
                String strSubstring;
                String strSubstring2;
                MusicModel musicModelConvertToMusicModel;
                List<String> urlList;
                String str;
                Long lValueOf;
                Long lValueOf2;
                Integer numValueOf;
                Long lValueOf3;
                TimerInfoStruct timerInfoStruct;
                Long publishTime;
                UrlModel icon;
                T next;
                String text;
                CharSequence charSequenceSubSequence;
                String text2;
                CharSequence charSequenceSubSequence2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                CreationData creationData = new CreationData();
                creationData.getEditContextModel().setCreationId(UUID.randomUUID().toString());
                C749740TMj.LIZIZ(creationData, videoPublishConfig);
                Activity context = activity;
                Aweme aweme2 = aweme;
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(aweme2, "aweme");
                if (PublishVideoTitleExperiment.INSTANCE.isOpen() && !TextUtils.isEmpty(aweme2.itemTitle)) {
                    creationData.getPublishModel().setTitle(aweme2.itemTitle);
                    creationData.getPublishModel().setText(aweme2.caption);
                    List<TextExtraStruct> textExtra = aweme2.getTextExtra();
                    if (textExtra != null) {
                        creationData.getPublishModel().setTextExtra(new ArrayList());
                        Iterator<T> it = textExtra.iterator();
                        while (it.hasNext()) {
                            TextExtraStruct textExtraStructM943clone = ((TextExtraStruct) it.next()).m943clone();
                            Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
                            textExtraStructM943clone.setStart(textExtraStructM943clone.captionStart);
                            textExtraStructM943clone.setEnd(textExtraStructM943clone.captionEnd);
                            creationData.getPublishModel().getTextExtra().add(textExtraStructM943clone);
                        }
                    }
                } else {
                    creationData.getPublishModel().setText(aweme2.getDesc());
                    List<TextExtraStruct> textExtra2 = aweme2.getTextExtra();
                    if (textExtra2 != null) {
                        PublishModel publishModel = creationData.getPublishModel();
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it2 = textExtra2.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(((TextExtraStruct) it2.next()).m943clone());
                        }
                        publishModel.setTextExtra(arrayList);
                    }
                }
                if (aweme2.getTextExtra() != null && (!r4.isEmpty())) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    PublishModel publishModel2 = creationData.getPublishModel();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(publishModel2.getText());
                    sb.append(' ');
                    publishModel2.setText(StringBuilderCache.release(sb));
                }
                List<TextExtraStruct> textExtra3 = aweme2.getTextExtra();
                int i = 7;
                if (textExtra3 != null) {
                    Iterator<T> it3 = textExtra3.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            next = it3.next();
                            TextExtraStruct textExtraStruct = (TextExtraStruct) next;
                            if (textExtraStruct.getType() != 7 && textExtraStruct.getType() != 8) {
                                break;
                            }
                        } else {
                            next = (T) null;
                            break;
                        }
                    }
                    TextExtraStruct textExtraStruct2 = next;
                    if (textExtraStruct2 != null) {
                        if (textExtraStruct2.getSubtype() == 1 && (text2 = creationData.getPublishModel().getText()) != null && (charSequenceSubSequence2 = text2.subSequence(textExtraStruct2.getStart(), textExtraStruct2.getEnd())) != null && charSequenceSubSequence2.length() != 0) {
                            PublishModel publishModel3 = creationData.getPublishModel();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(context.getString(R.string.__res_0x7f1126ba, charSequenceSubSequence2));
                            sb2.append(' ');
                            publishModel3.setFixChain(StringBuilderCache.release(sb2));
                        }
                        if (textExtraStruct2.getSubtype() == 2 && (text = creationData.getPublishModel().getText()) != null && (charSequenceSubSequence = text.subSequence(textExtraStruct2.getStart(), textExtraStruct2.getEnd())) != null && charSequenceSubSequence.length() != 0) {
                            PublishModel publishModel4 = creationData.getPublishModel();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(context.getString(R.string.__res_0x7f11168f, charSequenceSubSequence));
                            sb3.append(' ');
                            publishModel4.setFixChain(StringBuilderCache.release(sb3));
                        }
                        if (textExtraStruct2.getSubtype() == 10) {
                            creationData.getPublishModel().setFixChain("#AI扩图 ");
                        }
                    }
                }
                String creationId = creationData.getEditContextModel().getCreationId();
                if (creationId == null) {
                    creationId = C500380Jd3.LIZ();
                }
                EditPermissionModel editPermissionModel = creationData.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
                C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.EDIT_AWEME_MODIFY_TO_REMOVE, creationId, null);
                AwemeStatus status = aweme2.getStatus();
                if (status != null) {
                    privateStatus = status.getPrivateStatus();
                } else {
                    privateStatus = -1;
                }
                C748930TJg.LJIIJ(privateStatus, c1ftd, editPermissionModel);
                EditPermissionModel editPermissionModel2 = creationData.getEditPermissionModel();
                Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
                C747830TFa.LIZIZ(editPermissionModel2, creationId);
                XiGuaBaseInfo xiGuaBaseInfo = aweme2.xiguaBaseInfo;
                if (xiGuaBaseInfo != null) {
                    creationData.getEditPermissionModel().setXgPrivateType(Integer.valueOf(xiGuaBaseInfo.status));
                }
                List<Challenge> challengeList = aweme2.getChallengeList();
                if (challengeList != null) {
                    ArrayList arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(challengeList, C1346840l2l.a));
                    Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
                    creationData.getEditChallengeModel().setChallengeList(arrayListNewArrayList);
                    if (creationData.getEditChallengeModel().getChallengeCenter() == null) {
                        creationData.getEditChallengeModel().setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
                    }
                    ChallengeCenter challengeCenter = creationData.getEditChallengeModel().getChallengeCenter();
                    if (challengeCenter != null) {
                        Iterator it4 = arrayListNewArrayList.iterator();
                        while (it4.hasNext()) {
                            AVChallenge aVChallenge = (AVChallenge) it4.next();
                            if (!challengeCenter.hasChallenge(aVChallenge)) {
                                challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.PUBLISH, aVChallenge);
                            }
                        }
                    }
                }
                PublishServicesKtAdapterKt.trySetCommerceNationalTaskInfo(activity, videoPublishConfig, creationData);
                String aid = aweme.getAid();
                if (aid != null) {
                    creationData.getPublishMobData().setAwemeId(aid);
                }
                creationData.getPublishMobData().setEditAwemeAfterPublish(true);
                PoiStruct poiStruct = aweme.getPoiStruct();
                if (poiStruct != null) {
                    creationData.setPOIModel(PublishServicesKtAdapterKt.poiStructToPoiModel(poiStruct));
                }
                AnchorInfo anchorInfo = aweme.getAnchorInfo();
                if (anchorInfo != null) {
                    Anchor anchor = new Anchor(null, -1, null, null, null, 0, null, null, null, null, null, new LinkedHashMap(), new LinkedHashMap(), null, new LinkedHashMap(), null);
                    anchor.setId(anchorInfo.getId());
                    anchor.setTitle(anchorInfo.getTitle());
                    anchor.setContent(anchorInfo.getContent());
                    Integer type = anchorInfo.getType();
                    Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                    anchor.setType(type.intValue());
                    anchor.setIcon(anchorInfo.getIcon());
                    anchor.setMpUrl(anchorInfo.getMpUrl());
                    anchor.setOpenUrl(anchorInfo.getOpenUrl());
                    anchor.setWebUrl(anchorInfo.getWebUrl());
                    anchor.setFrom("outer_add");
                    creationData.getCommerceModel().setAnchor(anchor);
                }
                MicroAppInfo microAppInfo = aweme.getMicroAppInfo();
                if (microAppInfo != null) {
                    Aweme aweme3 = aweme;
                    MicroAppModel microAppModel = creationData.getMiniAppModel().getMicroAppModel();
                    if (microAppModel != null) {
                        microAppModel.setAppId(microAppInfo.getAppId());
                    }
                    creationData.getMiniAppModel().setMicroAppModel(PublishServicesKtAdapterKt.microAppInfoToMicroAppModel(microAppInfo));
                    PublishExtensionModel publishExtensionModel = new PublishExtensionModel();
                    publishExtensionModel.anchorId = microAppInfo.getAppId();
                    publishExtensionModel.anchorBusinessType = microAppInfo.getType();
                    publishExtensionModel.anchorTitle = microAppInfo.getTitle();
                    publishExtensionModel.anchorContent = microAppInfo.getDesc();
                    AnchorInfo anchorInfo2 = aweme3.getAnchorInfo();
                    if (anchorInfo2 != null) {
                        icon = anchorInfo2.getIcon();
                    } else {
                        icon = null;
                    }
                    publishExtensionModel.anchorIcon = icon;
                    creationData.setCommerceModel(C2317371Fga.LJIIJJI.buildCommerceModel(PublishExtensionModel.toString(publishExtensionModel), null));
                }
                List<TextExtraStruct> textExtra4 = aweme.getTextExtra();
                if (textExtra4 != null) {
                    PublishModel publishModel5 = creationData.getPublishModel();
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it5 = textExtra4.iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(((TextExtraStruct) it5.next()).m943clone());
                    }
                    publishModel5.setTextExtra(arrayList2);
                }
                VideoControl videoControl = aweme.getVideoControl();
                if (videoControl != null && videoControl.timerStatus == 0) {
                    PublishModel publishModel6 = creationData.getPublishModel();
                    VideoControl videoControl2 = aweme.getVideoControl();
                    if (videoControl2 != null && (timerInfoStruct = videoControl2.timerInfo) != null && (publishTime = timerInfoStruct.getPublishTime()) != null) {
                        lValueOf3 = Long.valueOf(publishTime.longValue() * 1000);
                    } else {
                        lValueOf3 = null;
                    }
                    publishModel6.setPublicTime(lValueOf3);
                }
                Pattern pattern = C0TJP.LIZ;
                if (aweme.images != null && (!r9.isEmpty())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 || C0TJP.LIZLLL(creationData)) {
                    ALog.d("IndependentCaption", "<restoreCaptionAndExtra>");
                    Iterator<TextExtraStruct> it6 = creationData.getPublishModel().getTextExtra().iterator();
                    int end = 0;
                    int end2 = 0;
                    while (it6.hasNext()) {
                        TextExtraStruct next2 = it6.next();
                        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
                        TextExtraStruct textExtraStruct3 = next2;
                        if (textExtraStruct3.getType() == i) {
                            end = textExtraStruct3.getEnd() - textExtraStruct3.getStart();
                            it6.remove();
                        } else {
                            if (textExtraStruct3.getType() == 8) {
                                end2 = textExtraStruct3.getEnd() - textExtraStruct3.getStart();
                                it6.remove();
                            }
                            i = 7;
                        }
                    }
                    List<TextExtraStruct> textExtra5 = creationData.getPublishModel().getTextExtra();
                    if (textExtra5 != null) {
                        for (TextExtraStruct textExtraStruct4 : textExtra5) {
                            int i2 = end + end2;
                            textExtraStruct4.setStart(textExtraStruct4.getStart() - i2);
                            textExtraStruct4.setEnd(textExtraStruct4.getEnd() - i2);
                        }
                    }
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("<restoreCaptionAndExtra>   original-text = ");
                    sb4.append(creationData.getPublishModel().getText());
                    sb4.append(", captionOffset = <");
                    sb4.append(end);
                    sb4.append(">, splitOffset = <");
                    sb4.append(end2);
                    sb4.append('>');
                    ALog.d("IndependentCaption", StringBuilderCache.release(sb4));
                    String text3 = creationData.getPublishModel().getText();
                    if (text3 != null && !StringsKt__StringsKt.isBlank(text3)) {
                        PublishModel publishModel7 = creationData.getPublishModel();
                        String text4 = creationData.getPublishModel().getText();
                        if (text4 != null) {
                            strSubstring = text4.substring(0, end);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        } else {
                            strSubstring = null;
                        }
                        publishModel7.setTitle(strSubstring);
                        String text5 = creationData.getPublishModel().getText();
                        if (text5 != null) {
                            strSubstring2 = text5.substring(end + end2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                        } else {
                            strSubstring2 = null;
                        }
                        PublishModel publishModel8 = creationData.getPublishModel();
                        if (strSubstring2 == null || StringsKt__StringsKt.isBlank(strSubstring2)) {
                            strSubstring2 = null;
                        }
                        publishModel8.setText(strSubstring2);
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("<restoreCaptionAndExtra>   title = <");
                        sb5.append(creationData.getPublishModel().getTitle());
                        sb5.append(">, text = <");
                        sb5.append(creationData.getPublishModel().getText());
                        sb5.append('>');
                        ALog.d("IndependentCaption", StringBuilderCache.release(sb5));
                    }
                }
                AwemeStatus status2 = aweme.getStatus();
                if (status2 != null && status2.getExcludeStatus() > 0) {
                    EditPermissionModel editPermissionModel3 = creationData.getEditPermissionModel();
                    Intrinsics.checkNotNullExpressionValue(editPermissionModel3, "getEditPermissionModel(...)");
                    AwemePermissionModifierTag awemePermissionModifierTag = AwemePermissionModifierTag.OLD_EDIT_AWEME_CREATE_MODEL_INFINI;
                    String creationId2 = creationData.getEditContextModel().getCreationId();
                    if (creationId2 == null) {
                        creationId2 = C500380Jd3.LIZ();
                    }
                    C748930TJg.LJIIJ(3, new C1FTD(awemePermissionModifierTag, creationId2, null), editPermissionModel3);
                    C747830TFa.LIZ(3);
                    emitter.onSuccess(creationData);
                } else {
                    emitter.onSuccess(creationData);
                }
                if (C1693080u3D.LIZLLL(aweme)) {
                    ChargeContentModel chargeContentModel = new ChargeContentModel(0L, "", "", null, null, null, null, new LinkedHashMap(), null, null, null, null, null, new ArrayList(), null);
                    ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
                    if (contentChargeStruct != null) {
                        PreviewConfig previewConfig = contentChargeStruct.previewConfig;
                        if (previewConfig != null) {
                            lValueOf = Long.valueOf(previewConfig.endTime);
                        } else {
                            lValueOf = null;
                        }
                        chargeContentModel.setTrialTime(lValueOf);
                        PreviewConfig previewConfig2 = contentChargeStruct.previewConfig;
                        if (previewConfig2 != null) {
                            lValueOf2 = Long.valueOf(previewConfig2.startTime);
                        } else {
                            lValueOf2 = null;
                        }
                        chargeContentModel.setTrialStartTime(lValueOf2);
                        PreviewConfig previewConfig3 = contentChargeStruct.previewConfig;
                        if (previewConfig3 != null) {
                            numValueOf = Integer.valueOf(previewConfig3.setType);
                        } else {
                            numValueOf = null;
                        }
                        chargeContentModel.setTrialTimeType(numValueOf);
                    }
                    EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
                    if (entertainmentProductStruct != null) {
                        String str2 = entertainmentProductStruct.title;
                        String str3 = "";
                        if (str2 == null) {
                            str2 = "";
                        }
                        chargeContentModel.setProductTitle(str2);
                        UrlModel urlModel = entertainmentProductStruct.coverUrl;
                        if (urlModel != null && (urlList = urlModel.getUrlList()) != null && (str = urlList.get(0)) != null) {
                            str3 = str;
                        }
                        chargeContentModel.setCoverUri(str3);
                    }
                    creationData.getPublishModel().setChargeInfo(chargeContentModel);
                }
                if (aweme.is24Story == 1) {
                    creationData.getQuickStoryModel().set24Story(Boolean.TRUE);
                    creationData.getQuickStoryModel().setFriendPanel(Integer.valueOf(aweme.isFriendPanel));
                }
                InfiniAudioModel audioData = creationData.getEditorData().getAudioData();
                C1DWM c1dwm = new C1DWM();
                Music music = aweme.getMusic();
                if (music != null) {
                    musicModelConvertToMusicModel = music.convertToMusicModel();
                } else {
                    musicModelConvertToMusicModel = null;
                }
                AVMusic aVMusicApply = c1dwm.apply(musicModelConvertToMusicModel);
                if (aVMusicApply != null) {
                    ImageAlbumMusicInfo imageAlbumMusicInfo = aweme.imageAlbumMusicInfo;
                    if (imageAlbumMusicInfo != null) {
                        aVMusicApply.setMusicTrimState(new MusicTrimState(imageAlbumMusicInfo.beginTime, imageAlbumMusicInfo.endTime, 0, UserPublishActiveness.INVALID_VALUE));
                    }
                } else {
                    aVMusicApply = null;
                }
                audioData.setMusic(aVMusicApply, C722760SGp.LIZ, null);
                ImageAlbumMusicInfo imageAlbumMusicInfo2 = aweme.imageAlbumMusicInfo;
                if (imageAlbumMusicInfo2 != null) {
                    EditMusicModel musicModel = creationData.getEditorData().getAudioData().getMusicModel();
                    MusicClipData bgmClipRange = musicModel.getBgmClipRange();
                    if (bgmClipRange != null) {
                        bgmClipRange.setStart(imageAlbumMusicInfo2.beginTime);
                    }
                    Integer numValueOf2 = Integer.valueOf(imageAlbumMusicInfo2.endTime - imageAlbumMusicInfo2.beginTime);
                    if (numValueOf2.intValue() > 0) {
                        int iIntValue = numValueOf2.intValue();
                        MusicClipData bgmClipRange2 = musicModel.getBgmClipRange();
                        if (bgmClipRange2 != null) {
                            bgmClipRange2.setDuration(iIntValue);
                        }
                    }
                    musicModel.setMusicVolume(imageAlbumMusicInfo2.volume / 100.0d);
                }
            }
        }).map(new PublishServicesKtAdapterKt$sam$io_reactivex_functions_Function$0(new ALambdaS902S0100000_18(aweme, 92))).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new PublishServicesKtAdapterKt$sam$io_reactivex_functions_Consumer$0(new ALambdaS491S0200000_18(activity, aweme, 32)), new PublishServicesKtAdapterKt$sam$io_reactivex_functions_Consumer$0(AFLambdaS375S0000000_18.get$arr$(41)));
    }

    public static final void trySetCommerceNationalTaskInfo(Context context, VideoPublishConfig videoPublishConfig, BaseShortVideoContext baseShortVideoContext) {
        Bundle shareRequestBundle;
        final Bundle bundle;
        AVNationalTask aVNationalTaskLIZIZ;
        ShareContext shareContext = videoPublishConfig.getShareContext();
        if (shareContext != null && (shareRequestBundle = shareContext.getShareRequestBundle()) != null && (bundle = shareRequestBundle.getBundle("_bytedance_params_extra")) != null && (aVNationalTaskLIZIZ = NationalTaskFetcher.LIZIZ(bundle, context, C430610Gno.LIZ(context), true)) != null) {
            if (baseShortVideoContext instanceof VideoPublishEditModel) {
                C754890Tca.LIZ((VideoPublishEditModel) baseShortVideoContext, aVNationalTaskLIZIZ);
            } else if (baseShortVideoContext instanceof CreationData) {
                C754890Tca.LIZIZ((CreationData) baseShortVideoContext, aVNationalTaskLIZIZ);
            }
            Runnable runnable = new Runnable() { // from class: com.ss.android.ugc.aweme.services.utils.PublishServicesKtAdapterKt$trySetCommerceNationalTaskInfo$1$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String string = bundle.getString("uid");
                    Context validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity == null) {
                        validTopActivity = C1891780zDh.LIZ();
                    }
                    NationalTaskFetcher.LIZ(validTopActivity, string, false);
                }
            };
            ArrayList<Runnable> arrayList = C754890Tca.LIZ;
            if (!arrayList.contains(runnable)) {
                arrayList.add(runnable);
            }
        }
    }

    public static final Intent videoPublishIntent(Context context, VideoPublishEditModel model, VideoPublishConfig videoPublishConfig) {
        Intent intent;
        ShareContext shareContext;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        if (videoPublishConfig == null || (intent = toIntent(videoPublishConfig)) == null) {
            intent = new Intent();
        }
        MainBusinessContext mainBusinessContext = model.getMainBusinessContext();
        if (mainBusinessContext != null && (shareContext = mainBusinessContext.getShareContext()) != null) {
            intent.putExtra("extra_share_context", shareContext);
        }
        C715310Ruw.LJ("PublishServiceKtAdapter#videoPublishIntent", new ALambdaS848S0100000_17(model, 169));
        intent.putExtra("args", (Serializable) model);
        IntentExtKt.putComposerCreationData(intent, model.getCreation());
        intent.setClass(context, VideoPublishActivity.class);
        return intent;
    }

    public static final void processUpdateContent(VideoPublishEditModel videoPublishEditModel, Context context, Aweme aweme) {
        long duration;
        boolean z;
        int privateStatus;
        TimerInfoStruct timerInfoStruct;
        Long publishTime;
        List<String> urlList;
        String str;
        Long lValueOf;
        Integer numValueOf;
        TextExtraStruct textExtraStruct;
        String text;
        CharSequence charSequenceSubSequence;
        String text2;
        CharSequence charSequenceSubSequence2;
        Intrinsics.checkNotNullParameter(videoPublishEditModel, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Video video = aweme.getVideo();
        if (video != null) {
            duration = video.getDuration();
        } else {
            duration = 0;
        }
        videoPublishEditModel.editVideoDuration = duration;
        if (PublishVideoTitleExperiment.INSTANCE.isOpen() && !TextUtils.isEmpty(aweme.itemTitle)) {
            videoPublishEditModel.getPublishModel().setTitle(aweme.itemTitle);
            videoPublishEditModel.getPublishModel().setText(aweme.caption);
            List<TextExtraStruct> textExtra = aweme.getTextExtra();
            if (textExtra != null) {
                videoPublishEditModel.getPublishModel().setTextExtra(new ArrayList<>());
                Iterator<T> it = textExtra.iterator();
                while (it.hasNext()) {
                    TextExtraStruct textExtraStructM943clone = ((TextExtraStruct) it.next()).m943clone();
                    Intrinsics.checkNotNullExpressionValue(textExtraStructM943clone, "clone(...)");
                    textExtraStructM943clone.setStart(textExtraStructM943clone.captionStart);
                    textExtraStructM943clone.setEnd(textExtraStructM943clone.captionEnd);
                    videoPublishEditModel.getPublishModel().getTextExtra().add(textExtraStructM943clone);
                }
            }
        } else {
            videoPublishEditModel.getPublishModel().setText(aweme.getDesc());
            List<TextExtraStruct> textExtra2 = aweme.getTextExtra();
            if (textExtra2 != null) {
                videoPublishEditModel.getPublishModel().setTextExtra(textExtra2);
            }
        }
        if (aweme.getTextExtra() != null && (!r0.isEmpty())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            PublishModel publishModel = videoPublishEditModel.getPublishModel();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(publishModel.getText());
            sb.append(' ');
            publishModel.setText(StringBuilderCache.release(sb));
        }
        List<TextExtraStruct> textExtra3 = aweme.getTextExtra();
        Long lValueOf2 = null;
        if (textExtra3 != null && (textExtraStruct = (TextExtraStruct) CollectionsKt___CollectionsKt.firstOrNull((List) textExtra3)) != null) {
            if (textExtraStruct.getSubtype() == 1 && (text2 = videoPublishEditModel.getPublishModel().getText()) != null && (charSequenceSubSequence2 = text2.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd())) != null && charSequenceSubSequence2.length() != 0) {
                PublishModel publishModel2 = videoPublishEditModel.getPublishModel();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(context.getString(R.string.__res_0x7f1126ba, charSequenceSubSequence2));
                sb2.append(' ');
                publishModel2.setFixChain(StringBuilderCache.release(sb2));
            }
            if (textExtraStruct.getSubtype() == 2 && (text = videoPublishEditModel.getPublishModel().getText()) != null && (charSequenceSubSequence = text.subSequence(textExtraStruct.getStart(), textExtraStruct.getEnd())) != null && charSequenceSubSequence.length() != 0) {
                PublishModel publishModel3 = videoPublishEditModel.getPublishModel();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(context.getString(R.string.__res_0x7f11168f, charSequenceSubSequence));
                sb3.append(' ');
                publishModel3.setFixChain(StringBuilderCache.release(sb3));
            }
        }
        EditPermissionModel editPermissionModel = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel, "getEditPermissionModel(...)");
        C1FTD c1ftd = new C1FTD(AwemePermissionModifierTag.OLD_EDIT_AWEME_MODIFY, C0TDB.LJIILIIL(videoPublishEditModel).LIZ, null);
        AwemeStatus status = aweme.getStatus();
        if (status != null) {
            privateStatus = status.getPrivateStatus();
        } else {
            privateStatus = -1;
        }
        C748930TJg.LJIIJ(privateStatus, c1ftd, editPermissionModel);
        EditPermissionModel editPermissionModel2 = videoPublishEditModel.getEditPermissionModel();
        Intrinsics.checkNotNullExpressionValue(editPermissionModel2, "getEditPermissionModel(...)");
        C747830TFa.LIZIZ(editPermissionModel2, C0TDB.LJIILIIL(videoPublishEditModel).LIZ);
        List<Challenge> challengeList = aweme.getChallengeList();
        if (challengeList != null) {
            ArrayList arrayListNewArrayList = Lists.newArrayList(Lists.LIZIZ(challengeList, C1346840l2l.a));
            Intrinsics.checkNotNullExpressionValue(arrayListNewArrayList, "newArrayList(...)");
            videoPublishEditModel.setChallenges(arrayListNewArrayList);
            if (videoPublishEditModel.getChallengeCenter() == null) {
                videoPublishEditModel.setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
            }
            ChallengeCenter challengeCenter = videoPublishEditModel.getChallengeCenter();
            if (challengeCenter != null) {
                Iterator it2 = arrayListNewArrayList.iterator();
                while (it2.hasNext()) {
                    AVChallenge aVChallenge = (AVChallenge) it2.next();
                    if (!challengeCenter.hasChallenge(aVChallenge)) {
                        challengeCenter.offerChallenge(IChallengeCenter.Type.RECORD, IChallengeCenter.Status.PUBLISH, aVChallenge);
                    }
                }
            }
        }
        if (C1693080u3D.LIZLLL(aweme)) {
            ChargeContentModel chargeContentModel = new ChargeContentModel(0L, "", "", null, null, null, null, new LinkedHashMap(), null, null, null, null, null, new ArrayList(), null);
            ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
            if (contentChargeStruct != null) {
                PreviewConfig previewConfig = contentChargeStruct.previewConfig;
                if (previewConfig != null) {
                    lValueOf = Long.valueOf(previewConfig.endTime);
                } else {
                    lValueOf = null;
                }
                chargeContentModel.setTrialTime(lValueOf);
                PreviewConfig previewConfig2 = contentChargeStruct.previewConfig;
                if (previewConfig2 != null) {
                    numValueOf = Integer.valueOf(previewConfig2.setType);
                } else {
                    numValueOf = null;
                }
                chargeContentModel.setTrialTimeType(numValueOf);
            }
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct != null) {
                String str2 = entertainmentProductStruct.title;
                String str3 = "";
                if (str2 == null) {
                    str2 = "";
                }
                chargeContentModel.setProductTitle(str2);
                UrlModel urlModel = entertainmentProductStruct.coverUrl;
                if (urlModel != null && (urlList = urlModel.getUrlList()) != null && (str = urlList.get(0)) != null) {
                    str3 = str;
                }
                chargeContentModel.setCoverUri(str3);
            }
            videoPublishEditModel.getPublishModel().setChargeInfo(chargeContentModel);
        }
        VideoControl videoControl = aweme.getVideoControl();
        if (videoControl != null && videoControl.timerStatus == 0) {
            PublishModel publishModel4 = videoPublishEditModel.getPublishModel();
            VideoControl videoControl2 = aweme.getVideoControl();
            if (videoControl2 != null && (timerInfoStruct = videoControl2.timerInfo) != null && (publishTime = timerInfoStruct.getPublishTime()) != null) {
                lValueOf2 = Long.valueOf(publishTime.longValue() * 1000);
            }
            publishModel4.setPublicTime(lValueOf2);
        }
    }

    public static final void internalStartEditAwemeChapterActivity(Activity activity, final ChapterLaunchConfig chapterConfig, final Aweme aweme, IAVPublishService.ReeditChapterCallback reeditChapterCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(chapterConfig, "chapterConfig");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2268221DjV.LIZ().LJJJJLL().initVESDK();
        Single.create(new SingleOnSubscribe() { // from class: com.ss.android.ugc.aweme.services.utils.PublishServicesKtAdapterKt.internalStartEditAwemeChapterActivity.1
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter<CreationData> emitter) throws JSONException {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                CreationData creationData = new CreationData();
                creationData.getEditContextModel().setCreationId(UUID.randomUUID().toString());
                VideoPublishConfig.Builder builder = new VideoPublishConfig.Builder("");
                builder.shootWay(chapterConfig.getShootWay());
                builder.enterFrom(chapterConfig.getEnterFrom());
                C749740TMj.LIZIZ(creationData, builder.build());
                String aid = aweme.getAid();
                if (aid != null) {
                    creationData.getPublishMobData().setAwemeId(aid);
                }
                creationData.getPublishMobData().setEditAwemeAfterPublish(true);
                emitter.onSuccess(creationData);
            }
        }).map(new PublishServicesKtAdapterKt$sam$io_reactivex_functions_Function$0(new ALambdaS491S0200000_18(aweme, chapterConfig, 33))).subscribeOn(AndroidSchedulers.mainThread()).observeOn(AndroidSchedulers.mainThread()).subscribe(new PublishServicesKtAdapterKt$sam$io_reactivex_functions_Consumer$0(new ALambdaS241S0300000_18(activity, chapterConfig, reeditChapterCallback, 20)), new PublishServicesKtAdapterKt$sam$io_reactivex_functions_Consumer$0(AFLambdaS375S0000000_18.get$arr$(42)));
    }
}
