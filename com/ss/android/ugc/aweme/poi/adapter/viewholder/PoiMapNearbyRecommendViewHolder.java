package com.ss.android.ugc.aweme.poi.adapter.viewholder;

import X.C0XUD;
import X.C160F;
import X.C1758250vkK;
import X.C1GFB;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.ss.android.ugc.aweme.poi.adapter.viewholder.PoiMapNearbyRecommendViewHolder;
import com.ss.android.ugc.aweme.poi.model.PoiLynxStruct;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiMapNearbyRecommendViewHolder extends RecyclerView.ViewHolder {
    public final View a;
    public final CubeConfig b;
    public final C160F c;
    public IPoiLynxKitDelegate d;
    public String e;
    public boolean f;
    public final List<C1758250vkK> g;

    public final void h2(PoiLynxStruct poiLynxStruct) {
        String lynxUrl;
        String rawData;
        String lynxUrl2;
        String lynxUrl3;
        View viewRealView;
        ViewGroup viewGroup;
        String rawData2;
        if (poiLynxStruct != null && (lynxUrl = poiLynxStruct.getLynxUrl()) != null && lynxUrl.length() != 0 && poiLynxStruct != null && (rawData = poiLynxStruct.getRawData()) != null && rawData.length() != 0) {
            if (poiLynxStruct != null) {
                lynxUrl2 = poiLynxStruct.getLynxUrl();
            } else {
                lynxUrl2 = null;
            }
            if (Intrinsics.areEqual((Object) null, lynxUrl2)) {
                String str = this.e;
                if (poiLynxStruct != null) {
                    rawData2 = poiLynxStruct.getRawData();
                } else {
                    rawData2 = null;
                }
                if (Intrinsics.areEqual(str, rawData2)) {
                    return;
                }
            }
            this.itemView.setVisibility(0);
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            Cube.LJIIL(this.d);
            this.f = false;
            CubeConfig cubeConfig = this.b;
            if (cubeConfig == null) {
                Intrinsics.throwUninitializedPropertyAccessException("cubeConfig");
                cubeConfig = null;
            }
            IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = Cube.LIZLLL(cubeConfig, null, System.currentTimeMillis());
            this.d = iPoiLynxKitDelegateLIZLLL;
            if (iPoiLynxKitDelegateLIZLLL != null && (viewRealView = iPoiLynxKitDelegateLIZLLL.realView()) != null) {
                View view = this.a;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    viewGroup.addView(viewRealView, -1, -2);
                }
            }
            IPoiLynxKitDelegate iPoiLynxKitDelegate = this.d;
            if (iPoiLynxKitDelegate != null) {
                iPoiLynxKitDelegate.addCubeListener(new ICubeListener.Base() { // from class: X.161G
                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onFirstScreen(CubeContext context) {
                        MutableLiveData<Integer> mutableLiveData;
                        int height;
                        View viewRealView2;
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onFirstScreen(context);
                        PoiMapNearbyRecommendViewHolder poiMapNearbyRecommendViewHolder = this.a;
                        C160F c160f = poiMapNearbyRecommendViewHolder.c;
                        if (c160f != null && (mutableLiveData = c160f.j) != null) {
                            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = poiMapNearbyRecommendViewHolder.d;
                            if (iPoiLynxKitDelegate2 != null && (viewRealView2 = iPoiLynxKitDelegate2.realView()) != null) {
                                height = viewRealView2.getHeight();
                            } else {
                                height = 0;
                            }
                            mutableLiveData.setValue(Integer.valueOf(height));
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onRuntimeReady(CubeContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onRuntimeReady(context);
                        PoiMapNearbyRecommendViewHolder poiMapNearbyRecommendViewHolder = this.a;
                        poiMapNearbyRecommendViewHolder.f = true;
                        for (C1758250vkK c1758250vkK : poiMapNearbyRecommendViewHolder.g) {
                            IPoiLynxKitDelegate iPoiLynxKitDelegate2 = poiMapNearbyRecommendViewHolder.d;
                            if (iPoiLynxKitDelegate2 != null) {
                                iPoiLynxKitDelegate2.sendEvent(c1758250vkK.LIZ, c1758250vkK.LIZIZ);
                            }
                        }
                        ((ArrayList) this.a.g).clear();
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
                        MutableLiveData<Integer> mutableLiveData;
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onReceivedError(context, cubeLynxError);
                        C160F c160f = this.a.c;
                        if (c160f != null && (mutableLiveData = c160f.j) != null) {
                            mutableLiveData.setValue(-1);
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onLoadUriFailed(String uri, CubeContext context, Throwable cause) {
                        MutableLiveData<Integer> mutableLiveData;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(cause, "cause");
                        super.onLoadUriFailed(uri, context, cause);
                        C160F c160f = this.a.c;
                        if (c160f != null && (mutableLiveData = c160f.j) != null) {
                            mutableLiveData.setValue(-1);
                        }
                    }
                });
            }
            if (poiLynxStruct != null && (lynxUrl3 = poiLynxStruct.getLynxUrl()) != null) {
                C1GFB c1gfb = C1GFB.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1gfb.getClass();
                CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, lynxUrl3);
                this.e = poiLynxStruct.getRawData();
                IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.d;
                if (iPoiLynxKitDelegate2 != null) {
                    iPoiLynxKitDelegate2.load(cubeInternalSchemaModelLIZLLL, new ALambdaS926S0100000_42(this, 378));
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiMapNearbyRecommendViewHolder(View view, Fragment fragment, CubeConfig cubeConfig) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(cubeConfig, "cubeConfig");
        this.a = view;
        this.c = (C160F) C0XUD.LIZ(view.getContext(), C160F.class);
        this.g = new ArrayList();
        this.b = cubeConfig;
    }
}
