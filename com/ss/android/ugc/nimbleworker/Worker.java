package com.ss.android.ugc.nimbleworker;

/* loaded from: classes13.dex */
public interface Worker<R> {

    public enum ResultState {
        SUCCESS,
        FAILED,
        RETRY
    }

    Result<R> doWork();

    public static abstract class Result<R> {
        public static final Result<?> SUCCESS_RESULT = new Result<Object>() { // from class: com.ss.android.ugc.nimbleworker.Worker.Result.3
            @Override // com.ss.android.ugc.nimbleworker.Worker.Result
            public Object getOutputData() {
                return null;
            }

            @Override // com.ss.android.ugc.nimbleworker.Worker.Result
            public ResultState getState() {
                return ResultState.SUCCESS;
            }
        };
        public static final Result<?> FAILED_RESULT = new Result<Object>() { // from class: com.ss.android.ugc.nimbleworker.Worker.Result.4
            @Override // com.ss.android.ugc.nimbleworker.Worker.Result
            public Object getOutputData() {
                return null;
            }

            @Override // com.ss.android.ugc.nimbleworker.Worker.Result
            public ResultState getState() {
                return ResultState.FAILED;
            }
        };
        public static final Result<?> RETRY_RESULT = new Result<Object>() { // from class: com.ss.android.ugc.nimbleworker.Worker.Result.5
            @Override // com.ss.android.ugc.nimbleworker.Worker.Result
            public Object getOutputData() {
                return null;
            }

            @Override // com.ss.android.ugc.nimbleworker.Worker.Result
            public ResultState getState() {
                return ResultState.RETRY;
            }
        };

        public abstract R getOutputData();

        public abstract ResultState getState();

        public static Result<?> failure() {
            return FAILED_RESULT;
        }

        public static Result<?> retry() {
            return RETRY_RESULT;
        }

        public static Result<?> success() {
            return SUCCESS_RESULT;
        }

        public static <D> Result<D> failure(final D d) {
            return new Result<D>() { // from class: com.ss.android.ugc.nimbleworker.Worker.Result.2
                @Override // com.ss.android.ugc.nimbleworker.Worker.Result
                public D getOutputData() {
                    return (D) d;
                }

                @Override // com.ss.android.ugc.nimbleworker.Worker.Result
                public ResultState getState() {
                    return ResultState.FAILED;
                }
            };
        }

        public static <D> Result<D> success(final D d) {
            return new Result<D>() { // from class: com.ss.android.ugc.nimbleworker.Worker.Result.1
                @Override // com.ss.android.ugc.nimbleworker.Worker.Result
                public D getOutputData() {
                    return (D) d;
                }

                @Override // com.ss.android.ugc.nimbleworker.Worker.Result
                public ResultState getState() {
                    return ResultState.SUCCESS;
                }
            };
        }
    }
}
