package com.ss.android.ugc.aweme.im.sdk.share.token;

import X.AbstractC20684615q5;
import X.C1093370eRw;
import X.C1094660eU1;
import X.C1094720eU7;
import X.C1310004xj;
import X.C1829330xay;
import X.C20684515q4;
import X.C559630LqQ;
import X.HandlerC20459214up;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.os.Parcel;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.im.infra.utils.ImFrescoUtils;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.feed.share.command.Command;
import com.ss.android.ugc.aweme.im.sdk.share.token.TextTokenDialogFragment;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Random;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class TextTokenDialogFragment extends DialogFragment implements SceneInterface {
    public static final C1829330xay Companion = new C1829330xay();
    public C1094720eU7 config;
    public String enterFrom;
    public boolean isLandscape;
    public AvatarWithBorderView ivAvatar;
    public ImageButton ivClose;
    public ImageView ivStatus;
    public LinearLayout llQq;
    public LinearLayout llStatus;
    public LinearLayout llWechat;
    public final HandlerC20459214up mainHandler;
    public DmtTextView tvDescription;
    public DmtTextView tvStatus;
    public DmtTextView tvTitle;
    public DmtTextView tvToken;
    public AbstractC20684615q5 vm;
    public String title = "";
    public String description = "";

    @JvmStatic
    public static final TextTokenDialogFragment newInstance(EnterParams enterParams) {
        Companion.getClass();
        return C1829330xay.LIZ(enterParams);
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/share/token/TextTokenDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TextTokenDialogFragment";
    }

    public static final class EnterParams implements Serializable, Parcelable {
        public static final Parcelable.Creator<EnterParams> CREATOR = new Parcelable.Creator<EnterParams>() { // from class: X.0xaz
            @Override // android.os.Parcelable.Creator
            public final TextTokenDialogFragment.EnterParams[] newArray(int i) {
                return new TextTokenDialogFragment.EnterParams[i];
            }

            @Override // android.os.Parcelable.Creator
            public final TextTokenDialogFragment.EnterParams createFromParcel(Parcel parcel) {
                boolean z;
                boolean z2;
                boolean z3;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                String string2 = parcel.readString();
                String string3 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                int i = parcel.readInt();
                String string4 = parcel.readString();
                String string5 = parcel.readString();
                if (parcel.readInt() != 0) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                return new TextTokenDialogFragment.EnterParams(string, string2, string3, z, z2, i, string4, string5, z3, parcel.readString());
            }
        };
        public final boolean copyToClipBoard;
        public final String description;
        public final String enterFrom;
        public final boolean isLandscape;
        public final String objectId;
        public final String schema;
        public final int schemaType;
        public final String shareScene;
        public final String title;
        public final boolean withoutDialog;

        public final EnterParams copy(String title, String description, String shareScene, boolean z, boolean z2, int i, String schema, String objectId, boolean z3, String str) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(shareScene, "shareScene");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(objectId, "objectId");
            return new EnterParams(title, description, shareScene, z, z2, i, schema, objectId, z3, str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof EnterParams)) {
                return false;
            }
            EnterParams enterParams = (EnterParams) obj;
            return Intrinsics.areEqual(this.title, enterParams.title) && Intrinsics.areEqual(this.description, enterParams.description) && Intrinsics.areEqual(this.shareScene, enterParams.shareScene) && this.copyToClipBoard == enterParams.copyToClipBoard && this.withoutDialog == enterParams.withoutDialog && this.schemaType == enterParams.schemaType && Intrinsics.areEqual(this.schema, enterParams.schema) && Intrinsics.areEqual(this.objectId, enterParams.objectId) && this.isLandscape == enterParams.isLandscape && Intrinsics.areEqual(this.enterFrom, enterParams.enterFrom);
        }

        public int hashCode() {
            int iHashCode = ((((((((((((((((this.title.hashCode() * 31) + this.description.hashCode()) * 31) + this.shareScene.hashCode()) * 31) + (this.copyToClipBoard ? 1231 : 1237)) * 31) + (this.withoutDialog ? 1231 : 1237)) * 31) + this.schemaType) * 31) + this.schema.hashCode()) * 31) + this.objectId.hashCode()) * 31) + (this.isLandscape ? 1231 : 1237)) * 31;
            String str = this.enterFrom;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("EnterParams(title=");
            sb.append(this.title);
            sb.append(", description=");
            sb.append(this.description);
            sb.append(", shareScene=");
            sb.append(this.shareScene);
            sb.append(", copyToClipBoard=");
            sb.append(this.copyToClipBoard);
            sb.append(", withoutDialog=");
            sb.append(this.withoutDialog);
            sb.append(", schemaType=");
            sb.append(this.schemaType);
            sb.append(", schema=");
            sb.append(this.schema);
            sb.append(", objectId=");
            sb.append(this.objectId);
            sb.append(", isLandscape=");
            sb.append(this.isLandscape);
            sb.append(", enterFrom=");
            sb.append(this.enterFrom);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.title);
            dest.writeString(this.description);
            dest.writeString(this.shareScene);
            dest.writeInt(this.copyToClipBoard ? 1 : 0);
            dest.writeInt(this.withoutDialog ? 1 : 0);
            dest.writeInt(this.schemaType);
            dest.writeString(this.schema);
            dest.writeString(this.objectId);
            dest.writeInt(this.isLandscape ? 1 : 0);
            dest.writeString(this.enterFrom);
        }

        public final boolean getCopyToClipBoard() {
            return this.copyToClipBoard;
        }

        public final String getDescription() {
            return this.description;
        }

        public final String getEnterFrom() {
            return this.enterFrom;
        }

        public final String getObjectId() {
            return this.objectId;
        }

        public final String getSchema() {
            return this.schema;
        }

        public final int getSchemaType() {
            return this.schemaType;
        }

        public final String getShareScene() {
            return this.shareScene;
        }

        public final String getTitle() {
            return this.title;
        }

        public final boolean getWithoutDialog() {
            return this.withoutDialog;
        }

        public final boolean isLandscape() {
            return this.isLandscape;
        }

        public EnterParams(String title, String description, String shareScene, boolean z, boolean z2, int i, String schema, String objectId, boolean z3, String str) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(shareScene, "shareScene");
            Intrinsics.checkNotNullParameter(schema, "schema");
            Intrinsics.checkNotNullParameter(objectId, "objectId");
            this.title = title;
            this.description = description;
            this.shareScene = shareScene;
            this.copyToClipBoard = z;
            this.withoutDialog = z2;
            this.schemaType = i;
            this.schema = schema;
            this.objectId = objectId;
            this.isLandscape = z3;
            this.enterFrom = str;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        QmiHandler.removeMessages2(this.mainHandler, 1);
    }

    public TextTokenDialogFragment() {
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.14up
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                if (msg.what == 1) {
                    DmtTextView dmtTextView = this.r.tvToken;
                    if (dmtTextView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("tvToken");
                        dmtTextView = null;
                    }
                    TextTokenDialogFragment.Companion.getClass();
                    StringBuilder sb = new StringBuilder();
                    Random random = new Random();
                    int i = 0;
                    do {
                        sb.append("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789".charAt(random.nextInt(62)));
                        sb.append(" ");
                        i++;
                    } while (i < 12);
                    String string = sb.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    dmtTextView.setText(string);
                    sendEmptyMessageDelayed(1, 100L);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "TextTokenDialogFragment_<init>_mainHandler");
        this.mainHandler = (HandlerC20459214up) transmitHandler;
    }

    private final void setLoadingStatus() {
        DmtTextView dmtTextView = this.tvToken;
        LinearLayout linearLayout = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvToken");
            dmtTextView = null;
        }
        dmtTextView.setAlpha(0.34f);
        ImageView imageView = this.ivStatus;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStatus");
            imageView = null;
        }
        imageView.setVisibility(4);
        DmtTextView dmtTextView2 = this.tvStatus;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(R.string.__res_0x7f114bf0);
        LinearLayout linearLayout2 = this.llStatus;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStatus");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setClickable(false);
    }

    public final void fetchData() {
        C1094720eU7 c1094720eU7 = this.config;
        FragmentActivity activity = getActivity();
        if (c1094720eU7 != null && activity != null) {
            setLoadingStatus();
            sendEmptyMessage(1);
            AbstractC20684615q5 abstractC20684615q5 = this.vm;
            if (abstractC20684615q5 != null) {
                abstractC20684615q5.Yk1(c1094720eU7, activity);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("config: ");
        sb.append(c1094720eU7);
        sb.append(", activity: ");
        sb.append(activity);
        IMLog.LIZJ(StringBuilderCache.release(sb));
        setFailureStatus();
    }

    private final void initParams() {
        EnterParams enterParams;
        Bundle arguments = getArguments();
        if (arguments == null || (enterParams = (EnterParams) arguments.getParcelable("params")) == null) {
            return;
        }
        this.title = enterParams.getTitle();
        this.description = enterParams.getDescription();
        C1094660eU1 c1094660eU1 = new C1094660eU1();
        c1094660eU1.LJIIIZ = enterParams.getShareScene();
        c1094660eU1.LIZIZ = enterParams.getCopyToClipBoard();
        c1094660eU1.LJII = enterParams.getSchemaType();
        c1094660eU1.LJIIIIZZ = new CommandMessageV1(enterParams.getObjectId(), new HashMap(), enterParams.getSchema());
        if (enterParams.getWithoutDialog()) {
            c1094660eU1.LJFF = true;
        }
        this.config = new C1094720eU7(c1094660eU1);
        this.isLandscape = enterParams.isLandscape();
        this.enterFrom = enterParams.getEnterFrom();
    }

    public final void setFailureStatus() {
        DmtTextView dmtTextView = this.tvToken;
        LinearLayout linearLayout = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvToken");
            dmtTextView = null;
        }
        dmtTextView.setAlpha(0.34f);
        DmtTextView dmtTextView2 = this.tvToken;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvToken");
            dmtTextView2 = null;
        }
        dmtTextView2.setText("* * * * * * * * * * *");
        ImageView imageView = this.ivStatus;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStatus");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.im_ic_token_save_retry);
        ImageView imageView2 = this.ivStatus;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStatus");
            imageView2 = null;
        }
        imageView2.setVisibility(0);
        DmtTextView dmtTextView3 = this.tvStatus;
        if (dmtTextView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            dmtTextView3 = null;
        }
        dmtTextView3.setText(R.string.__res_0x7f114bf1);
        LinearLayout linearLayout2 = this.llStatus;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStatus");
            linearLayout2 = null;
        }
        linearLayout2.setClickable(true);
        LinearLayout linearLayout3 = this.llStatus;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStatus");
        } else {
            linearLayout = linearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 2919));
    }

    public final void setSuccessStatus() {
        DmtTextView dmtTextView = this.tvToken;
        LinearLayout linearLayout = null;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvToken");
            dmtTextView = null;
        }
        dmtTextView.setAlpha(1.0f);
        ImageView imageView = this.ivStatus;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStatus");
            imageView = null;
        }
        imageView.setImageResource(R.drawable.im_ic_token_save_success);
        ImageView imageView2 = this.ivStatus;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivStatus");
            imageView2 = null;
        }
        imageView2.setVisibility(0);
        DmtTextView dmtTextView2 = this.tvStatus;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvStatus");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(R.string.__res_0x7f114bef);
        LinearLayout linearLayout2 = this.llStatus;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llStatus");
        } else {
            linearLayout = linearLayout2;
        }
        linearLayout.setClickable(false);
    }

    private final void initViews() {
        AssetManager assets;
        ImageButton imageButton = this.ivClose;
        LinearLayout linearLayout = null;
        if (imageButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivClose");
            imageButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageButton, new ACListenerS40S0100000_2(this, 2918));
        ImFrescoUtils imFrescoUtils = ImFrescoUtils.INSTANCE;
        AvatarWithBorderView avatarWithBorderView = this.ivAvatar;
        if (avatarWithBorderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivAvatar");
            avatarWithBorderView = null;
        }
        UrlModel avatarThumb = PlatformAbility.LIZIZ.getAccount().getCurUser().getAvatarThumb();
        imFrescoUtils.getClass();
        ImFrescoUtils.LIZ(avatarWithBorderView, avatarThumb, "TextTokenDialogFragment");
        DmtTextView dmtTextView = this.tvTitle;
        if (dmtTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvTitle");
            dmtTextView = null;
        }
        dmtTextView.setText(this.title);
        DmtTextView dmtTextView2 = this.tvDescription;
        if (dmtTextView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tvDescription");
            dmtTextView2 = null;
        }
        dmtTextView2.setText(this.description);
        Context context = getContext();
        if (context != null && (assets = context.getAssets()) != null) {
            try {
                DmtTextView dmtTextView3 = this.tvToken;
                if (dmtTextView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tvToken");
                    dmtTextView3 = null;
                }
                dmtTextView3.setTypeface(Typeface.createFromAsset(assets, "DINCond-BoldAlternate.otf"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.sha.tok2.tex47", "invie", "java/lang/Exception", ProfileManager.VERSION);
                C559630LqQ.LJI(e, false, true, 4);
            }
        }
        HashMap map = new HashMap();
        String str = this.enterFrom;
        if (str == null) {
            str = "";
        }
        map.put("enter_from", str);
        map.put("schema_type", 51);
        C1093370eRw.LIZIZ(map);
        LinearLayout linearLayout2 = this.llWechat;
        if (linearLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llWechat");
            linearLayout2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new ACListenerS42S0100000_4(this, 379));
        LinearLayout linearLayout3 = this.llQq;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("llQq");
        } else {
            linearLayout = linearLayout3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS42S0100000_4(this, 380));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f1208ca);
        initParams();
        this.vm = (AbstractC20684615q5) ViewModelProviders.of(this).get(C20684515q4.class);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<Command> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initViews();
        AbstractC20684615q5 abstractC20684615q5 = this.vm;
        if (abstractC20684615q5 != null && (mutableLiveData = abstractC20684615q5.a) != null) {
            mutableLiveData.observe(this, new C1310004xj(new ALambdaS926S0100000_42(this, 282)));
        }
        fetchData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.isLandscape) {
            i = R.layout.__res_0x7f0d17af;
        } else {
            i = R.layout.__res_0x7f0d17ae;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.ivClose = (ImageButton) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.ivAvatar = (AvatarWithBorderView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.tvTitle = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.tv_description);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.tvDescription = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._3ek_res_0x7f0abf10);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.tvToken = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.psz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.llStatus = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.nlg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.ivStatus = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.xh6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.tvStatus = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.pu9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.llWechat = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ppi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.llQq = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
