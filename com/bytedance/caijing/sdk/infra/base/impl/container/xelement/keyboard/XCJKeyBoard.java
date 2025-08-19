package com.bytedance.caijing.sdk.infra.base.impl.container.xelement.keyboard;

import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.android.ttcjpaysdk.base.ktextension.CJPayViewExtensionsKt;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.PlugInContainerService;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.base.IXElementView;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.IKeyBoard;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.IKeyBoardController;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.IKeyBoardListener;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.KeyBoardType;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.Theme;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.TopRightBtnConfig;
import com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.Type;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.LynxDetailEvent;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class XCJKeyBoard extends LynxUI<View> implements IKeyBoardListener {
    public IXElementView<IKeyBoardController, IKeyBoardListener> a;
    public boolean b;
    public String c;
    public String d;
    public TopRightBtnConfig e;
    public Theme f;
    public boolean g;
    public boolean h;

    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final CJKeyboardShadowNode LIZ() {
        ShadowNode shadowNodeFindShadowNodeBySign;
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null) {
            shadowNodeFindShadowNodeBySign = lynxContext.findShadowNodeBySign(getSign());
        } else {
            shadowNodeFindShadowNodeBySign = null;
        }
        if (!(shadowNodeFindShadowNodeBySign instanceof CJKeyboardShadowNode)) {
            return null;
        }
        return (CJKeyboardShadowNode) shadowNodeFindShadowNodeBySign;
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.IKeyBoardListener
    public final void onDelete() {
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "delete");
        lynxDetailEvent.addDetail("tag", Integer.valueOf(lynxDetailEvent.getTag()));
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.IKeyBoardListener
    public final void onDone() {
        KeyBoardType keyBoardType;
        String str;
        IKeyBoardController iKeyBoardController;
        IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
        if (iXElementView != null && (iKeyBoardController = (IKeyBoardController) iXElementView.getController()) != null) {
            keyBoardType = iKeyBoardController.getKeyBoardType();
        } else {
            keyBoardType = null;
        }
        if (keyBoardType == KeyBoardType.AMOUNT) {
            str = "confirm";
        } else {
            str = "toprightbtntap";
        }
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), str);
        lynxDetailEvent.addDetail("tag", Integer.valueOf(lynxDetailEvent.getTag()));
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onNodeReady() {
        super.onNodeReady();
        if (this.h && !this.g) {
            this.g = true;
            EventEmitter eventEmitter = getLynxContext().getEventEmitter();
            LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "error");
            lynxDetailEvent.addDetail("tag", Integer.valueOf(lynxDetailEvent.getTag()));
            lynxDetailEvent.addDetail("errorMsg", "errorView");
            lynxDetailEvent.addDetail("needFallback", Boolean.TRUE);
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onPropsUpdated() {
        int measuredHeight;
        Float f;
        super.onPropsUpdated();
        this.mView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        CJKeyboardShadowNode cJKeyboardShadowNodeLIZ = LIZ();
        if (cJKeyboardShadowNodeLIZ == null || (f = cJKeyboardShadowNodeLIZ.b) == null || (measuredHeight = (int) f.floatValue()) <= 0) {
            measuredHeight = this.mView.getMeasuredHeight();
        }
        CJKeyboardShadowNode cJKeyboardShadowNodeLIZ2 = LIZ();
        if (cJKeyboardShadowNodeLIZ2 != null) {
            cJKeyboardShadowNodeLIZ2.LIZ(measuredHeight);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XCJKeyBoard(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = "";
        this.d = "";
        this.e = new TopRightBtnConfig(false, Type.TEXT, "");
        this.f = Theme.LIGHT;
    }

    @LynxProp(name = "confirm-text")
    public final void confirmText(Dynamic inputParams) {
        IKeyBoard iKeyBoard;
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        if (inputParams.getType() == ReadableType.String) {
            String strAsString = inputParams.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            this.d = strAsString;
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
            if (iXElementView != null && (iKeyBoard = (IKeyBoard) iXElementView.getController()) != null) {
                iKeyBoard.setConfirmText(this.d);
            }
        }
    }

    @LynxProp(name = "theme")
    public final void keyBoardTheme(Dynamic inputParams) {
        Theme theme;
        IKeyBoard iKeyBoard;
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        if (inputParams.getType() == ReadableType.String) {
            if (Intrinsics.areEqual("dark", inputParams.asString())) {
                theme = Theme.NIGHT;
            } else {
                theme = Theme.LIGHT;
            }
            this.f = theme;
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
            if (iXElementView != null && (iKeyBoard = (IKeyBoard) iXElementView.getController()) != null) {
                iKeyBoard.setTheme(this.f);
            }
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.plugin.container.xelement.keyboard.IKeyBoardListener
    public final void onInput(String str) {
        EventEmitter eventEmitter = getLynxContext().getEventEmitter();
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(getSign(), "input");
        lynxDetailEvent.addDetail("tag", Integer.valueOf(lynxDetailEvent.getTag()));
        lynxDetailEvent.addDetail("text", str);
        eventEmitter.sendCustomEvent(lynxDetailEvent);
    }

    @LynxProp(defaultBoolean = false, name = "show-x")
    public final void showX(boolean z) {
        IKeyBoard iKeyBoard;
        IKeyBoard iKeyBoard2;
        this.b = z;
        if (z) {
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
            if (iXElementView != null && (iKeyBoard2 = (IKeyBoard) iXElementView.getController()) != null) {
                iKeyBoard2.showKeyBoardX();
                return;
            }
            return;
        }
        IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView2 = this.a;
        if (iXElementView2 == null || (iKeyBoard = (IKeyBoard) iXElementView2.getController()) == null) {
            return;
        }
        iKeyBoard.hideKeyBoardX();
    }

    @LynxProp(name = "watermark")
    public final void waterMark(Dynamic inputParams) {
        IKeyBoard iKeyBoard;
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        if (inputParams.getType() == ReadableType.String) {
            String strAsString = inputParams.asString();
            Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
            this.c = strAsString;
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
            if (iXElementView != null && (iKeyBoard = (IKeyBoard) iXElementView.getController()) != null) {
                iKeyBoard.setKeyboardWaterMark(this.c);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        View view;
        try {
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementViewCreate = ((PlugInContainerService) CJServiceManager.INSTANCE.getServiceNonNull(PlugInContainerService.class)).getElementHelper().getKeyBoardFactory().create(context);
            this.a = iXElementViewCreate;
            if (iXElementViewCreate != null) {
                iXElementViewCreate.bindListener(this);
            }
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
            if (iXElementView == null || (view = iXElementView.getView()) == null) {
                View view2 = new View(context);
                CJPayViewExtensionsKt.viewGone(view2);
                this.h = true;
                return view2;
            }
            return view;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.con.xe.ke.xcj", "cv", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            View view3 = new View(context);
            CJPayViewExtensionsKt.viewGone(view3);
            this.h = true;
            return view3;
        }
    }

    @LynxProp(name = "top-right-button")
    public final void topRightBtn(Dynamic inputParams) {
        Type type;
        IKeyBoard iKeyBoard;
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        if (inputParams.getType() == ReadableType.Map) {
            ReadableMap readableMapAsMap = inputParams.asMap();
            String string = readableMapAsMap.getString("type", "");
            Type.Companion companion = Type.Companion;
            Intrinsics.checkNotNull(string);
            boolean zValid = companion.valid(string);
            if (Intrinsics.areEqual(string, "icon")) {
                type = Type.ICON;
            } else {
                type = Type.TEXT;
            }
            String string2 = readableMapAsMap.getString(MiPushMessage.KEY_CONTENT, "");
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            this.e = new TopRightBtnConfig(zValid, type, string2);
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
            if (iXElementView != null && (iKeyBoard = (IKeyBoard) iXElementView.getController()) != null) {
                iKeyBoard.setTopRightBtnConfig(this.e);
            }
        }
    }

    @LynxProp(name = "type")
    public final void keyboardType(Dynamic inputParams) {
        IKeyBoard iKeyBoard;
        IKeyBoardController iKeyBoardController;
        IKeyBoard iKeyBoard2;
        IKeyBoard iKeyBoard3;
        IKeyBoard iKeyBoard4;
        IKeyBoardController iKeyBoardController2;
        Intrinsics.checkNotNullParameter(inputParams, "inputParams");
        if (inputParams.getType() == ReadableType.String) {
            String strAsString = inputParams.asString();
            KeyBoardType keyBoardType = KeyBoardType.AMOUNT;
            if (Intrinsics.areEqual(strAsString, keyBoardType.getType())) {
                IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView = this.a;
                if (iXElementView != null && (iKeyBoardController2 = (IKeyBoardController) iXElementView.getController()) != null) {
                    iKeyBoardController2.setKeyBoardType(keyBoardType);
                }
                IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView2 = this.a;
                if (iXElementView2 != null && (iKeyBoard4 = (IKeyBoard) iXElementView2.getController()) != null) {
                    iKeyBoard4.setConfirmText(this.d);
                }
            } else {
                IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView3 = this.a;
                if (iXElementView3 != null && (iKeyBoardController = (IKeyBoardController) iXElementView3.getController()) != null) {
                    iKeyBoardController.setKeyBoardType(KeyBoardType.NUM);
                }
                IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView4 = this.a;
                if (iXElementView4 != null && (iKeyBoard = (IKeyBoard) iXElementView4.getController()) != null) {
                    iKeyBoard.setTopRightBtnConfig(this.e);
                }
            }
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView5 = this.a;
            if (iXElementView5 != null) {
                iXElementView5.bindListener(this);
            }
            showX(this.b);
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView6 = this.a;
            if (iXElementView6 != null && (iKeyBoard3 = (IKeyBoard) iXElementView6.getController()) != null) {
                iKeyBoard3.setKeyboardWaterMark(this.c);
            }
            IXElementView<IKeyBoardController, IKeyBoardListener> iXElementView7 = this.a;
            if (iXElementView7 != null && (iKeyBoard2 = (IKeyBoard) iXElementView7.getController()) != null) {
                iKeyBoard2.setTheme(this.f);
            }
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        Float f;
        this.mView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        CJKeyboardShadowNode cJKeyboardShadowNodeLIZ = LIZ();
        if (cJKeyboardShadowNodeLIZ == null || (f = cJKeyboardShadowNodeLIZ.b) == null || f.floatValue() <= 0.0f) {
            i4 = this.mView.getMeasuredHeight();
        }
        CJKeyboardShadowNode cJKeyboardShadowNodeLIZ2 = LIZ();
        if (cJKeyboardShadowNodeLIZ2 != null) {
            cJKeyboardShadowNodeLIZ2.LIZ(i4);
        }
        super.updateLayoutInfo(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }
}
