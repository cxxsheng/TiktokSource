package com.minigame.merge.miniapp.exit.popup;

import X.C06UK;
import X.C492080JBj;
import X.C492090JBk;
import X.C492110JBm;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0100000_11;
import android.app.Dialog;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.minigame.merge.miniapp.dialog.BdpDialogFragment;
import com.minigame.merge.miniapp.dialog.NoLeakDialog;
import com.minigame.merge.miniapp.exit.popup.RecommendGameDialog;
import com.minigame.merge.miniapp.game.more.common.MGDataManager;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.event.origin.OriginHelper;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RecommendGameDialog extends BdpDialogFragment {
    public static final C492080JBj Companion = new Object() { // from class: X.0JBj
    };
    public final BdpAppContext bdpContext;
    public List<C492110JBm> dataList;
    public final int exitType;
    public C492090JBk mAdapter;

    public String getEventName() {
        return "recommend";
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        View view = getView();
        if (view instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) view);
        }
        super.onDestroyView();
        BdpLogger.d("_ExitPopup_recommendDialog", "onDestroyView.");
        this.mAdapter = null;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(2, R.style.mgl_i_full_screen_dialog);
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        NoLeakDialog noLeakDialog = new NoLeakDialog(getActivity(), getTheme());
        noLeakDialog.setCanceledOnTouchOutside(false);
        return noLeakDialog;
    }

    public final String findGameCenterId(BdpAppContext bdpAppContext) {
        String str;
        MetaInfo boxMetaInfo = ((MGDataManager) bdpAppContext.getService(MGDataManager.class)).getBoxMetaInfo();
        if (boxMetaInfo == null || (str = boxMetaInfo.appId) == null) {
            String str2 = ((MGDataManager) bdpAppContext.getService(MGDataManager.class)).getSetting().LIZIZ;
            Intrinsics.checkNotNullExpressionValue(str2, "mContext.getService(MGDa…ava).setting.gameCenterId");
            return str2;
        }
        return str;
    }

    public RecommendGameDialog(BdpAppContext bdpContext, int i) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        this.bdpContext = bdpContext;
        this.exitType = i;
    }

    public final void showDialog(FragmentActivity activity, List<C492110JBm> list) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(list, "list");
        this.dataList = list;
        show(activity.getSupportFragmentManager(), (String) null);
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0JBh] */
    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qvh);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwj);
        BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions("https://lf9-mg-developer.dailygn.com/obj/minigame-developer-public/static/images/exit_popup/mgl_m_recommend_background3.png");
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: X.0JBi
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public final void onSuccess() {
            }
        });
        bdpLoadImageOptions.fitXY();
        bdpLoadImageOptions.into(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.bdpContext.getCurrentActivity(), bdpLoadImageOptions);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwk), new ACListenerS40S0100000_2(this, 1211));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwo), new ACListenerS48S0100000_11(this, 10));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qwl), new ACListenerS40S0100000_2(this, 1212));
        C492090JBk c492090JBk = new C492090JBk(this.bdpContext, new C06UK() { // from class: X.0JBh
            @Override // X.C06UK
            public final void LIZ(View view2, C492110JBm item, int i) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(item, "item");
                C492090JBk c492090JBk2 = this.LIZ.mAdapter;
                String schema = null;
                if (c492090JBk2 != null) {
                    numValueOf = Integer.valueOf(c492090JBk2.getItemCount());
                } else {
                    numValueOf = null;
                }
                SchemaInfo.Builder builder = new SchemaInfo.Builder(item.LIZ(this.LIZ.bdpContext, "exit_popups", i, "", String.valueOf(numValueOf)));
                builder.customField("tech_type", "2");
                JSONObject originJson = ((OriginHelper) this.LIZ.bdpContext.getService(OriginHelper.class)).getOriginJson();
                Intrinsics.checkNotNullExpressionValue(originJson, "bdpContext.getService(Or…r::class.java).originJson");
                builder.customField("origin_entrance", originJson);
                SchemaInfo schemaInfoBuild = builder.build();
                if (schemaInfoBuild != null) {
                    schema = schemaInfoBuild.toSchema();
                }
                C483820IrR.LJFF(schema, true, this.LIZ.bdpContext);
                RecommendGameDialog recommendGameDialog = this.LIZ;
                C482310Ip0.LJIIZILJ(recommendGameDialog.bdpContext, recommendGameDialog.getEventName(), "microgame", item.LIZ, i + 1, item.LIZIZ);
            }
        });
        this.mAdapter = c492090JBk;
        recyclerView.setAdapter(c492090JBk);
        recyclerView.setLayoutManager(new GridLayoutManager(getContext(), 3));
        recyclerView.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05U4
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view2, RecyclerView parent, RecyclerView.State state) {
                float fLIZIZ;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view2, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                super.getItemOffsets(outRect, view2, parent, state);
                if (this.a.bdpContext.getAppInfo().isLandScape()) {
                    this.a.getContext();
                    fLIZIZ = C496360JRv.LIZIZ(6.0f);
                } else {
                    this.a.getContext();
                    fLIZIZ = C496360JRv.LIZIZ(6.0f);
                }
                int i = (int) fLIZIZ;
                outRect.left = i;
                outRect.right = i;
                outRect.top = 0;
                this.a.getContext();
                outRect.bottom = (int) C496360JRv.LIZIZ(15.0f);
                if (parent.getChildAdapterPosition(view2) >= 3) {
                    outRect.bottom = 0;
                }
            }
        });
        C492090JBk c492090JBk2 = this.mAdapter;
        if (c492090JBk2 != null) {
            List<C492110JBm> list = this.dataList;
            if (list == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dataList");
                list = null;
            } else if (list.isEmpty()) {
                return;
            }
            ((ArrayList) c492090JBk2.c).clear();
            List<C492110JBm> list2 = c492090JBk2.c;
            Intrinsics.checkNotNull(list);
            ((ArrayList) list2).addAll(list);
            c492090JBk2.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2490, viewGroup, false);
    }
}
