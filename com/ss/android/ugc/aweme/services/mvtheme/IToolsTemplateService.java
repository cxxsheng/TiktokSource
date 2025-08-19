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

/* loaded from: classes2.dex */
public interface IToolsTemplateService {
    boolean checkEnableMusicBeatTemplateAnchorShow(String str);

    boolean checkMusicBeatTemplateAnchorFeatureBits(String str);

    Observable<C423120Gbj> collectTemplate(long j, int i, int i2);

    Object createMusicBeatTemplateAnchor(Object obj, ViewGroup viewGroup, String str, Activity activity);

    Fragment createTemplateDetailFragment(NewMvItem newMvItem, String str, String str2, String str3);

    boolean getCachedTemplateCollectStatus(long j);

    int getCurrentDetailItemPosition();

    boolean hideChooseTemplateScene(ObjectContainer objectContainer);

    boolean isForceUseNLETemplate();

    Observable<C423130Gbk> requestMergedCollectionTemplateList(int i, long j, int i2, Map<String, ? extends Object> map);

    void routerMvDetailActivity(Context context, Intent intent, List<NewMvItem> list, int i, AbstractC423170Gbo abstractC423170Gbo, View view);

    void showChooseTemplateScene(ObjectContainer objectContainer);

    void startChooseMediaAlbumForCutsame(Activity activity, NewMvItem newMvItem, Bundle bundle, Function0<Unit> function0, Function2<? super Integer, ? super String, Unit> function2);

    public static final class DefaultImpls {
        public static /* synthetic */ void routerMvDetailActivity$default(IToolsTemplateService iToolsTemplateService, Context context, Intent intent, List list, int i, AbstractC423170Gbo abstractC423170Gbo, View view, int i2, Object obj) {
            AbstractC423170Gbo abstractC423170Gbo2 = abstractC423170Gbo;
            int i3 = i;
            if (obj == null) {
                if ((i2 & 8) != 0) {
                    i3 = 0;
                }
                View view2 = null;
                if ((i2 & 16) != 0) {
                    abstractC423170Gbo2 = null;
                }
                if ((i2 & 32) == 0) {
                    view2 = view;
                }
                iToolsTemplateService.routerMvDetailActivity(context, intent, list, i3, abstractC423170Gbo2, view2);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: routerMvDetailActivity");
        }
    }
}
