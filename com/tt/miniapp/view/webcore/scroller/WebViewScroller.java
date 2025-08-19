package com.tt.miniapp.view.webcore.scroller;

import com.tt.miniapp.component.nativeview.InputComponent;

/* loaded from: classes4.dex */
public class WebViewScroller {
    public int mCurrentKeyboardHeight;
    public int mLastKeyboardHeight;
    public int mTotalOffset;

    public int getTotalOffset() {
        return this.mTotalOffset;
    }

    public int getAndReset() {
        int i = this.mTotalOffset;
        this.mTotalOffset = 0;
        return i;
    }

    public void updateOffset(int i) {
        this.mTotalOffset += i;
    }

    private int handleComputeOffset(InputComponent inputComponent) {
        if (this.mTotalOffset != 0) {
            return computeOffsetWhenKeyboardShow(inputComponent, 0);
        }
        int rangeToBottom = inputComponent.getRangeToBottom();
        int i = this.mCurrentKeyboardHeight;
        if (rangeToBottom >= i) {
            return 0;
        }
        return rangeToBottom - i;
    }

    public int computeOffset(InputComponent inputComponent, int i) {
        this.mCurrentKeyboardHeight = i;
        int iHandleComputeOffset = handleComputeOffset(inputComponent);
        this.mLastKeyboardHeight = this.mCurrentKeyboardHeight;
        return iHandleComputeOffset;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:17:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int computeOffsetWhenKeyboardShow(com.tt.miniapp.component.nativeview.InputComponent r5, int r6) {
        /*
            r4 = this;
            int r0 = r4.mCurrentKeyboardHeight
            boolean r0 = com.bytedance.bdp.bdpbase.util.UIUtils.isKeyboardActive(r0)
            r1 = 0
            if (r0 != 0) goto La
            return r1
        La:
            if (r6 != 0) goto L1e
            int r2 = r4.mLastKeyboardHeight
            int r0 = r4.mCurrentKeyboardHeight
        L10:
            int r1 = r2 - r0
        L12:
            int r3 = r4.mTotalOffset
            int r2 = r3 + r1
            int r0 = r4.mCurrentKeyboardHeight
            int r2 = r2 + r0
            if (r2 >= 0) goto L1d
            int r1 = -r3
            int r1 = r1 - r0
        L1d:
            return r1
        L1e:
            r0 = 1
            if (r6 != r0) goto L12
            int r2 = r5.getRangeToBottom()
            int r0 = r4.mCurrentKeyboardHeight
            if (r2 >= r0) goto L12
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.webcore.scroller.WebViewScroller.computeOffsetWhenKeyboardShow(com.tt.miniapp.component.nativeview.InputComponent, int):int");
    }
}
