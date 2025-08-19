package com.ss.android.ugc.aweme.services.mvtheme;

import X.AbstractC423170Gbo;
import X.C423120Gbj;
import X.C423130Gbk;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ToolsTemplateServiceDefault implements IToolsTemplateService {
    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public boolean checkEnableMusicBeatTemplateAnchorShow(String authorUid) {
        Intrinsics.checkNotNullParameter(authorUid, "authorUid");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public boolean checkMusicBeatTemplateAnchorFeatureBits(String str) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public Object createMusicBeatTemplateAnchor(Object obj, ViewGroup parent, String eventType, Activity activity) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public Fragment createTemplateDetailFragment(NewMvItem feedItem, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public boolean getCachedTemplateCollectStatus(long j) {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public int getCurrentDetailItemPosition() {
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public boolean hideChooseTemplateScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public boolean isForceUseNLETemplate() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public void routerMvDetailActivity(Context context, Intent intent, List<NewMvItem> list, int i, AbstractC423170Gbo abstractC423170Gbo, View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public void showChooseTemplateScene(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public void startChooseMediaAlbumForCutsame(Activity activity, NewMvItem mvItem, Bundle bundle, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(mvItem, "mvItem");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public Observable<C423120Gbj> collectTemplate(long j, int i, int i2) {
        Observable<C423120Gbj> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }

    @Override // com.ss.android.ugc.aweme.services.mvtheme.IToolsTemplateService
    public Observable<C423130Gbk> requestMergedCollectionTemplateList(int i, long j, int i2, Map<String, ? extends Object> map) {
        Observable<C423130Gbk> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }
}
