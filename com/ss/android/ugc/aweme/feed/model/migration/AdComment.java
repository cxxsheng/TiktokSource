package com.ss.android.ugc.aweme.feed.model.migration;

import X.InterfaceC891803Tt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.ss.android.mannor_data.model.ComponentData;
import com.ss.android.mannor_data.model.styletemplatemodel.TemplateData;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.model.CommentStruct;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdMigrationUtils;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdComment implements AbsAdMigrationHandler {
    @Override // com.ss.android.ugc.aweme.feed.model.migration.AbsAdMigrationHandler
    public final void LIZ(AwemeRawAd awemeRawAd, Map<String, ComponentData> componentDataMap) {
        Object objCreateFailure;
        Object obj;
        String avatarIcon;
        Object objCreateFailure2;
        String source;
        String title;
        String buttonText;
        String commentInfo;
        long commentTime;
        int showButtonNumber;
        int useNativeIcon;
        Intrinsics.checkNotNullParameter(awemeRawAd, "awemeRawAd");
        Intrinsics.checkNotNullParameter(componentDataMap, "componentDataMap");
        ComponentData componentData = componentDataMap.get("1270");
        if (componentData != null) {
            String commentNickName = null;
            if (componentData.getDataModel() != null) {
                Object dataModel = componentData.getDataModel();
                if (!(dataModel instanceof TemplateData)) {
                    dataModel = null;
                }
                obj = (TemplateData) dataModel;
            } else {
                try {
                    objCreateFailure = (InterfaceC891803Tt) new Gson().fromJson(componentData.getData(), new TypeToken<TemplateData>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.AdComment$doMigration$lambda$1$$inlined$getDecodedDataModel$1
                    }.getType());
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.mig.adc6", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                obj = (InterfaceC891803Tt) objCreateFailure;
                componentData.setDataModel(obj);
            }
            TemplateData templateData = (TemplateData) obj;
            CommentStruct commentStruct = new CommentStruct();
            if (templateData != null) {
                avatarIcon = templateData.getAvatarIcon();
            } else {
                avatarIcon = null;
            }
            try {
                AwemeRawAdMigrationUtils.INSTANCE.getClass();
                Gson gsonLIZIZ = AwemeRawAdMigrationUtils.LIZIZ();
                if (gsonLIZIZ != null) {
                    objCreateFailure2 = gsonLIZIZ.fromJson(avatarIcon, new TypeToken<UrlModel>() { // from class: com.ss.android.ugc.aweme.feed.model.migration.AdComment$doMigration$lambda$1$lambda$0$$inlined$stringToBean$1
                    }.getType());
                } else {
                    objCreateFailure2 = null;
                }
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.f.mo.mig.adc6", "domig", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                objCreateFailure2 = null;
            }
            commentStruct.setAvatarIcon((UrlModel) objCreateFailure2);
            if (templateData != null) {
                source = templateData.getSource();
            } else {
                source = null;
            }
            commentStruct.setSource(source);
            if (templateData != null) {
                title = templateData.getTitle();
            } else {
                title = null;
            }
            commentStruct.setTitle(title);
            if (templateData != null) {
                buttonText = templateData.getButtonText();
            } else {
                buttonText = null;
            }
            commentStruct.setButtonText(buttonText);
            if (templateData != null) {
                commentInfo = templateData.getCommentInfo();
            } else {
                commentInfo = null;
            }
            commentStruct.setCommentInfo(commentInfo);
            if (templateData != null) {
                commentNickName = templateData.getCommentNickName();
            }
            commentStruct.setCommentNickName(commentNickName);
            if (templateData != null) {
                commentTime = templateData.getCommentTime();
            } else {
                commentTime = 0;
            }
            commentStruct.setCommentTime(commentTime);
            boolean commentAreaSwitch = false;
            if (templateData != null) {
                showButtonNumber = templateData.getShowButtonNumber();
            } else {
                showButtonNumber = 0;
            }
            commentStruct.setShowButtonNumber(showButtonNumber);
            if (templateData != null) {
                useNativeIcon = templateData.getUseNativeIcon();
            } else {
                useNativeIcon = 0;
            }
            commentStruct.setUseNativeIcon(useNativeIcon);
            awemeRawAd.setCommentArea(commentStruct);
            if (templateData != null) {
                commentAreaSwitch = templateData.getCommentAreaSwitch();
            }
            awemeRawAd.setCommentAreaSwitch(commentAreaSwitch);
        }
    }
}
