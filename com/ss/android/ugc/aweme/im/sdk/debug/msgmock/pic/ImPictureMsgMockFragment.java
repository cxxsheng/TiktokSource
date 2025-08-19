package com.ss.android.ugc.aweme.im.sdk.debug.msgmock.pic;

import X.C1477105ja;
import X.C2239711Cec;
import X.C2239721Ced;
import X.InterfaceC558320LoJ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS13S1300000_12;
import Y.ACallableS50S0300000_12;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Message;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.im.infra.utils.IMToastUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS527S0200000_2;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes23.dex */
public final class ImPictureMsgMockFragment extends DialogFragment implements SceneInterface {
    public static final C1477105ja Companion = new Object() { // from class: X.05ja
    };
    public static final String TAG = "Im_Pic_Mock";
    public DmtTextView baseInfoTv;
    public EditText editOid;
    public TextView editOidResult;
    public EditText editOidSize;
    public EditText editSkey;
    public EditText editUrl;
    public Message message;
    public TextView modeFetchOid;
    public TextView modePicture;
    public C2239711Cec picMockDebugAdapter;
    public final Lazy pictureMockViewModel$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS833S0100000_2(this, 295));
    public View rootView;
    public int selectType;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/debug/msgmock/pic/ImPictureMsgMockFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "ImPictureMsgMockFragment";
    }

    public final void init() {
        if (this.selectType == 0) {
            fetchDataByMessage();
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        init();
    }

    private final PictureMockViewModel getPictureMockViewModel() {
        return (PictureMockViewModel) this.pictureMockViewModel$delegate.getValue();
    }

    public final void fetchDataByMessage() {
        C2239711Cec c2239711Cec = this.picMockDebugAdapter;
        if (c2239711Cec != null) {
            c2239711Cec.setData(new ArrayList());
        }
        PictureMockViewModel pictureMockViewModel = getPictureMockViewModel();
        Message message = this.message;
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 257);
        pictureMockViewModel.getClass();
        ((ArrayList) pictureMockViewModel.b).clear();
        if (message != null) {
            Task.call(new ACallableS50S0300000_12(aLambdaS886S0100000_2, pictureMockViewModel, message, 6));
        }
    }

    private final void initView() {
        View view = this.rootView;
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.srw);
            this.baseInfoTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tb__res_0x7f0a7f77);
            if (this.message == null) {
                linearLayout.setVisibility(8);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.fgh), new ACListenerS16S0200000_2(this, linearLayout, 702));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr4), new ACListenerS16S0200000_2(this, linearLayout, 703));
            initOtherInput(view);
            RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tcd);
            if (recyclerView != null) {
                recyclerView.setLayoutManager(new LinearLayoutManager(view.getRootView().getContext()));
            }
            C2239711Cec c2239711Cec = new C2239711Cec();
            this.picMockDebugAdapter = c2239711Cec;
            if (recyclerView != null) {
                recyclerView.setAdapter(c2239711Cec);
            }
        }
    }

    public final void setMessage(Message message) {
        this.message = message;
    }

    public final void updateUI(List<C2239721Ced> list) {
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS527S0200000_2((List) list, (List<C2239721Ced>) this, (ImPictureMsgMockFragment) 44));
    }

    @Override // androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        dialogOnCreateDialog.setCanceledOnTouchOutside(true);
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setLayout(-1, -1);
            window.setGravity(17);
        }
        return dialogOnCreateDialog;
    }

    private final void initOtherInput(View view) {
        this.editUrl = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lt2);
        this.editSkey = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lt1);
        this.editOid = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ltz);
        this.editOidSize = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lt0);
        this.modePicture = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lue);
        this.modeFetchOid = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lud);
        this.editOidResult = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.luh);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.lt4), new ACListenerS16S0200000_2(this, view, 701));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.dbf), new ACListenerS40S0100000_2(this, 2708));
    }

    public final void fetchUrlByOid(View view) {
        CharSequence charSequenceTrim;
        Editable text;
        Editable text2;
        Editable text3;
        EditText editText = this.editOid;
        CharSequence charSequenceTrim2 = null;
        if (editText != null && (text3 = editText.getText()) != null) {
            charSequenceTrim = StringsKt__StringsKt.trim(text3);
        } else {
            charSequenceTrim = null;
        }
        if (TextUtils.isEmpty(charSequenceTrim)) {
            Lazy lazy = IMToastUtils.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IMToastUtils.LIZ(context, "请输入oid", 0);
            return;
        }
        EditText editText2 = this.editOid;
        if (editText2 != null) {
            text = editText2.getText();
        } else {
            text = null;
        }
        String strValueOf = String.valueOf(text);
        EditText editText3 = this.editOidSize;
        if (editText3 != null && (text2 = editText3.getText()) != null) {
            charSequenceTrim2 = StringsKt__StringsKt.trim(text2);
        }
        fetchImageUrl(strValueOf, String.valueOf(charSequenceTrim2));
    }

    public final void loadPictureByUrl(View view) {
        CharSequence charSequenceTrim;
        Editable text;
        CharSequence charSequenceTrim2;
        List listSplit$default;
        Editable text2;
        EditText editText = this.editUrl;
        Editable text3 = null;
        if (editText != null && (text2 = editText.getText()) != null) {
            charSequenceTrim = StringsKt__StringsKt.trim(text2);
        } else {
            charSequenceTrim = null;
        }
        if (TextUtils.isEmpty(charSequenceTrim)) {
            Lazy lazy = IMToastUtils.LIZ;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            IMToastUtils.LIZ(context, "请输入图片url", 0);
            return;
        }
        EditText editText2 = this.editSkey;
        if (editText2 != null) {
            text3 = editText2.getText();
        }
        String strValueOf = String.valueOf(text3);
        ArrayList arrayList = new ArrayList();
        EditText editText3 = this.editUrl;
        if (editText3 != null && (text = editText3.getText()) != null && (charSequenceTrim2 = StringsKt__StringsKt.trim(text)) != null && (listSplit$default = StringsKt__StringsKt.split$default(charSequenceTrim2, new String[]{"\n"}, false, 0, 6, (Object) null)) != null) {
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                String string = StringsKt__StringsKt.trim((CharSequence) it.next()).toString();
                UrlModel urlModel = new UrlModel();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(string);
                urlModel.setUrlList(arrayList2);
                if (strValueOf.length() == 0) {
                    arrayList.add(urlModel);
                } else {
                    UrlModel urlModelConvert = EncryptUrlModel.convert(urlModel, strValueOf);
                    Intrinsics.checkNotNullExpressionValue(urlModelConvert, "convert(...)");
                    arrayList.add(urlModelConvert);
                }
            }
        }
        if (arrayList.isEmpty()) {
            Lazy lazy2 = IMToastUtils.LIZ;
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            IMToastUtils.LIZ(context2, "没有合法的url", 0);
            return;
        }
        EditText editText4 = this.editSkey;
        Intrinsics.checkNotNull(editText4);
        fetchOtherPic(arrayList, editText4);
    }

    private final void fetchImageUrl(String str, String str2) {
        EncryptUrlModel encryptUrlModel = new EncryptUrlModel();
        encryptUrlModel.setOid(str);
        encryptUrlModel.fetchUrlList(str2, new InterfaceC558320LoJ() { // from class: X.05jZ
            @Override // X.InterfaceC558320LoJ
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
            }

            @Override // X.InterfaceC558320LoJ
            public final void LIZ(C408980Fu1 result) {
                Intrinsics.checkNotNullParameter(result, "result");
                TextView textView = this.LIZ.editOidResult;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.LIZ.editOidResult;
                if (textView2 != null) {
                    textView2.setText(result.toString());
                }
            }
        });
    }

    private final void fetchOtherPic(List<UrlModel> urlList, EditText editText) {
        C2239711Cec c2239711Cec = this.picMockDebugAdapter;
        if (c2239711Cec != null) {
            c2239711Cec.setData(new ArrayList());
        }
        PictureMockViewModel pictureMockViewModel = getPictureMockViewModel();
        String string = editText.getText().toString();
        if (string == null) {
            string = "";
        }
        ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(this, 258);
        pictureMockViewModel.getClass();
        Intrinsics.checkNotNullParameter(urlList, "urlList");
        ((ArrayList) pictureMockViewModel.b).clear();
        Task.call(new ACallableS13S1300000_12(urlList, string, pictureMockViewModel, aLambdaS886S0100000_2, 2));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1bca, viewGroup, false);
        this.rootView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        initView();
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
